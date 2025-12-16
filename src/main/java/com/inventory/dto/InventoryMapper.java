package com.inventory.dto;

import com.inventory.entity.InventoryBatch;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryMapper {
    private InventoryMapper() {
        // utility class
    }

    public static InventoryResponse toResponse(List<InventoryBatch> batches) {

        if (batches == null || batches.isEmpty()) {
            return new InventoryResponse(null, null, List.of());
        }

        InventoryBatch firstBatch = batches.get(0);

        List<InventoryBatchResponse> batchResponses =
                batches.stream()
                        .map(batch -> new InventoryBatchResponse(
                                batch.getBatchId(),
                                batch.getQuantity(),
                                batch.getExpiryDate()
                        ))
                        .collect(Collectors.toList());

        return new InventoryResponse(
                firstBatch.getProductId(),
                firstBatch.getProductName(),
                batchResponses
        );
    }
}
