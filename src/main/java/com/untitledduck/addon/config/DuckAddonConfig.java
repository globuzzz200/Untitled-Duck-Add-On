package com.untitledduck.addon.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.untitledduck.addon.DuckAddon;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Configuration for Untitled Duck Add-on
 */
public class DuckAddonConfig {
    
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("untitled-duck-addon.json");
    
    private static DuckAddonConfig INSTANCE = new DuckAddonConfig();
    
    // Duck tweaks
    public boolean preventFishFeeding = true;
    public boolean replaceFishWithKelp = true;
    
    // Goose tweaks
    public boolean enableGooseTweaks = true;

    // Additional fields for mixin and ModMenuIntegration
    public boolean blockWeapons = false;
    public boolean blockMeatFish = false;
    public boolean blockAll = false;
    public boolean debug = false;
    
    public static DuckAddonConfig getInstance() {
        return INSTANCE;
    }

    public static DuckAddonConfig get() {
        return INSTANCE;
    }
    
    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                String json = Files.readString(CONFIG_PATH);
                INSTANCE = GSON.fromJson(json, DuckAddonConfig.class);
                DuckAddon.LOGGER.info("Loaded Untitled Duck Add-on configuration");
            } catch (IOException e) {
                DuckAddon.LOGGER.warn("Failed to load config, using defaults: {}", e.getMessage());
                INSTANCE = new DuckAddonConfig();
            }
        } else {
            DuckAddon.LOGGER.info("No config found, creating default configuration");
            INSTANCE = new DuckAddonConfig();
            save();
        }
    }
    
    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            String json = GSON.toJson(INSTANCE);
            Files.writeString(CONFIG_PATH, json);
            DuckAddon.LOGGER.debug("Saved Untitled Duck Add-on configuration");
        } catch (IOException e) {
            DuckAddon.LOGGER.error("Failed to save config: {}", e.getMessage());
        }
    }
    
    public boolean isPreventFishFeeding() {
        return preventFishFeeding;
    }
    
    public boolean isReplaceFishWithKelp() {
        return replaceFishWithKelp;
    }
    
    public boolean isEnableGooseTweaks() {
        return enableGooseTweaks;
    }

    public boolean isBlockWeapons() {
        return blockWeapons;
    }

    public boolean isBlockMeatFish() {
        return blockMeatFish;
    }

    public boolean isBlockAll() {
        return blockAll;
    }

    public boolean isDebug() {
        return debug;
    }
    
    public void setPreventFishFeeding(boolean preventFishFeeding) {
        this.preventFishFeeding = preventFishFeeding;
    }
    
    public void setReplaceFishWithKelp(boolean replaceFishWithKelp) {
        this.replaceFishWithKelp = replaceFishWithKelp;
    }
    
    public void setEnableGooseTweaks(boolean enableGooseTweaks) {
        this.enableGooseTweaks = enableGooseTweaks;
    }

    public void setBlockWeapons(boolean blockWeapons) {
        this.blockWeapons = blockWeapons;
    }

    public void setBlockMeatFish(boolean blockMeatFish) {
        this.blockMeatFish = blockMeatFish;
    }

    public void setBlockAll(boolean blockAll) {
        this.blockAll = blockAll;
    }

    public void setDebug(boolean debug) {
        this.debug = debug;
    }

}