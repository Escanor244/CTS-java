package com.example.demo.service;

import com.example.demo.model.OrderEntity;
import com.example.demo.model.User;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RazorpayService razorpayService;

    public OrderService(OrderRepository orderRepository, RazorpayService razorpayService) {
        this.orderRepository = orderRepository;
        this.razorpayService = razorpayService;
    }

    public OrderEntity createOrder(User user, Double amount) {
        String razorpayOrderId = razorpayService.createOrder(amount);
        OrderEntity order = new OrderEntity(user, amount, "CREATED", razorpayOrderId);
        return orderRepository.save(order);
    }
}

