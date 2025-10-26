package com.example.PRODUCT_API.repository;

import com.example.PRODUCT_API.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryIgnoreCase(String category);
    Product findByProductNameIgnoreCase(String productName);
}
