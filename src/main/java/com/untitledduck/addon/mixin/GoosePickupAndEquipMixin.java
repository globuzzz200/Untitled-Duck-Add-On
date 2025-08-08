package com.untitledduck.addon.mixin;

import com.untitledduck.addon.config.DuckAddonConfig;

import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.untitledduckmod.common.entity.GooseEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Untitled Duck Mod (UDM) Goose mixin:
 * - Blocks pickup of weapons, meat, and fish
 * - Cancels equipping of weapons
 *
 * Targets the actual override points found in UDM 0.8.1 for MC 1.21.1:
 *   public boolean canPickupItem(ItemStack stack)
 *   protected void loot(ServerWorld world, ItemEntity item)
 *   public ItemStack tryEquip(ServerWorld world, ItemStack equipment)
 */
@Mixin(GooseEntity.class)
public abstract class GoosePickupAndEquipMixin {

    @Unique private static final Logger DUCKADDON_LOG = LogManager.getLogger("UntitledDuckAddon");

    // --- canPickupItem(ItemStack) ---
    @Inject(
        method = "canPickupItem(Lnet/minecraft/item/ItemStack;)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private void duckAddon$blockCanPickup(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        DuckAddonConfig cfg = DuckAddonConfig.get();
        boolean block = cfg.blockAll
            || (cfg.blockWeapons && duckAddon$isWeapon(stack))
            || (cfg.blockMeatFish && (duckAddon$isMeat(stack) || duckAddon$isFish(stack)));
        if (cfg.debug) {
            DUCKADDON_LOG.info("[UntitledDuckAddon] Goose.canPickupItem? stack={} -> {}", stack.getItem().toString(), block ? "DENY (config)" : "ALLOW");
        }
        if (block) {
            cir.setReturnValue(false);
        }
    }

    // --- loot(ServerWorld, ItemEntity) ---
    @Inject(
        method = "loot(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/ItemEntity;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void duckAddon$blockLoot(ServerWorld world, ItemEntity item, CallbackInfo ci) {
        DuckAddonConfig cfg = DuckAddonConfig.get();
        ItemStack stack = item.getStack();
        boolean block = cfg.blockAll
            || (cfg.blockWeapons && duckAddon$isWeapon(stack))
            || (cfg.blockMeatFish && (duckAddon$isMeat(stack) || duckAddon$isFish(stack)));
        if (cfg.debug) {
            DUCKADDON_LOG.info("[UntitledDuckAddon] Goose.loot HEAD: item={} (will be {}cancelled)", stack.getItem().toString(), block ? "" : "NOT ");
        }
        if (block) {
            ci.cancel();
        }
    }

    // --- tryEquip(ServerWorld, ItemStack): ItemStack ---
    @Inject(
        method = "tryEquip(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/ItemStack;",
        at = @At("HEAD"),
        cancellable = true
    )
    private void duckAddon$blockTryEquip(ServerWorld world, ItemStack equipment, CallbackInfoReturnable<ItemStack> cir) {
        DuckAddonConfig cfg = DuckAddonConfig.get();
        boolean block = cfg.blockAll
            || (cfg.blockWeapons && duckAddon$isWeapon(equipment))
            || (cfg.blockMeatFish && (duckAddon$isMeat(equipment) || duckAddon$isFish(equipment)));
        if (cfg.debug) {
            DUCKADDON_LOG.info("[UntitledDuckAddon] Goose.tryEquip HEAD: equipment={} (weapon? {}, blockWeapons? {}, blockAll? {})", equipment.getItem().toString(), duckAddon$isWeapon(equipment), cfg.blockWeapons, cfg.blockAll);
        }
        if (block) {
            // Return EMPTY to signal "do not equip"
            cir.setReturnValue(ItemStack.EMPTY);
        }
    }

    // --- helpers ---

    @Unique
    private static boolean duckAddon$isMeat(ItemStack s) {
        return s.isOf(Items.BEEF) || s.isOf(Items.PORKCHOP) || s.isOf(Items.MUTTON)
            || s.isOf(Items.CHICKEN) || s.isOf(Items.RABBIT) || s.isOf(Items.ROTTEN_FLESH)
            || s.isOf(Items.COOKED_BEEF) || s.isOf(Items.COOKED_PORKCHOP)
            || s.isOf(Items.COOKED_MUTTON) || s.isOf(Items.COOKED_CHICKEN)
            || s.isOf(Items.COOKED_RABBIT);
    }

    @Unique
    private static boolean duckAddon$isFish(ItemStack s) {
        return s.isOf(Items.COD) || s.isOf(Items.SALMON)
            || s.isOf(Items.TROPICAL_FISH) || s.isOf(Items.PUFFERFISH)
            || s.isOf(Items.COOKED_COD) || s.isOf(Items.COOKED_SALMON);
    }

    @Unique
    private static boolean duckAddon$isWeapon(ItemStack s) {
        return s.isOf(Items.WOODEN_SWORD) || s.isOf(Items.STONE_SWORD)
            || s.isOf(Items.IRON_SWORD) || s.isOf(Items.GOLDEN_SWORD)
            || s.isOf(Items.DIAMOND_SWORD) || s.isOf(Items.NETHERITE_SWORD)
            || s.isOf(Items.WOODEN_AXE) || s.isOf(Items.STONE_AXE) || s.isOf(Items.IRON_AXE)
            || s.isOf(Items.GOLDEN_AXE) || s.isOf(Items.DIAMOND_AXE) || s.isOf(Items.NETHERITE_AXE)
            || s.isOf(Items.TRIDENT);
    }
}