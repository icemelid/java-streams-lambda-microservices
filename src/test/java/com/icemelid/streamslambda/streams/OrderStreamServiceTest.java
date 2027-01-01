package com.icemelid.streamslambda.streams;

import com.icemelid.streamslambda.infrastructure.client.OrderDataProvider;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderStreamServiceTest {

    private final OrderStreamService service = new OrderStreamService();

    private final OrderDataProvider dataProvider = new OrderDataProvider();

    @Test
    void shouldCalculateTotalAmountOfAllOrders() {

        var orders = dataProvider.getOrders();

        BigDecimal result = service.calculateTotalAmount(orders);

        assertEquals(new BigDecimal("2075.00"), result);
    }
}