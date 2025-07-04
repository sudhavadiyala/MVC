package org.example.evaluations.evaluation.controllers;

import java.util.List;

import org.example.evaluations.evaluation.models.Order;
import org.example.evaluations.evaluation.services.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @Autowired
    private IOrderService orderService;

    //Please implement GET Apis with path `/order/{orderId}` and `/order` here
    @RequestMapping("/order/{orderId}")
    public Order getOrderById(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId);
    }

    @RequestMapping("/order")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
}
