package com.example.session04_2.controller;

import com.example.session04_2.model.dto.response.ApiDataResponse;
import com.example.session04_2.model.entity.Order;
import com.example.session04_2.service.OrderServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @Autowired
    private OrderServer orderServer;

    @PostMapping
    public ResponseEntity<ApiDataResponse<Order>> addOrder(@RequestBody Order order) {
        return new ResponseEntity<>( new ApiDataResponse<>(
                true,
                "Thêm dữ liệu thành công",
                orderServer.save(order),
                HttpStatus.CREATED
        ),HttpStatus.CREATED);
    }
}
