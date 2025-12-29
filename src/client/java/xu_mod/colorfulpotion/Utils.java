package xu_mod.colorfulpotion;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;

import java.util.HashMap;
import java.util.List;

public class Utils {
    public static final int MAX_COLORFUL_POTION_REGISTRY = 10000;

    public static final HashMap<ResourceLocation, Integer> CIFMEID = new HashMap<>();  // Config Index Form Mob Effect ID
    public static final HashMap<ResourceLocation, Integer> CIFPID = new HashMap<>();  // Config Index Form Potion ID

    public static float getFixedFloat(int i, int indexing) {
        return (float) (i + 1) / (float) indexing;
    }

    public static float getColorByMobEffect(ItemStack potionLikeItem) {
        Potion potionData = PotionUtils.getPotion(potionLikeItem);
        List<MobEffectInstance> effects = potionData.getEffects();
        if (effects.isEmpty()) {
            return getFixedFloat(-1, MAX_COLORFUL_POTION_REGISTRY);
        }
        ResourceLocation effectId = BuiltInRegistries.MOB_EFFECT.getKey(potionData.getEffects().get(0).getEffect());
        return getFixedFloat(getConfigIndexFromMobEffectID(effectId), MAX_COLORFUL_POTION_REGISTRY);
    }

    public static float getColorByPotion(ItemStack potionLikeItem) {
        Potion potionData = PotionUtils.getPotion(potionLikeItem);
        ResourceLocation potionId = BuiltInRegistries.POTION.getKey(potionData);
        return getFixedFloat(getConfigIndexFromPotionID(potionId), MAX_COLORFUL_POTION_REGISTRY);
    }

    public static int getConfigIndexFromMobEffectID(ResourceLocation mobEffectID) {
        if (mobEffectID == null) {
            return -1;
        }
        String[] effectRegistry = ColorfulPotionClient.config.colorfulPotionRegistryByMobEffect;
        if (CIFMEID.containsKey(mobEffectID)) {
            return CIFMEID.get(mobEffectID);
        }
        if (effectRegistry.length == 0) {
            return -1;
        }
        for (int i = 0; i < effectRegistry.length; i++) {
            if (mobEffectID.toString().equals(effectRegistry[i])) {
                CIFMEID.put(mobEffectID, i);
                return i;
            }
        }
        CIFMEID.put(mobEffectID, -1);
        return -1;
    }

    public static int getConfigIndexFromPotionID(ResourceLocation potionID) {
        if (potionID == null) {
            return -1;
        }
        String[] potionRegistry = ColorfulPotionClient.config.colorfulPotionRegistryByPotion;
        if (CIFPID.containsKey(potionID)) {
            return CIFPID.get(potionID);
        }
        if (potionRegistry.length == 0) {
            return -1;
        }
        for (int i = 0; i < potionRegistry.length; i++) {
            if (potionID.toString().equals(potionRegistry[i])) {
                CIFPID.put(potionID, i);
                return i;
            }
        }
        CIFPID.put(potionID, -1);
        return -1;
    }
}
