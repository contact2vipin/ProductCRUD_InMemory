package com.vk.dto.response;

public record ProductResponse(
        Long id,
        String name,
        String description,
        Long price,
        Integer quantity
) {
}
