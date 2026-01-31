package com.example.restaurantapi.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.restaurantapi.entity.MenuItemEntity;

public interface MenuItemRepository extends JpaRepository<MenuItemEntity, Long> {
}
