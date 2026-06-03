package com.example.warehouse.service;

import com.example.warehouse.*;
import com.example.warehouse.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class WarehouseService {
    
    private final Map<String, InventoryItem> inventory = new ConcurrentHashMap<>();
    private final List<Order> orderHistory = new ArrayList<>();
    private final AtomicInteger orderIdCounter = new AtomicInteger(1000);

    public WarehouseService() {
     
        inventory.put("I001", new InventoryItem("I001", "Wireless Mouse", 50, 10));
        inventory.put("I002", new InventoryItem("I002", "Mechanical Keyboard", 20, 5));
        inventory.put("I003", new InventoryItem("I003", "4K Monitor", 8, 3));
    }

    public Collection<InventoryItem> getAllInventory() {
        return inventory.values();
    }

    public List<Order> getOrderHistory() {
        synchronized (orderHistory) {
            return new ArrayList<>(orderHistory);
        }
    }

    // Synchronized execution block ensures order sorting and stock reduction occur atomically
    public synchronized Order processOrder(Order incomingOrder) {
        incomingOrder.setId("ORD-" + orderIdCounter.incrementAndGet());
        
        InventoryItem item = inventory.get(incomingOrder.getItemId());
        
        if (item == null) {
            incomingOrder.setStatus(Order.OrderStatus.BACKORDERED);
            saveOrder(incomingOrder);
            return incomingOrder;
        }

        // Check if there is enough stock available
        if (item.getStockQuantity() >= incomingOrder.getQuantity()) {
            int remainingStock = item.decreaseStock(incomingOrder.getQuantity());
            incomingOrder.setStatus(Order.OrderStatus.FULFILLED);
            
            // Console Alert if threshold is breached
            if (remainingStock < item.getRestockThreshold()) {
                System.out.println("⚠️ [CONSOLE ALERT] Warning: Item [" + item.getName() + "] has fallen below threshold! Remaining: " + remainingStock);
            }
        } else {
            incomingOrder.setStatus(Order.OrderStatus.BACKORDERED);
        }

        saveOrder(incomingOrder);
        return incomingOrder;
    }

    private void saveOrder(Order order) {
        synchronized (orderHistory) {
           
            orderHistory.add(0, order); 
        }
    }
}