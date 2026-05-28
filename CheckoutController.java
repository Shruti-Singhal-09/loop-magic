package com.ecommerce.shop.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.shop.model.Order;
import com.ecommerce.shop.model.User;
import com.ecommerce.shop.service.CartService;
import com.ecommerce.shop.service.OrderService;
import com.ecommerce.shop.service.UserService;

@Controller
public class CheckoutController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    // Show checkout page
    @GetMapping("/checkout")
    public String showCheckout(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName()).get();
        var cartItems = cartService.getCartItems(user);
        Double total = cartService.getCartTotal(cartItems);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        return "checkout";
    }

    // Place order
    @PostMapping("/checkout/place-order")
    public String placeOrder(@RequestParam String address,
                             @RequestParam String phone,
                             Principal principal) {
        User user = userService.findByEmail(principal.getName()).get();
        Order order = orderService.placeOrder(user, address, phone);
        return "redirect:/orders/" + order.getId();
    }
}