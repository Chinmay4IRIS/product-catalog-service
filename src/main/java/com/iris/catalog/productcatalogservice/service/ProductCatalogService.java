package com.iris.catalog.productcatalogservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.iris.catalog.productcatalogservice.dto.ProductDto;

@Service
public interface ProductCatalogService {
	
    public List<ProductDto> getAllProducts();

    public ProductDto getProductById(Long id);
   
    public ProductDto createProduct(ProductDto product);
   
    public ProductDto updateProduct(Long id, ProductDto updatedProduct);

    public Boolean deleteProduct(Long id);

}
