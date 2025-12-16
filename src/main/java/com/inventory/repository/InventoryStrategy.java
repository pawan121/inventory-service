package com.inventory.repository;

import com.inventory.entity.InventoryBatch;

import java.util.List;

public interface InventoryStrategy {
    List<InventoryBatch> getSortedBatches(Long productId);
}
