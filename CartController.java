package com.ecommerce.shop.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.shop.model.CartItem;
import com.ecommerce.shop.model.Product;
import com.ecommerce.shop.model.User;
import com.ecommerce.shop.service.CartService;
import com.ecommerce.shop.service.ProductService;
import com.ecommerce.shop.service.UserService;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    // View cart
    @GetMapping("/cart")
    public String viewCart(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName()).get();
        List<CartItem> cartItems = cartService.getCartItems(user);
        Double total = cartService.getCartTotal(cartItems);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        return "cart";
    }

    // Add to cart
    @PostMapping("/cart/add/{productId}")
    public String addToCart(@PathVariable Long productId, Principal principal) {
        User user = userService.findByEmail(principal.getName()).get();
        Product product = productService.getProductById(productId).get();
        cartService.addToCart(user, product);
        return "redirect:/cart";
    }

    // Remove from cart
    @PostMapping("/cart/remove/{cartItemId}")
    public String removeFromCart(@PathVariable Long cartItemId) {
        cartService.removeFromCart(cartItemId);
        return "redirect:/cart";
    }

    // Update quantity
    @PostMapping("/cart/update/{cartItemId}")
    public String updateQuantity(@PathVariable Long cartItemId,
                                 @RequestParam Integer quantity) {
        if (quantity <= 0) {
            cartService.removeFromCart(cartItemId);
        } else {
            cartService.updateQuantity(cartItemId, quantity);
        }
        return "redirect:/cart";
    }
}