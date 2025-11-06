package com.iris.catalog.productcatalogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iris.catalog.productcatalogservice.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
