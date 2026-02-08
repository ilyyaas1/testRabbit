package com.example.order.Controllers;

import com.example.order.Entities.Order;
import com.example.order.Repositories.OrderRepository;
import com.example.order.Services.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderRepository orderRepository, OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping("/")
    public List<Order> findAll(){
        return orderService.findAll();
    }
    @PostMapping("/create")
    public Order createOrder(@RequestBody Order order){
        return  orderService.createOrder(order);
    }

    @GetMapping("/{id}")
    public Order findById(@PathVariable Long id){
        return orderService.findById(id);
    }



}
