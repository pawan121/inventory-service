package com.inventory.dto;

import java.time.LocalDate;

public record InventoryBatchResponse(Long batchId, Integer quantity, LocalDate expiryDate) {

}
