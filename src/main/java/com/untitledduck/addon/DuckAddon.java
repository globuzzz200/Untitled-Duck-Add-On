package com.untitledduck.addon;

import com.untitledduck.addon.config.DuckAddonConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DuckAddon implements ModInitializer {
    public static final String MOD_ID = "untitled-duck-addon";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Untitled Duck Add-on");

        // Load configuration
        DuckAddonConfig.getInstance().load();
        LOGGER.info("Configuration loaded");

        if (FabricLoader.getInstance().isModLoaded("untitledduckmod")) {
            LOGGER.info("Untitled Duck Mod detected - applying duck tweaks");
            initializeDuckModCompat();
        } else {
            LOGGER.info("Untitled Duck Mod not found - this add-on requires Untitled Duck Mod to function");
        }
        
        LOGGER.info("Untitled Duck Add-on initialization complete");
    }

    private void initializeDuckModCompat() {
        LOGGER.info("Applying Duck Mod tweaks");
        try {
            com.untitledduck.addon.compat.DuckModCompat.initialize();
        } catch (Exception e) {
            LOGGER.warn("Failed to initialize Duck Mod tweaks: {}", e.getMessage());
        }
    }
}