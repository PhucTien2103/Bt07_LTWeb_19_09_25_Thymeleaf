package vn.iotstar.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import vn.iotstar.Entity.ProductEntity;

public interface IProductService {
    <S extends ProductEntity> S save(S entity);
    List<ProductEntity> findAll();
    Page<ProductEntity> findAll(Pageable pageable);
    Optional<ProductEntity> findById(Long id);
    void deleteById(Long id);
    List<ProductEntity> findByNameContaining(String name);
    Page<ProductEntity> findByNameContaining(String name, Pageable pageable);
}
