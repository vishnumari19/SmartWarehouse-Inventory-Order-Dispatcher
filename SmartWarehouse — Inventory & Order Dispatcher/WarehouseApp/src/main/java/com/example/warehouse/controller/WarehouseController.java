package com.example.warehouse.controller;

import java.util.Collection;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.warehouse.model.InventoryItem;
import com.example.warehouse.model.Order;
import com.example.warehouse.service.WarehouseService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") 
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping("/inventory")
    public Collection<InventoryItem> getInventory() {
        return warehouseService.getAllInventory();
    }

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return warehouseService.getOrderHistory();
    }

    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order order) {
        return warehouseService.processOrder(order);
    }
}