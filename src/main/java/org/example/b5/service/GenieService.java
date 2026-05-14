package org.example.b5.service;

import org.example.b5.dto.CreateMagicItemRequest;
import org.example.b5.dto.UpdateItemStatusRequest;
import org.example.b5.exception.BusinessException;
import org.example.b5.model.MagicItem;
import org.example.b5.model.WishHistoryEntry;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class GenieService {

    private static final int MAX_WISHES = 3;
    private static int usedWishes = 0;

    private final AtomicLong itemIdSequence = new AtomicLong(1);
    private final Map<Long, MagicItem> items = new LinkedHashMap<>();
    private final List<WishHistoryEntry> history = new ArrayList<>();
    private final List<String> fortunes = List.of(
            "Hôm nay bạn sẽ gặp một cơ hội tốt nếu chủ động hỏi đúng người.",
            "Một kế hoạch nhỏ, làm ngay hôm nay, sẽ có giá trị hơn một điều ước lớn.",
            "Thần đèn khuyên bạn kiểm thử API trước khi tin vào phép màu."
    );

    public synchronized MagicItem createMagicItem(CreateMagicItemRequest request) {
        String endpoint = "POST /api/genie/wishes/items";
        try {
            ensureWishAvailable(endpoint, "CREATE_ITEM");
            rejectForbiddenWish(request.name(), request.purpose(), endpoint, "CREATE_ITEM");

            MagicItem item = new MagicItem(
                    itemIdSequence.getAndIncrement(),
                    request.name().trim(),
                    request.purpose().trim(),
                    "NEW"
            );
            items.put(item.id(), item);
            usedWishes++;
            addHistory(endpoint, "CREATE_ITEM", "GRANTED", "Đã tạo vật phẩm phép thuật: " + item.name());
            return item;
        } catch (BusinessException exception) {
            addHistory(endpoint, "CREATE_ITEM", "REJECTED", exception.getMessage());
            throw exception;
        }
    }

    public synchronized MagicItem updateMagicItemStatus(Long id, UpdateItemStatusRequest request) {
        String endpoint = "PATCH /api/genie/wishes/items/{id}/status";
        try {
            ensureWishAvailable(endpoint, "UPDATE_ITEM_STATUS");

            MagicItem currentItem = items.get(id);
            if (currentItem == null) {
                throw new BusinessException(HttpStatus.NOT_FOUND, "Không tìm thấy vật phẩm phép thuật có id " + id);
            }

            MagicItem updatedItem = new MagicItem(
                    currentItem.id(),
                    currentItem.name(),
                    currentItem.purpose(),
                    request.status()
            );
            items.put(id, updatedItem);
            usedWishes++;
            addHistory(endpoint, "UPDATE_ITEM_STATUS", "GRANTED", "Đã đổi trạng thái vật phẩm " + id + " thành " + request.status());
            return updatedItem;
        } catch (BusinessException exception) {
            addHistory(endpoint, "UPDATE_ITEM_STATUS", "REJECTED", exception.getMessage());
            throw exception;
        }
    }

    public synchronized Map<String, String> getFortune() {
        String endpoint = "GET /api/genie/wishes/fortune";
        try {
            ensureWishAvailable(endpoint, "FORTUNE");

            String fortune = fortunes.get(usedWishes % fortunes.size());
            usedWishes++;
            addHistory(endpoint, "FORTUNE", "GRANTED", "Đã trao lời tiên tri");
            return Map.of(
                    "message", fortune,
                    "remainingWishes", String.valueOf(MAX_WISHES - usedWishes)
            );
        } catch (BusinessException exception) {
            addHistory(endpoint, "FORTUNE", "REJECTED", exception.getMessage());
            throw exception;
        }
    }

    public synchronized List<WishHistoryEntry> getHistory() {
        return List.copyOf(history);
    }

    private void ensureWishAvailable(String endpoint, String wishType) {
        if (usedWishes >= MAX_WISHES) {
            throw new BusinessException(HttpStatus.FORBIDDEN, "Thần đèn đã hết lượt ước!");
        }
    }

    private void rejectForbiddenWish(String name, String purpose, String endpoint, String wishType) {
        String wishText = (name + " " + purpose).toLowerCase();
        if (wishText.contains("thêm điều ước") || wishText.contains("more wishes")) {
            throw new BusinessException(HttpStatus.FORBIDDEN, "Không thể ước thêm điều ước.");
        }
        if (wishText.contains("giàu") || wishText.contains("rich")) {
            throw new BusinessException(HttpStatus.FORBIDDEN, "Ước rằng bạn giàu có là không hợp lệ; thần đèn chỉ có thể giúp bạn tìm việc tốt hơn.");
        }
    }

    private void addHistory(String endpoint, String wishType, String status, String message) {
        history.add(new WishHistoryEntry(LocalDateTime.now(), endpoint, wishType, status, message));
    }
}
