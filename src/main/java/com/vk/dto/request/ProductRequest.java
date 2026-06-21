package com.vk.dto.request;

public record ProductRequest(
        Long id,
        String name,
        String description,
        Long price,
        Integer quantity
) {
}
