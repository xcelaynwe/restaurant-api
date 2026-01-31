package com.example.restaurantapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", unique = true)
    private int orderId;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private MenuItemEntity item;

    private int quantity;

    @Column(name = "delivery_address")
    private String deliveryAddress;

    private String type;

    public OrderEntity() {}

    public Long getId() { return id; }
    public int getOrderId() { return orderId; }
    public MenuItemEntity getItem() { return item; }
    public int getQuantity() { return quantity; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public String getType() { return type; }

    public void setOrderId(int orderId) { this.orderId = orderId; }
    public void setItem(MenuItemEntity item) { this.item = item; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public void setType(String type) { this.type = type; }
}

