package com.example.restaurantapi.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.restaurantapi.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
