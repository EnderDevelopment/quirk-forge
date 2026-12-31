package com.example.myheroacademia;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

/**
 * Recovery Girl's drink: heals you up when eaten.
 */
public class RecoveryDrinkItem extends Item {
    public RecoveryDrinkItem(Properties properties) {
        super(properties
                .food(new net.minecraft.world.food.FoodProperties(6, 0.8F, true), drinkConsumable()));
    }

    private static Consumable drinkConsumable() {
        return Consumables.defaultDrink()
                .onConsume(new ApplyStatusEffectsConsumeEffect(
                        new MobEffectInstance(MobEffects.REGENERATION, 200, 1)))
                .onConsume(new ApplyStatusEffectsConsumeEffect(
                        new MobEffectInstance(MobEffects.ABSORPTION, 200, 1)))
                .build();
    }
}
