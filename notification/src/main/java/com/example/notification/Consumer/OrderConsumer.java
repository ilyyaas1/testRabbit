package com.example.notification.Consumer;

import com.example.notification.model.Order;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {


    @RabbitListener(queues = "orderQueue")
    public void receiveOrder(Order order) {
        System.out.println(" NOTIFICATION REÇUE !");
        System.out.println(" Commande ID: " + order.getOrderId());
        System.out.println(" Client: " + order.getCustomerName());
        System.out.println("================================");
    }

}
