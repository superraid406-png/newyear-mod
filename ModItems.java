package com.newyear;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class ModItems {
    // Льодяниковий меч: трохи міцніший за залізний
    public static final ToolMaterial CANDY_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL, // які блоки не дропаються
            300,                               // міцність
            6.0F,                              // швидкість копання
            2.0F,                              // бонус до шкоди
            15,                                // зачарованість
            ItemTags.IRON_TOOL_MATERIALS       // чим лагодити
    );

    // Крижаний меч: трохи кращий за алмазний
    public static final ToolMaterial FROST_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            900,
            8.0F,
            3.5F,
            12,
            ItemTags.DIAMOND_TOOL_MATERIALS
    );

    public static final Item CANDY_SWORD = register("candy_sword", Item::new,
            new Item.Properties().sword(CANDY_MATERIAL, 3.0F, -2.4F));

    public static final Item FROST_SWORD = register("ice_sword", Item::new,
            new Item.Properties().sword(FROST_MATERIAL, 3.0F, -2.4F));

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, NewYearMod.id(name));
        Item item = factory.apply(props.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(tab -> {
            tab.accept(CANDY_SWORD);
            tab.accept(FROST_SWORD);
        });
    }
}
