package com.ecommerce.shop.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ecommerce.shop.model.User;
import com.ecommerce.shop.service.OrderService;
import com.ecommerce.shop.service.UserService;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    // View all orders for logged in user
    @GetMapping("/orders")
    public String viewOrders(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName()).get();
        model.addAttribute("orders", orderService.getUserOrders(user));
        return "orders";
    }

    // View single order detail
    @GetMapping("/orders/{id}")
    public String viewOrderDetail(@PathVariable Long id, Model model) {
        orderService.getOrderById(id).ifPresent(o -> model.addAttribute("order", o));
        return "order-detail";
    }
}