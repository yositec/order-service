package com.yositec.messaging;

import com.yositec.entity.Order;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class OrderConsumer {

    @Incoming("orders-in")
    public void processOrder(Order order) {
        System.out.println("--- ¡Nuevo pedido recibido en Kafka! ---");
        System.out.println("Producto: " + order.product);
        System.out.println("Cliente: " + order.customerName);
        System.out.println("----------------------------------------");
    }

}