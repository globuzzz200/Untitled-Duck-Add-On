package com.untitledduck.addon.compat;

import com.untitledduck.addon.DuckAddon;

/**
 * Compatibility tweaks for Goose entities from Untitled Duck Mod
 */
public class GooseCompat {
    
    public static void initialize() {
        DuckAddon.LOGGER.info("Initializing Goose tweaks");
        DuckAddon.LOGGER.info("Using Mixin-based pickup prevention targeting GooseEntity directly");
        
        // Note: Pickup prevention is now handled by GooseEntityPickupMixin
        // This targets the GooseEntity.loot() and GooseEntity.canPickupItem() methods directly
    }
    
    // All pickup prevention logic is now handled by GooseEntityPickupMixin
    // The Mixin intercepts the loot() and canPickupItem() methods directly
}