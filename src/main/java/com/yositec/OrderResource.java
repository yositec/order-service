package com.yositec;

import com.yositec.entity.Order;
import com.yositec.service.OrderService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.validation.Valid;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    @Inject
    OrderService orderService; // Inyección de dependencia

    @GET
    public List<Order> getAll() {
        return orderService.findAllOrders();
    }

    @POST
    public Response create(@Valid Order order) {

        orderService.createOrder(order);
        return Response.status(Response.Status.CREATED).entity(order).build();
    }
}