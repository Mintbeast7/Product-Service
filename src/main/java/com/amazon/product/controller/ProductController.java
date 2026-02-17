package com.amazon.product.controller;

import com.amazon.product.entity.ProductEntity;
import com.amazon.product.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService productService;

	// Constructor Injection
	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	// ✅ Add New Product
	@PostMapping
	public ProductEntity addProduct(@RequestBody ProductEntity product) {
		return productService.save(product);
	}

	// ✅ Get All Products
	@GetMapping
	public List<ProductEntity> getAllProducts() {
		return productService.getAll();
	}

	// ✅ Get Product By ID
	@GetMapping("/{id}")
	public ProductEntity getProductById(@PathVariable Long id) {
		return productService.getById(id);
	}

	// ✅ Delete Product
	@DeleteMapping("/{id}")
	public String deleteProduct(@PathVariable Long id) {
		productService.delete(id);
		return "Product deleted successfully";
	}
}
