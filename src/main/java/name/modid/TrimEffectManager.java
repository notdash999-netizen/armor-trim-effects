package name.modid;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.HashMap;
import java.util.Map;

public class TrimEffectManager {
    
    // Map trim patterns to their effects
    private static final Map<String, RegistryEntry<net.minecraft.entity.effect.StatusEffect>> TRIM_EFFECTS = new HashMap<>();
    
    static {
        TRIM_EFFECTS.put("spire", StatusEffects.STRENGTH);
        TRIM_EFFECTS.put("eye", StatusEffects.REGENERATION);
        TRIM_EFFECTS.put("snout", StatusEffects.FIRE_RESISTANCE);
        TRIM_EFFECTS.put("rib", StatusEffects.HASTE);
        TRIM_EFFECTS.put("vex", StatusEffects.INVISIBILITY);
        TRIM_EFFECTS.put("ward", StatusEffects.ABSORPTION);
        TRIM_EFFECTS.put("tide", StatusEffects.CONDUIT_POWER);
        TRIM_EFFECTS.put("wild", StatusEffects.HERO_OF_THE_VILLAGE);
        TRIM_EFFECTS.put("coast", StatusEffects.WATER_BREATHING);
        TRIM_EFFECTS.put("dune", StatusEffects.SPEED);
        TRIM_EFFECTS.put("sentry", StatusEffects.RESISTANCE);
        TRIM_EFFECTS.put("wayfinder", StatusEffects.SLOW_FALLING);
        TRIM_EFFECTS.put("shaper", StatusEffects.LUCK);
        TRIM_EFFECTS.put("silence", StatusEffects.HEALTH_BOOST);
        TRIM_EFFECTS.put("raiser", StatusEffects.SATURATION);
        TRIM_EFFECTS.put("host", StatusEffects.GLOWING);
        TRIM_EFFECTS.put("flow", StatusEffects.JUMP_BOOST);
        TRIM_EFFECTS.put("bolt", StatusEffects.DOLPHINS_GRACE);
    }
    
    public static void checkAndApplyTrimEffects(ServerPlayerEntity player) {
        // Get all armor pieces
        ItemStack helmet = player.getInventory().getStack(39); // helmet slot
        ItemStack chestplate = player.getInventory().getStack(38); // chestplate slot
        ItemStack leggings = player.getInventory().getStack(37); // leggings slot
        ItemStack boots = player.getInventory().getStack(36); // boots slot
        
        // Check if all pieces are armor and have trims
        if (!isArmorWithTrim(helmet) || !isArmorWithTrim(chestplate) || 
            !isArmorWithTrim(leggings) || !isArmorWithTrim(boots)) {
            // Remove all trim effects if not a full set
            removeAllTrimEffects(player);
            return;
        }
        
        // Get trim patterns
        String helmetTrim = getTrimPattern(helmet);
        String chestplateTrim = getTrimPattern(chestplate);
        String leggingsTrim = getTrimPattern(leggings);
        String bootsTrim = getTrimPattern(boots);
        
        // Check if all pieces have the same trim pattern
        if (helmetTrim != null && helmetTrim.equals(chestplateTrim) && 
            helmetTrim.equals(leggingsTrim) && helmetTrim.equals(bootsTrim)) {
            
            // Apply the corresponding effect
            RegistryEntry<net.minecraft.entity.effect.StatusEffect> effect = TRIM_EFFECTS.get(helmetTrim);
            if (effect != null) {
                // Check if player already has this effect from our mod
                if (!player.hasStatusEffect(effect) || !isOurEffect(player, effect)) {
                    // Remove other trim effects first
                    removeAllTrimEffects(player);
                    // Apply the new effect with a long duration (effectively permanent while wearing)
                    player.addStatusEffect(new StatusEffectInstance(effect, 72000, 0, false, false, true));
                    ATE.LOGGER.info("Applied {} effect to player {} for full {} trim set", 
                        effect.value().getTranslationKey(), player.getName().getString(), helmetTrim);
                }
            }
        } else {
            // Mixed trims or incomplete set - remove all effects
            removeAllTrimEffects(player);
        }
    }
    
    private static boolean isArmorWithTrim(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        // For now, we'll use a simple check - this will be improved later
        // Check if the item name contains trim information (basic fallback)
        String itemName = stack.toString().toLowerCase();
        return itemName.contains("trim");
    }
    
    private static String getTrimPattern(ItemStack stack) {
        if (!isArmorWithTrim(stack)) {
            return null;
        }
        
        // For testing purposes, we'll return a default pattern
        // This will be improved in later phases
        String itemString = stack.toString().toLowerCase();
        
        // Check for each trim pattern in the item string
        for (String pattern : TRIM_EFFECTS.keySet()) {
            if (itemString.contains(pattern)) {
                return pattern;
            }
        }
        
        // Default to spire for testing if we can't detect the pattern
        return "spire";
    }
    
    private static boolean isOurEffect(ServerPlayerEntity player, RegistryEntry<net.minecraft.entity.effect.StatusEffect> effect) {
        StatusEffectInstance instance = player.getStatusEffect(effect);
        return instance != null && instance.isAmbient();
    }
    
    private static void removeAllTrimEffects(ServerPlayerEntity player) {
        for (RegistryEntry<net.minecraft.entity.effect.StatusEffect> effect : TRIM_EFFECTS.values()) {
            if (player.hasStatusEffect(effect)) {
                // Only remove if it's our effect (check if it has the ambient flag set to true)
                StatusEffectInstance instance = player.getStatusEffect(effect);
                if (instance != null && instance.isAmbient()) {
                    player.removeStatusEffect(effect);
                }
            }
        }
    }
}
