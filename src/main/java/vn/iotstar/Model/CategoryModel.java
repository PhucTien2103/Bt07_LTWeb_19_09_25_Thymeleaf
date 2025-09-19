package vn.iotstar.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryModel {

    private Long categoryId;

    @NotBlank(message = "Tên danh mục không được để trống")
    @Size(max = 200, message = "Tên danh mục tối đa 200 ký tự")
    private String name;

    // Để phân biệt thêm mới hay cập nhật
    private Boolean isEdit = false;
}
