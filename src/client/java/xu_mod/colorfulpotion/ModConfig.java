package xu_mod.colorfulpotion;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.cloth.clothconfig.shadowed.blue.endless.jankson.Comment;

// 没有用ModMenuApi的必要
@Config(name = "colorfulpotion")
public class ModConfig implements ConfigData {
    @Comment("colorful potion registry by mob effect. Default: []")
    public String[] colorfulPotionRegistryByMobEffect = {};

    @Comment("colorful potion registry by potion. Default: []")
    public String[] colorfulPotionRegistryByPotion = {};
}
