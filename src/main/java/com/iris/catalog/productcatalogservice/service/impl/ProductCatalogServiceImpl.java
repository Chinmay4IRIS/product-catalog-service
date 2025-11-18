package com.iris.catalog.productcatalogservice.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.iris.catalog.productcatalogservice.dto.ProductDto;
import com.iris.catalog.productcatalogservice.entity.Product;
import com.iris.catalog.productcatalogservice.repository.ProductRepository;
import com.iris.catalog.productcatalogservice.service.ProductCatalogService;
import com.iris.catalog.productcatalogservice.transformer.ProductTransformer;

@Service
public class ProductCatalogServiceImpl implements ProductCatalogService{
	
	@Autowired
    private ProductRepository productRepository;

	@Override
	public List<ProductDto> getAllProducts() {
		List<Product> products=productRepository.findAll();
		return ProductTransformer.toDtoList(products);
	}

	@Override
	public ProductDto getProductById(Long id) {
		Optional<Product> product = productRepository.findById(id);
		return ProductTransformer.toDto(product.get());
	}

	@Override
	public ProductDto createProduct(ProductDto productDto) {
		Product product=ProductTransformer.toEntity(productDto);
		return ProductTransformer.toDto(productRepository.save(product));
	}

	@Override
	public ProductDto updateProduct(Long id, ProductDto updatedProduct) {
		Product product=ProductTransformer.toEntity(updatedProduct);
		return ProductTransformer.toDto(productRepository.save(product));
		
		
	}

	@Override
	public Boolean deleteProduct(Long id) {
		if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return Boolean.TRUE;
        } else {
            return Boolean.FALSE;
        }
	}

}
