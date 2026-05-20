package com.example.session04_2.service.impl;

import com.example.session04_2.model.entity.Order;
import com.example.session04_2.reposiotory.OrderRepository;
import com.example.session04_2.service.OrderServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderServerImpl implements OrderServer {
    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Order save(Order order) {
        order.setOrderId(UUID.randomUUID().toString());
        return orderRepository.save(order);
    }
}
