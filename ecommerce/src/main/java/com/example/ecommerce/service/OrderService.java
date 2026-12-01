
package com.example.ecommerce.service;

import com.example.ecommerce.model.Client;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.Product;

import com.example.ecommerce.repository.OrderRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ClientService clientService;
    private final ProductService productService;

    public OrderService(
            OrderRepository orderRepository,
            ClientService clientService,
            ProductService productService) {

        this.orderRepository = orderRepository;
        this.clientService = clientService;
        this.productService = productService;
    }

    // Create Order
    public Order createOrder(Order order) {

        // Check product list
        List<String> productIds = order.getProductIds();

        if (productIds == null || productIds.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Product list cannot be empty"
            );
        }

        // Check duplicate products
        if (new HashSet<>(productIds).size() != productIds.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Duplicate products are not allowed"
            );
        }

        // Check Client
        Optional<Client> client =
                clientService.getClientById(order.getClientId());

        if (client.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Client not found"
            );
        }

        // Calculate total amount
        double total = 0;

        for (String productId : productIds) {

            Optional<Product> product =
                    productService.getProductById(productId);

            if (product.isEmpty()) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found: " + productId
                );
            }

            total += product.get().getPrice();
        }

        // Calculate price on server
        order.setTotalAmount(total);

        // Save Order
        return orderRepository.save(order);
    }

    // Get All Orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get Order By ID
    public Optional<Order> getOrderById(String id) {
        return orderRepository.findById(id);
    }
}
