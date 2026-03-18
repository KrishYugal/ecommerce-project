package com.krish.ecommerce.controller;

import com.krish.ecommerce.entity.Cart;
import com.krish.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public Cart addtocart(@RequestBody Cart cart){
        return cartService.addToCart(cart);
    }

    @GetMapping("/{userId}")
    public List<Cart> getitems(@PathVariable Long userId){
        return cartService.getUserCart(userId);
    }

    @DeleteMapping("/remove/{id}")
    public void removeItem(@PathVariable Long id){
        cartService.removeItem(id);
    }

    @PutMapping("/update/{id}")
    public Cart updateQuantity(@PathVariable Long id,@RequestBody Integer quantity){
        return cartService.updateQuantity(id, quantity);
    }
}
