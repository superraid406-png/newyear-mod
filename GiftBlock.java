package com.newyear;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** Подарунок: ПКМ — відкриває і дає випадковий приз. */
public class GiftBlock extends Block {
    private static final Item[] PRIZES = {
            Items.COOKIE, Items.COOKIE, Items.PUMPKIN_PIE, Items.GOLDEN_APPLE,
            Items.EMERALD, Items.DIAMOND, Items.FIREWORK_ROCKET, Items.SNOWBALL
    };

    public GiftBlock(BlockBehaviour.Properties props) {
        super(props);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                               Player player, BlockHitResult hit) {
        if (!level.isClientSide()) {
            Item prize = PRIZES[level.getRandom().nextInt(PRIZES.length)];
            int count = (prize == Items.COOKIE || prize == Items.SNOWBALL || prize == Items.FIREWORK_ROCKET)
                    ? 2 + level.getRandom().nextInt(4)
                    : 1;
            level.removeBlock(pos, false);
            Block.popResource(level, pos, new ItemStack(prize, count));
            level.playSound(null, pos, SoundEvents.PLAYER_LEVELUP, SoundSource.BLOCKS, 1.0F, 1.2F);
        }
        return InteractionResult.SUCCESS;
    }
}
