package com.ecommerce.shop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.shop.model.Product;
import com.ecommerce.shop.service.OrderService;
import com.ecommerce.shop.service.ProductService;
import com.ecommerce.shop.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    // Admin dashboard home
    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("totalOrders", orderService.getAllOrders().size());
        model.addAttribute("totalProducts", productService.getAllProducts().size());
        model.addAttribute("totalUsers", userService.getAllUsers().size());
        model.addAttribute("recentOrders", orderService.getAllOrders());
        return "admin/dashboard";
    }

    // View all orders
    @GetMapping("/orders")
    public String viewAllOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "admin/orders";
    }

    // Update order status
    @PostMapping("/orders/update/{id}")
    public String updateOrderStatus(@PathVariable Long id,
                                    @RequestParam String status) {
        orderService.updateOrderStatus(id, status);
        return "redirect:/admin/orders";
    }

    // View all products (including inactive)
    @GetMapping("/products")
    public String viewAllProducts(Model model) {
        model.addAttribute("products", productService.getAllProductsForAdmin());
        model.addAttribute("newProduct", new Product());
        return "admin/products";
    }

    // Soft delete product
    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/admin/products";
    }

    // Restore product
    @PostMapping("/products/restore/{id}")
    public String restoreProduct(@PathVariable Long id) {
        productService.restoreProduct(id);
        return "redirect:/admin/products";
    }
    // Add new product
    @PostMapping("/products/add")
    public String addProduct(@RequestParam String name,
                             @RequestParam String description,
                             @RequestParam Double price,
                             @RequestParam Integer stock,
                             @RequestParam String category,
                             @RequestParam String imageUrl) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStock(stock);
        product.setCategory(category);
        product.setImageUrl(imageUrl);
        productService.saveProduct(product);
        return "redirect:/admin/products";
    }

    // Show edit product form
    @GetMapping("/products/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        productService.getProductById(id).ifPresent(p -> model.addAttribute("product", p));
        return "admin/edit-product";
    }

    // Handle edit form submission
    @PostMapping("/products/edit/{id}")
    public String editProduct(@PathVariable Long id,
                              @RequestParam String name,
                              @RequestParam String description,
                              @RequestParam Double price,
                              @RequestParam Integer stock,
                              @RequestParam String category,
                              @RequestParam String imageUrl) {
        productService.getProductById(id).ifPresent(product -> {
            product.setName(name);
            product.setDescription(description);
            product.setPrice(price);
            product.setStock(stock);
            product.setCategory(category);
            product.setImageUrl(imageUrl);
            productService.saveProduct(product);
        });
        return "redirect:/admin/products";
    }

    // View all users
    @GetMapping("/users")
    public String viewAllUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/users";
    }
}