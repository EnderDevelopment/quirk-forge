package com.example.myheroacademia;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

/**
 * A hero's energy drink: short burst of speed and strength.
 */
public class EnergyDrinkItem extends Item {
    public EnergyDrinkItem(Properties properties) {
        super(properties
                .food(new FoodProperties(4, 0.4F, true), drinkConsumable()));
    }

    private static Consumable drinkConsumable() {
        return Consumables.defaultDrink()
                .onConsume(new ApplyStatusEffectsConsumeEffect(
                        new MobEffectInstance(MobEffects.SPEED, 400, 1)))
                .onConsume(new ApplyStatusEffectsConsumeEffect(
                        new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 400, 0)))
                .build();
    }
}
