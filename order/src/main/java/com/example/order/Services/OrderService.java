package com.example.order.Services;

import com.example.order.Entities.Order;
import com.example.order.Producer.OrderProducer;
import com.example.order.Repositories.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class OrderService {


    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;
    public OrderService(OrderRepository orderRepository, OrderProducer orderProducer) {
        this.orderRepository = orderRepository;
        this.orderProducer =  orderProducer;

    }

    public Order createOrder(@RequestBody Order orderRequest){
        Order savedOrder = orderRepository.save(orderRequest);
        orderProducer.sendOrderCreatedMessage(savedOrder);
        return savedOrder;

    }
    public Order findById(Long id){
        return orderRepository.findById(id).get();
    }
    public List<Order> findAll(){
        return orderRepository.findAll();
    }

}
