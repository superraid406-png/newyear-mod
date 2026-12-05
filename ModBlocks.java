package com.newyear;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final Block CHRISTMAS_TREE = register("christmas_tree", Block::new,
            BlockBehaviour.Properties.of()
                    .strength(0.5F)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .lightLevel(state -> 9));

    public static final Block GIFT_BOX = register("gift_box", GiftBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(0.4F)
                    .sound(SoundType.WOOL));

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory,
                                  BlockBehaviour.Properties props) {
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, NewYearMod.id(name));
        Block block = factory.apply(props.setId(blockKey));

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, NewYearMod.id(name));
        BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
        Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);

        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(tab -> {
            tab.accept(CHRISTMAS_TREE);
            tab.accept(GIFT_BOX);
        });
    }
}
