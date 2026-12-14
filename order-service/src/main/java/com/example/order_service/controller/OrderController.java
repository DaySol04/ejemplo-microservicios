package com.example.order_service.controller; 

import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order_service.dto.OrderResponse;
import com.example.order_service.service.OrderService; 

@RestController
@RequestMapping("/orders")
public class OrderController{

    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id){
        OrderResponse response = orderService.getOrderWithUser(id);

        if (response == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }
}