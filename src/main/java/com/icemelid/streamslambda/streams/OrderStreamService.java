package com.icemelid.streamslambda.streams;

import com.icemelid.streamslambda.domain.model.Order;

import java.math.BigDecimal;
import java.util.List;

public class OrderStreamService {

    public BigDecimal calculateTotalAmount(List<Order> orders) {

        return orders.stream()
                .flatMap(order -> order.items().stream())
                .map(item -> item.subtotal())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}