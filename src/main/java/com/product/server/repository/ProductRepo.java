package com.product.server.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.product.server.model.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {

}