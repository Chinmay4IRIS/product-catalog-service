package com.iris.catalog.productcatalogservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iris.catalog.productcatalogservice.dto.ProductDto;
import com.iris.catalog.productcatalogservice.service.ProductCatalogService;

@RestController
@RequestMapping("/products")
public class ProductCatalogController {

	@Autowired
	private ProductCatalogService productCatalog;

	@GetMapping
	public List<ProductDto> getAllProducts() {
		return productCatalog.getAllProducts();
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
		ProductDto product = productCatalog.getProductById(id);
		return ResponseEntity.ok(product);
	}

	@PostMapping
	public ProductDto createProduct(@RequestBody ProductDto product) {
		return productCatalog.createProduct(product);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @RequestBody ProductDto updatedProduct) {
		ProductDto updated = productCatalog.updateProduct(id, updatedProduct);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Boolean> deleteProduct(@PathVariable Long id) {
		boolean deleted = productCatalog.deleteProduct(id);
		return ResponseEntity.ok(deleted);
	}

}