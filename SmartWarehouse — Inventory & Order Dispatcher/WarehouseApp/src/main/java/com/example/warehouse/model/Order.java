package com.example.warehouse.model;

public class Order implements Comparable<Order> {
    private String id;
    private String itemId;
    private int quantity;
    private CustomerType customerType; 
    private OrderStatus status;      

    public enum CustomerType { PREMIUM, REGULAR }
    public enum OrderStatus { PENDING, FULFILLED, BACKORDERED }

   
    public Order() {}

    public Order(String id, String itemId, int quantity, CustomerType customerType) {
        this.id = id;
        this.itemId = itemId;
        this.quantity = quantity;
        this.customerType = customerType;
        this.status = OrderStatus.PENDING;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getItemId() { return itemId; }
    public int getQuantity() { return quantity; }
    public CustomerType getCustomerType() { return customerType; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    
    @Override
    public int compareTo(Order other) {
        if (this.customerType == other.customerType) return 0;
        return this.customerType == CustomerType.PREMIUM ? -1 : 1;
    }
}