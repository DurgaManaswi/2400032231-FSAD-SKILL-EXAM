package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Order;
import com.klu.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping
    public Order addOrder(@RequestBody Order o) {
        return service.addOrder(o);
    }

    @GetMapping
    public List<Order> getOrders() {
        return service.getOrders();
    }
}