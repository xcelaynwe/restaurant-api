package com.example.restaurantapi.dto;

public class CreateOrderRequest {
    public int orderId;
    public long itemId;
    public int quantity;
    public String deliveryAddress;
    public String type;
}
