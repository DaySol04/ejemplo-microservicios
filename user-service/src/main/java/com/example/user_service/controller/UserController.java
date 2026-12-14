package com.example.user_service.controller;

import java.util.HashMap; 
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.user_service.model.User;

@RestController
@RequestMapping("/users")
public class UserController {
    private final Map<Long, User> users = new HashMap<>();

    public UserController(){
        users.put(1L, new User(1L, "Pedro", "pedro@gmail.com"));
        users.put(2L, new User(2L, "Andrea", "andrea@gmail.com"));
        users.put(3L, new User(3L, "Juan", "juan@gmail.com"));
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id){
        return users.get(id);
    }
}
