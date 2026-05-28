package com.ecommerce.shop.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.shop.model.Product;
import com.ecommerce.shop.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Get all ACTIVE products
    public List<Product> getAllProducts() {
        return productRepository.findByActiveTrue();
    }

    // Get ALL products including inactive (for admin)
    public List<Product> getAllProductsForAdmin() {
        return productRepository.findAll();
    }

    // Get single product by id
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Search active products by name
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCaseAndActiveTrue(keyword);
    }

    // Save product (add or update)
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Soft delete — just set active to false
    public void deleteProduct(Long id) {
        productRepository.findById(id).ifPresent(product -> {
            product.setActive(false);
            productRepository.save(product);
        });
    }

    // Restore a deleted product
    public void restoreProduct(Long id) {
        productRepository.findById(id).ifPresent(product -> {
            product.setActive(true);
            productRepository.save(product);
        });
    }
}