package com.example.order_service.model; 

public class Order {

    public Long orderId; 
    public String product; 
    private Double amount; 
    private Long userId; 

    public Order(){

    }

    public Order(Long orderId, String product, Double amount, Long userId) {
        this.orderId = orderId;
        this.product = product;
        this.amount = amount;
        this.userId = userId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
    

}