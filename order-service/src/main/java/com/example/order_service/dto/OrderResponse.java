package com.example.order_service.dto; 

import com.example.order_service.model.User; 

public class OrderResponse {

    private Long orderId; 
    private String product; 
    private Double amount; 
    private User user; 

    public OrderResponse(){

    }

    public OrderResponse(Long orderId, String product, Double amount, User user) {
        this.orderId = orderId;
        this.product = product;
        this.amount = amount;
        this.user = user;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
    
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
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


}