package com.example.services;

import com.example.FakeCommerce.repositories.OrderRepository;
import com.example.FakeCommerce.schema.Order;
import com.example.FakeCommerce.schema.Product;

public class OrderService {
    // private final OrderRepository orderRepository;

    // public Order createOrder(Order order) {
    //     return orderRepository.save(order);
    // }

    // public Product addProductToOrder(Long orderId, Long productId) {
    //     Order order = OrderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
    //     Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
    //     order.getProducts().add(product);
    //     return orderRepository.save(order);
    // }

    // public Order removeProductFromOrder(Long orderId, Long productId) {
    //     Order order = OrderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
    //     Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
    //     order.getProducts().remove(product);
    //     return orderRepository.save(order);
    // }

    // public void deleteOrder(Long orderId) {
    //     orderRepository.deleteById(orderId);
    // }
}
