package com.iris.catalog.productcatalogservice.transformer;

import java.util.List;
import java.util.stream.Collectors;

import com.iris.catalog.productcatalogservice.dto.ProductDto;
import com.iris.catalog.productcatalogservice.entity.Product;

public class ProductTransformer {


	   public static ProductDto toDto(Product product) {
	        if (product == null) return null;

	        ProductDto dto = new ProductDto();
	        dto.setId(product.getId());
	        dto.setName(product.getName());
	        dto.setDescription(product.getDescription());
	        dto.setPrice(product.getPrice());
	        dto.setQuantity(product.getQuantity());
	        dto.setCategory(product.getCategory());
	        return dto;
	    }

	    public static Product toEntity(ProductDto dto) {
	        if (dto == null) return null;

	        Product product = new Product();
	        product.setId(dto.getId());
	        product.setName(dto.getName());
	        product.setDescription(dto.getDescription());
	        product.setPrice(dto.getPrice());
	        product.setQuantity(dto.getQuantity());
	        product.setCategory(dto.getCategory());
	        return product;
	    }

	    public static List<ProductDto> toDtoList(List<Product> products) {
	        if (products == null) return null;
	        return products.stream()
	                       .map(ProductTransformer::toDto)
	                       .collect(Collectors.toList());
	    }

	    public static List<Product> toEntityList(List<ProductDto> dtos) {
	        if (dtos == null) return null;
	        return dtos.stream()
	                   .map(ProductTransformer::toEntity)
	                   .collect(Collectors.toList());
	    }


}
