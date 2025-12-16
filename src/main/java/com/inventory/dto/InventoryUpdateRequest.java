package com.inventory.dto;

public record InventoryUpdateRequest(Long productId, Integer quantity) {
}
