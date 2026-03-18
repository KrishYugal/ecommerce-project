package com.krish.ecommerce.service;

import com.krish.ecommerce.entity.Orders;
import com.krish.ecommerce.repository.OrderItemRepository;
import com.krish.ecommerce.repository.OrderRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    public Orders createOrder(Long userId,Double totalAmount){
        Orders order=new Orders();

        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setStatus("Created");
        order.setCreatedAt(LocalDateTime.now());

        return orderRepository.save(order);
    }

    public List<Orders> getUserOrders(Long userId){
        return orderRepository.findByUserId(userId);
    }
}
