package com.example.restaurantapi.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import com.example.restaurantapi.dto.CreateOrderRequest;
import com.example.restaurantapi.entity.MenuItemEntity;
import com.example.restaurantapi.entity.OrderEntity;
import com.example.restaurantapi.repo.MenuItemRepository;
import com.example.restaurantapi.repo.OrderRepository;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;

    public OrderController(OrderRepository orderRepository,
                           MenuItemRepository menuItemRepository) {
        this.orderRepository = orderRepository;
        this.menuItemRepository = menuItemRepository;
    }

    @GetMapping
    public List<OrderEntity> getAll() {
        return orderRepository.findAll();
    }

    @PostMapping
    public OrderEntity create(@RequestBody CreateOrderRequest request) {

        MenuItemEntity item = menuItemRepository.findById(request.itemId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "MenuItem not found"));

        OrderEntity order = new OrderEntity();
        order.setOrderId(request.orderId);
        order.setItem(item);
        order.setQuantity(request.quantity);
        order.setDeliveryAddress(request.deliveryAddress);
        order.setType(request.type);

        return orderRepository.save(order);
    }
}
