package com.untitledduck.addon.mixin;

import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class DuckAddonMixinPlugin implements IMixinConfigPlugin {
    
    @Override
    public void onLoad(String mixinPackage) {
        // Called when the plugin loads
    }
    
    @Override
    public String getRefMapperConfig() {
        return null;
    }
    
    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        // Only apply GooseEntityPickupMixin if UntitledDuckMod is present
        if (mixinClassName.contains("GoosePickupAndEquipMixin")) {
            boolean isModLoaded = FabricLoader.getInstance().isModLoaded("untitledduckmod");
            if (isModLoaded) {
                System.out.println("UntitledDuckAddon: Applying GoosePickupAndEquipMixin - UntitledDuckMod detected");
            } else {
                System.out.println("UntitledDuckAddon: Skipping GoosePickupAndEquipMixin - UntitledDuckMod not found");
            }
            return isModLoaded;
        }
        return true;
    }
    
    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
        // Accept target classes
    }
    
    @Override
    public List<String> getMixins() {
        return null;
    }
    
    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        // Called before applying mixin
    }
    
    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        // Called after applying mixin
    }
}