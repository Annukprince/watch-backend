package com.example.watch_shop.service;

import com.example.watch_shop.model.Order;
import java.util.List;

public interface OrderService {
    Order placeOrder(Order order);
    List<Order> getAllOrders();
    Order getOrderById(String id);
}
