package com.ecommerce.shop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.shop.model.Product;
import com.ecommerce.shop.service.ProductService;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    // Show all products on home page
    @GetMapping("/home")
    public String showHomePage(@RequestParam(required = false) String keyword, Model model) {
        List<Product> products;
        if (keyword != null && !keyword.isEmpty()) {
            products = productService.searchProducts(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            products = productService.getAllProducts();
        }
        model.addAttribute("products", products);
        return "home";
    }

    // Show single product detail
    @GetMapping("/products/{id}")
    public String showProductDetail(@PathVariable Long id, Model model) {
        productService.getProductById(id).ifPresent(p -> model.addAttribute("product", p));
        return "product-detail";
    }
}