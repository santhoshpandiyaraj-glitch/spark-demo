package com.demo;

import com.demo.service.OrderService;
import org.spark.container.SparkApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        SparkApplicationContext context =
                new SparkApplicationContext("com.demo.service");

        OrderService orderService = context.getBean(OrderService.class);

        orderService.placeOrder();

    }
}