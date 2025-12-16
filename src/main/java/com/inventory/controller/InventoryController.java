package com.inventory.controller;

import com.inventory.dto.InventoryMapper;
import com.inventory.dto.InventoryResponse;
import com.inventory.dto.InventoryUpdateRequest;
import com.inventory.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/inventory")
@Tag(name = "Order Controller", description = "Endpoints for managing orders")
public class InventoryController {

    @Autowired
    private InventoryService service;

    @GetMapping("/{productId}")
    @Operation(summary = "Get Product details")
    public ResponseEntity<InventoryResponse> getInventory(@PathVariable Long productId) {
        InventoryResponse inventoryResponse = InventoryMapper.toResponse(service.getInventory(productId));
        return ResponseEntity.ok(inventoryResponse);
    }

    @PostMapping("/update")
    @Operation(summary = "Update the inventory")
    public ResponseEntity<InventoryResponse> updateInventory(@RequestBody InventoryUpdateRequest request) {
        Long productId = service.updateInventory(request);
        InventoryResponse inventoryResponse = InventoryMapper.toResponse(service.getInventory(productId));
        return ResponseEntity.ok(inventoryResponse);
    }
}
