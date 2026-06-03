package com.example.warehouse.model;

import java.util.concurrent.atomic.AtomicInteger;

public class InventoryItem {
    private String id;
    private String name;
    private AtomicInteger stockQuantity;
    private int restockThreshold;

    public InventoryItem(String id, String name, int stockQuantity, int restockThreshold) {
        this.id = id;
        this.name = name;
        this.stockQuantity = new AtomicInteger(stockQuantity);
        this.restockThreshold = restockThreshold;
    }

    
    public String getId() { return id; }
    public String getName() { return name; }
    public int getStockQuantity() { return stockQuantity.get(); }
    public int getRestockThreshold() { return restockThreshold; }

    public int decreaseStock(int amount) {
        return this.stockQuantity.addAndGet(-amount);
    }
}