# Colorful Potion

仅客户端

添加2个药水模型覆写条件 分度值1/10000 用于为不同药水渲染不同模型

[模型覆写Wiki](https://zh.minecraft.wiki/w/%E6%A8%A1%E5%9E%8B/%E6%A8%A1%E5%9E%8B%E8%A6%86%E5%86%99?variant=zh-cn)

模型覆写样例 potion.json:
```json
{
    "parent": "item/generated",
    "textures": {
        "layer0": "item/potion_overlay",
        "layer1": "item/potion"
    },
    "overrides": [
        {
            "predicate": {
                "colorful_potion:mob_effect": 0.0001
            },
            "model": "item/lingering_potion"
        },
        {
            "predicate": {
                "colorful_potion:mob_effect": 0.0002
            },
            "model": "item/splash_potion"
        }
    ]
}
```

用配置文件来指定药水效果对应的ID 药水效果ID为药水第一个效果的ID

样例:
```toml
colorfulPotionRegistryByMobEffect = ["minecraft:speed", "minecraft:strength"]
colorfulPotionRegistryByPotion = []
```

上面两个样例加起来之后 速度药水会使用滞留药水模型 力量药水会使用喷溅药水模型

[药水效果ID_Wiki](https://zh.minecraft.wiki/w/%E7%8A%B6%E6%80%81%E6%95%88%E6%9E%9C)
[药水ID_Wiki](https://zh.minecraft.wiki/w/%E8%8D%AF%E6%B0%B4%E6%95%88%E6%9E%9C)

如果有其他版本的需求 可以在Issues提出 我会提供一个临时版本