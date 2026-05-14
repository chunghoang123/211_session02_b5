package org.example.b5.controller;

import jakarta.validation.Valid;
import org.example.b5.dto.CreateMagicItemRequest;
import org.example.b5.dto.UpdateItemStatusRequest;
import org.example.b5.model.MagicItem;
import org.example.b5.model.WishHistoryEntry;
import org.example.b5.service.GenieService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/genie")
public class GenieController {

    private final GenieService genieService;

    public GenieController(GenieService genieService) {
        this.genieService = genieService;
    }

    @PostMapping("/wishes/items")
    @ResponseStatus(HttpStatus.CREATED)
    public MagicItem createMagicItem(@Valid @RequestBody CreateMagicItemRequest request) {
        return genieService.createMagicItem(request);
    }

    @PatchMapping("/wishes/items/{id}/status")
    public MagicItem updateMagicItemStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateItemStatusRequest request
    ) {
        return genieService.updateMagicItemStatus(id, request);
    }

    @GetMapping("/wishes/fortune")
    public Map<String, String> getFortune() {
        return genieService.getFortune();
    }

    @GetMapping("/history")
    public List<WishHistoryEntry> getHistory() {
        return genieService.getHistory();
    }
}
