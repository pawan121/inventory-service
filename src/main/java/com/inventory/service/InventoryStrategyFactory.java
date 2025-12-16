package com.inventory.service;

import com.inventory.repository.InventoryStrategy;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class InventoryStrategyFactory {
    private final Map<String, InventoryStrategy> strategies;

    public InventoryStrategyFactory(Map<String, InventoryStrategy> strategies) {
        this.strategies = strategies;
    }

    public InventoryStrategy getStrategy(String type) {
        System.out.println(strategies);
        return strategies.getOrDefault(type, strategies.get("EXPIRY"));
    }

}
