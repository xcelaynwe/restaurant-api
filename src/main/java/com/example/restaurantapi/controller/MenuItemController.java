package com.example.restaurantapi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.restaurantapi.entity.MenuItemEntity;
import com.example.restaurantapi.repo.MenuItemRepository;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

    private final MenuItemRepository menuItemRepository;

    public MenuItemController(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    @GetMapping
    public List<MenuItemEntity> getAll() {
        return menuItemRepository.findAll();
    }

    @PostMapping
    public MenuItemEntity create(@RequestBody MenuItemEntity item) {
        return menuItemRepository.save(item);
    }
}
