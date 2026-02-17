package com.amazon.product.service;

import com.amazon.product.entity.ProductEntity;
import java.util.List;

public interface ProductService {

    ProductEntity save(ProductEntity product);

    List<ProductEntity> getAll();

    ProductEntity getById(Long id);

    void delete(Long id);
}
