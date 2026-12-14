package com.example.order_service.service; 

import java.util.HashMap; 
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate; 

import com.example.order_service.dto.OrderResponse;
import com.example.order_service.model.Order;
import com.example.order_service.model.User; 

@Service
public class OrderService{

    private final RestTemplate restTemplate;
    private final Map<Long, Order> orders = new HashMap<>();

    public OrderService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;

        orders.put(100L, new Order(100L, "Laptop", 2500000.0, 1L));
        orders.put(101L, new Order(101L, "Mouse", 150000.0, 2L));
        orders.put(102L, new Order(102L, "Teclado", 180000.0, 3L));
    }

    public OrderResponse getOrderWithUser(Long orderId){
        Order order = orders.get(orderId);

        if (order == null){
            return null;
        }

        String userServiceUrl = "http://localhost:8081/users/" + order.getUserId();
        User user = restTemplate.getForObject(userServiceUrl, User.class);

        return new OrderResponse(
            order.getOrderId(),
            order.getProduct(),
            order.getAmount(),
            user
        );
    }
}