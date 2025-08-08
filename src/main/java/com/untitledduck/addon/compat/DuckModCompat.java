package com.untitledduck.addon.compat;

import com.untitledduck.addon.DuckAddon;
import com.untitledduck.addon.config.DuckAddonConfig;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;

/**
 * Compatibility tweaks for Untitled Duck Mod
 */
public class DuckModCompat {
    
    public static void initialize() {
        DuckAddon.LOGGER.info("Initializing Duck Mod tweaks");
        
        // Prevent ducks from accepting fish (if enabled)
        preventDuckFishFeeding();
        
        // Replace fish caught by ducks with kelp (if enabled)
        replaceDuckFishWithKelp();
        
        // Initialize goose tweaks
        GooseCompat.initialize();
    }
    
    private static void preventDuckFishFeeding() {
        UseEntityCallback.EVENT.register(DuckModCompat::onEntityInteraction);
        DuckAddon.LOGGER.debug("Registered duck fish feeding prevention");
    }
    
    private static void replaceDuckFishWithKelp() {
        ServerTickEvents.END_WORLD_TICK.register(DuckModCompat::replaceFishInDuckHands);
        DuckAddon.LOGGER.debug("Registered duck fish replacement system");
    }
    
    private static ActionResult onEntityInteraction(PlayerEntity player, World world, Hand hand, Entity entity, EntityHitResult hitResult) {
        DuckAddonConfig config = DuckAddonConfig.getInstance();
        
        // Check if fish feeding prevention is enabled
        if (!config.isPreventFishFeeding()) {
            return ActionResult.PASS;
        }
        
        // Check if this is a duck entity
        if (entity.getClass().getSimpleName().contains("Duck")) {
            ItemStack itemStack = player.getStackInHand(hand);
            
            // Prevent feeding fish to ducks
            if (itemStack.isIn(ItemTags.FISHES)) {
                DuckAddon.LOGGER.debug("Prevented fish feeding to duck entity");
                return ActionResult.FAIL;
            }
        }
        
        return ActionResult.PASS;
    }
    
    private static void replaceFishInDuckHands(ServerWorld world) {
        DuckAddonConfig config = DuckAddonConfig.getInstance();
        
        // Check if fish replacement is enabled
        if (!config.isReplaceFishWithKelp()) {
            return;
        }
        
        // Check all entities in the world
        world.iterateEntities().forEach(entity -> {
            // Check if this is a duck entity (by class name since we can't import the actual class)
            if (entity.getClass().getSimpleName().contains("Duck")) {
                try {
                    // Cast to LivingEntity to access equipment methods
                    if (entity instanceof net.minecraft.entity.LivingEntity livingEntity) {
                        // Get the item in the duck's main hand
                        ItemStack mainHandStack = livingEntity.getStackInHand(Hand.MAIN_HAND);
                        
                        // If it's holding fish, replace with kelp
                        if (!mainHandStack.isEmpty() && mainHandStack.isIn(ItemTags.FISHES)) {
                            ItemStack kelp = new ItemStack(Items.KELP);
                            livingEntity.setStackInHand(Hand.MAIN_HAND, kelp);
                            livingEntity.equipStack(EquipmentSlot.MAINHAND, kelp);
                            DuckAddon.LOGGER.debug("Replaced duck's fish with kelp");
                        }
                    }
                } catch (Exception e) {
                    // Ignore errors - might not be the right type of entity
                }
            }
        });
    }
}