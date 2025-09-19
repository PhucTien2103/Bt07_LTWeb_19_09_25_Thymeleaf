package vn.iotstar.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductModel {

    private Long productId;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(max = 200, message = "Tên sản phẩm tối đa 200 ký tự")
    private String name;

    // Để gán CategoryId khi chọn từ dropdown (thay vì CategoryEntity)
    private Long categoryId;

    // Để phân biệt thêm mới hay cập nhật
    private Boolean isEdit = false;
}
