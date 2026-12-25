package com.grocery.ordermanagement.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grocery.ordermanagement.entity.Order;
import com.grocery.ordermanagement.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;

    }

    @PostMapping("/{customerId}")
    public Order placeOrder(@PathVariable("customerId") Long customerId,@RequestBody Map<Long,Integer> requestedItems ){

        return orderService.placeOrder(customerId,requestedItems);
        
    }

}
