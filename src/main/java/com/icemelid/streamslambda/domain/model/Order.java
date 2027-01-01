package com.icemelid.streamslambda.domain.model;

import com.icemelid.streamslambda.domain.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

public record Order(
        Long orderId,
        Customer customer,
        List<OrderItem> items,
        OrderStatus status,
        LocalDateTime createdAt
) {

}