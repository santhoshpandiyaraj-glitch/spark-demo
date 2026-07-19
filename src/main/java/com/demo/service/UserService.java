package com.demo.service;

import org.spark.annotation.Component;

@Component
public class UserService {
    public void getUser() {
        System.out.println("User fetched");
    }
}
