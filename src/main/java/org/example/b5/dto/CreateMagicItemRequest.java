package org.example.b5.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateMagicItemRequest(
        @NotBlank(message = "Tên vật phẩm không được để trống")
        @Size(max = 80, message = "Tên vật phẩm tối đa 80 ký tự")
        String name,

        @NotBlank(message = "Công dụng vật phẩm không được để trống")
        @Size(max = 200, message = "Công dụng vật phẩm tối đa 200 ký tự")
        String purpose
) {
}
