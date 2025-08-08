package com.untitledduck.addon.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.text.Text;

/**
 * ModMenu integration for Untitled Duck Add-on configuration
 */
public class ModMenuIntegration implements ModMenuApi {
    
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Text.literal("Untitled Duck Add-on Configuration"))
                .setSavingRunnable(() -> {
                    DuckAddonConfig.save();
                });
            
            ConfigEntryBuilder entryBuilder = builder.entryBuilder();
            DuckAddonConfig config = DuckAddonConfig.getInstance();
            
            // Duck Tweaks Category
            ConfigCategory duckCategory = builder.getOrCreateCategory(Text.literal("Duck Tweaks"));
            
            duckCategory.addEntry(entryBuilder
                .startBooleanToggle(Text.literal("Prevent Fish Feeding"), config.isPreventFishFeeding())
                .setTooltip(Text.literal("Prevents players from feeding fish to ducks"))
                .setSaveConsumer(config::setPreventFishFeeding)
                .setDefaultValue(true)
                .build());
            
            duckCategory.addEntry(entryBuilder
                .startBooleanToggle(Text.literal("Replace Fish with Kelp"), config.isReplaceFishWithKelp())
                .setTooltip(Text.literal("Ducks will catch kelp instead of fish when diving"))
                .setSaveConsumer(config::setReplaceFishWithKelp)
                .setDefaultValue(true)
                .build());
            
            // Goose Tweaks Category
            ConfigCategory gooseCategory = builder.getOrCreateCategory(Text.literal("Goose Tweaks"));
            
            gooseCategory.addEntry(entryBuilder
                .startBooleanToggle(Text.literal("Prevent Weapon Pickup"), config.isBlockWeapons())
                .setTooltip(Text.literal("Prevents geese from picking up weapons (items with attack damage: swords, axes, maces, wands, etc.)"))
                .setSaveConsumer(config::setBlockWeapons)
                .setDefaultValue(true)
                .build());
            
            gooseCategory.addEntry(entryBuilder
                .startBooleanToggle(Text.literal("Prevent Meat Pickup"), config.isBlockMeatFish())
                .setTooltip(Text.literal("Prevents geese from picking up meat items (beef, chicken, fish, etc.)"))
                .setSaveConsumer(config::setBlockMeatFish)
                .setDefaultValue(true)
                .build());
            
            gooseCategory.addEntry(entryBuilder
                .startBooleanToggle(Text.literal("Prevent All Item Pickup"), config.isBlockAll())
                .setTooltip(Text.literal("Prevents geese from picking up any items at all. Overrides weapon and meat settings when enabled."))
                .setSaveConsumer(config::setBlockAll)
                .setDefaultValue(false)
                .build());
            
            return builder.build();
        };
    }
}