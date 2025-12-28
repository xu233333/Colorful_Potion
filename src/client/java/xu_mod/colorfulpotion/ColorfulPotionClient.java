package xu_mod.colorfulpotion;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.Toml4jConfigSerializer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.item.ClampedItemPropertyFunction;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ColorfulPotionClient implements ClientModInitializer {

	public static final String MOD_ID = "colorful_potion";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static ModConfig config;

	public static ResourceLocation mRL(String path) {  // Mod Resource Location
		return new ResourceLocation(MOD_ID, path);
	}

	@Override
	public void onInitializeClient() {
		AutoConfig.register(ModConfig.class, Toml4jConfigSerializer::new);
		config = AutoConfig.getConfigHolder(ModConfig.class).getConfig();
		ClampedItemPropertyFunction mobEffectPF = (stack, world, entity, time) -> Utils.getColorByMobEffect(stack);
		ClampedItemPropertyFunction potionPF = (stack, world, entity, time) -> Utils.getColorByPotion(stack);
		ItemProperties.register(Items.POTION, mRL("mob_effect"), mobEffectPF);
		ItemProperties.register(Items.POTION, mRL("potion"), potionPF);
		ItemProperties.register(Items.SPLASH_POTION, mRL("mob_effect"), mobEffectPF);
		ItemProperties.register(Items.SPLASH_POTION, mRL("potion"), potionPF);
		ItemProperties.register(Items.LINGERING_POTION, mRL("mob_effect"), mobEffectPF);
		ItemProperties.register(Items.LINGERING_POTION, mRL("potion"), potionPF);
		ItemProperties.register(Items.TIPPED_ARROW, mRL("mob_effect"), mobEffectPF);
		ItemProperties.register(Items.TIPPED_ARROW, mRL("potion"), potionPF);
	}
}