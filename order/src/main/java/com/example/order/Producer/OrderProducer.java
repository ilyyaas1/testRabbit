package com.example.order.Producer;

import com.example.order.Entities.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {
    private final RabbitTemplate rabbitTemplate;
    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    private static final String EXCHANGE_NAME = "orderExchange";
    private static final String ROUTING_KEY = "order.created";

    public void sendOrderCreatedMessage(Order order) {
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, ROUTING_KEY, order);
        System.out.println("Order created message sent to exchange : " + order.getOrderId());

    }
}
