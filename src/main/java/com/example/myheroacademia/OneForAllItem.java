package com.example.myheroacademia;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.List;

/**
 * One For All: right-click to unleash a Plus Ultra smash that launches nearby enemies.
 */
public class OneForAllItem extends Item {
    public OneForAllItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) level;
            AABB box = player.getBoundingBox().inflate(5.0D);
            List<LivingEntity> targets = serverLevel.getEntitiesOfClass(LivingEntity.class, box,
                    e -> e != player && e.isAlive());
            for (LivingEntity target : targets) {
                target.hurtMarked = true;
                target.hurt(player.damageSources().playerAttack(player), 6.0F);
                target.push(
                        target.getX() - player.getX(),
                        0.8D,
                        target.getZ() - player.getZ());
            }
            level.playSound(null, player.blockPosition(),
                    SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 1.0F, 1.2F);
            player.getCooldowns().addCooldown(new ItemStack(this), 200);
            player.displayClientMessage(Component.literal("PLUS ULTRA!!"), true);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
