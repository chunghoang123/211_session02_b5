package org.example.b5.model;

import java.time.LocalDateTime;

public record WishHistoryEntry(
        LocalDateTime time,
        String endpoint,
        String wishType,
        String status,
        String message
) {
}

