package com.untitledduck.addon.client;

import com.untitledduck.addon.DuckAddon;
import net.fabricmc.api.ClientModInitializer;

public class DuckAddonClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DuckAddon.LOGGER.info("Initializing Untitled Duck Add-on - Client Side");
        
        // Currently no client-side duck tweaks needed
    }
}