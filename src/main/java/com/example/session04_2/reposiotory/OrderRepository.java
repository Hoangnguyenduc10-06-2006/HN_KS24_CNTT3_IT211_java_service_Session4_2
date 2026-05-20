package com.example.session04_2.reposiotory;

import com.example.session04_2.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
