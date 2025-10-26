package com.example.PRODUCT_API.service.impl;

import com.example.PRODUCT_API.dto.ProductDTO;
import com.example.PRODUCT_API.model.Product;
import com.example.PRODUCT_API.repository.ProductRepository;
import com.example.PRODUCT_API.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product addProduct(ProductDTO dto) {
        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    @Override
    public void deleteProductByName(String name) {
        Product product = productRepository.findByProductNameIgnoreCase(name);
        if (product != null) {
            productRepository.delete(product);
        }
    }
}
