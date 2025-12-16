package com.inventory.repository;

import com.inventory.entity.InventoryBatch;
import com.inventory.exception.ProductNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component("EXPIRY")
public class ExpiryInventoryStrategy implements InventoryStrategy {

    private final InventoryRepository inventoryRepository;

    public ExpiryInventoryStrategy(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public List<InventoryBatch> getSortedBatches(Long productId) {
        List<InventoryBatch> batches = inventoryRepository.findByProductId(productId)
                .stream()
                .filter(b -> b.getQuantity() > 0)
                .sorted(Comparator.comparing(InventoryBatch::getExpiryDate))
                .toList();

        if (batches.isEmpty()) {
            throw new ProductNotFoundException("No inventory found for product ID " + productId);
        }

        return batches;
    }
}
