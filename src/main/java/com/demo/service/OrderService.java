package com.demo.service;

import org.spark.annotation.Autowired;
import org.spark.annotation.Component;

@Component
public class OrderService {
    @Autowired
    private UserService userService;

    public void placeOrder() {
        userService.getUser();
        System.out.println("Order placed");
    }
}
