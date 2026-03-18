package com.krish.ecommerce.service;

import com.krish.ecommerce.entity.Cart;
import com.krish.ecommerce.repository.CartRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Service
public class CartService {
    @Autowired
    private CartRepository cartRepository;

    public Cart addToCart(Cart cart){
        return cartRepository.save(cart);
    }

    public List<Cart> getUserCart(Long userId){
        return cartRepository.findByUserId(userId);
    }

    public void removeItem(Long id){
        cartRepository.deleteById(id);
    }

    public Cart updateQuantity(Long id,Integer quantity){
        Cart cart=cartRepository.findById(id).orElse(null);

        if(cart != null){
            cart.setQuantity(quantity);
            return cartRepository.save(cart);
        }
        return null;
    }
}
