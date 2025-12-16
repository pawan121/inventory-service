package com.inventory.service;

import com.inventory.dto.InventoryUpdateRequest;
import com.inventory.entity.InventoryBatch;
import com.inventory.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryService {
    private final InventoryStrategyFactory factory;
    private final InventoryRepository repository;

    public InventoryService(InventoryStrategyFactory factory, InventoryRepository repository) {
        this.factory = factory;
        this.repository = repository;
    }

    public List<InventoryBatch> getInventory(Long productId) {
        return factory.getStrategy("EXPIRY")
                .getSortedBatches(productId);
    }

    @Transactional
    public Long updateInventory(InventoryUpdateRequest request) {

        List<InventoryBatch> batchesToSave = new ArrayList<>();

        int requiredQty = request.quantity();

        // Fetch batches for product
        List<InventoryBatch> batches =
                repository.findByProductId(request.productId());

        for (InventoryBatch batch : batches) {
            if (requiredQty <= 0) break;

            int availableQty = batch.getQuantity();
            int consume = Math.min(availableQty, requiredQty);

            batch.setQuantity(availableQty - consume);
            requiredQty -= consume;

            batchesToSave.add(batch);
        }

        if (requiredQty > 0) {
            throw new RuntimeException(
                    "Insufficient inventory for productId: " + request.productId()
            );
        }

        // Save all updated batches at once
        repository.saveAll(batchesToSave);

        // ✅ Return confirmation (productId)
        return request.productId();
    }

}
