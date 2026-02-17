package com.amazon.product.service;

import com.amazon.product.entity.ProductEntity;
import com.amazon.product.exception.ProductNotFoundException;
import com.amazon.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository repository;

	// Constructor Injection
	public ProductServiceImpl(ProductRepository repository) {
		this.repository = repository;
	}

	@Override
	public ProductEntity save(ProductEntity product) {
		return repository.save(product);
	}

	@Override
	public List<ProductEntity> getAll() {
		return repository.findAll();
	}

	@Override
	public ProductEntity getById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
	}

	@Override
	public void delete(Long id) {
		repository.deleteById(id);
	}
}
