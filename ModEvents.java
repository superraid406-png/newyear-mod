package com.newyear;

import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class ModEvents {
    public static void initialize() {
        AttackEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            if (!level.isClientSide() && entity instanceof LivingEntity target) {
                ItemStack held = player.getItemInHand(hand);
                if (held.is(ModItems.FROST_SWORD)) {
                    // Крижаний меч: уповільнює ціль на 5 секунд
                    target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 1));
                } else if (held.is(ModItems.CANDY_SWORD)) {
                    // Льодяниковий меч: дає вам швидкість на 3 секунди
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 60, 0));
                }
            }
            return InteractionResult.PASS;
        });
    }
}
