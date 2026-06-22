package com.yositec.service;

import com.yositec.entity.Order;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import java.util.List;

@ApplicationScoped
public class OrderService {

    @Inject
    @Channel("order-out")
    Emitter<Order> orderEmitter; // Buzón para Kafka

    public List<Order> findAllOrders() {
        return Order.listAll();
    }

    @Transactional
    public void createOrder(Order order) {
        order.persist(); // Guardamos en BD
        System.out.println(">>> Enviando pedido a Kafka: " + order.product);
        orderEmitter.send(order); // Enviamos el evento a Kafka
            }
}