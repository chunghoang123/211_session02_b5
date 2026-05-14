package org.example.b5.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UpdateItemStatusRequest(
        @NotBlank(message = "Trạng thái không được để trống")
        @Pattern(regexp = "NEW|ACTIVE|SEALED", message = "Trạng thái chỉ được là NEW, ACTIVE hoặc SEALED")
        String status
) {
}
