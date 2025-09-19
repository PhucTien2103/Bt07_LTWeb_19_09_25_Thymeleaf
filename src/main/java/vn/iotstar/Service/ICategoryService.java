package vn.iotstar.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import vn.iotstar.Entity.CategoryEntity;

public interface ICategoryService {

    // Lưu hoặc cập nhật
    <S extends CategoryEntity> S save(S entity);

    // Lấy tất cả
    List<CategoryEntity> findAll();

    // Phân trang
    Page<CategoryEntity> findAll(Pageable pageable);

    // Sắp xếp
    List<CategoryEntity> findAll(Sort sort);

    // Lấy theo danh sách id
    List<CategoryEntity> findAllById(Iterable<Long> ids);

    // Tìm theo id
    Optional<CategoryEntity> findById(Long id);

    // Tìm một theo Example
    <S extends CategoryEntity> Optional<S> findOne(Example<S> example);

    // Đếm bản ghi
    long count();

    // Xóa
    void deleteById(Long id);

    void delete(CategoryEntity entity);

    void deleteAll();

    // Tìm theo tên (chứa chuỗi)
    List<CategoryEntity> findByNameContaining(String name);

    // Tìm theo tên + phân trang
    Page<CategoryEntity> findByNameContaining(String name, Pageable pageable);
}
