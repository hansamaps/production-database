package com.example.PRODUCT_API.service;

import com.example.PRODUCT_API.dto.ProductDTO;
import com.example.PRODUCT_API.model.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(ProductDTO productDTO);
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    void deleteProductByName(String name);
}

