package vn.iotstar.Repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.iotstar.Entity.ProductEntity;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    // Tìm theo tên sản phẩm (chứa chuỗi)
    List<ProductEntity> findByNameContaining(String name);

    // Tìm theo tên sản phẩm + phân trang
    Page<ProductEntity> findByNameContaining(String name, Pageable pageable);
}
