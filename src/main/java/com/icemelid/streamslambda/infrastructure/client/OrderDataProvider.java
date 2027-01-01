package com.icemelid.streamslambda.infrastructure.client;

import com.icemelid.streamslambda.domain.enums.OrderStatus;
import com.icemelid.streamslambda.domain.model.Customer;
import com.icemelid.streamslambda.domain.model.Order;
import com.icemelid.streamslambda.domain.model.OrderItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDataProvider {

    public List<Order> getOrders() {

        Customer customer1 = new Customer(1L, "John Smith", "john@email.com");
        Customer customer2 = new Customer(2L, "Mary Johnson", "mary@email.com");
        Customer customer3 = new Customer(3L, "David Brown", "david@email.com");

        return List.of(

                new Order(
                        1001L,
                        customer1,
                        List.of(
                                new OrderItem(101L, "Laptop", 1, new BigDecimal("1200.00")),
                                new OrderItem(102L, "Mouse", 2, new BigDecimal("25.00"))
                        ),
                        OrderStatus.COMPLETED,
                        LocalDateTime.now().minusDays(5)
                ),

                new Order(
                        1002L,
                        customer2,
                        List.of(
                                new OrderItem(103L, "Keyboard", 1, new BigDecimal("75.00"))
                        ),
                        OrderStatus.PENDING,
                        LocalDateTime.now().minusDays(2)
                ),

                new Order(
                        1003L,
                        customer3,
                        List.of(
                                new OrderItem(104L, "Monitor", 2, new BigDecimal("300.00"))
                        ),
                        OrderStatus.PROCESSING,
                        LocalDateTime.now().minusDays(1)
                ),

                new Order(
                        1004L,
                        customer1,
                        List.of(
                                new OrderItem(105L, "Headphones", 1, new BigDecimal("150.00"))
                        ),
                        OrderStatus.COMPLETED,
                        LocalDateTime.now()
                )
        );
    }
}