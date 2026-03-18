package com.krish.ecommerce.controller;

import com.krish.ecommerce.entity.Orders;
import com.krish.ecommerce.service.OrderService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    public Orders createOrder(@RequestParam Long userId, @RequestParam Double totalAmount){
        return orderService.createOrder(userId, totalAmount);
    }

    @GetMapping("/{userId}")
    public List<Orders> getUserOrders(@PathVariable Long userId){
        return orderService.getUserOrders(userId);
    }
}
