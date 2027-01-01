package com.icemelid.streamslambda.domain.model;

public record Customer(
        Long customerId,
        String name,
        String email
) {
}