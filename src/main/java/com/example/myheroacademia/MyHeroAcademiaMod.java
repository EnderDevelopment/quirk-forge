package com.example.myheroacademia;

import com.mojang.brigadier.Command;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod("myheroacademia")
public final class MyHeroAcademiaMod {
    public static final String MOD_ID = "myheroacademia";

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

    public static final RegistryObject<Item> ONE_FOR_ALL = ITEMS.register("one_for_all",
            () -> new OneForAllItem(new Item.Properties().setId(ITEMS.key("one_for_all"))));
    public static final RegistryObject<Item> RECOVERY_DRINK = ITEMS.register("recovery_drink",
            () -> new RecoveryDrinkItem(new Item.Properties().setId(ITEMS.key("recovery_drink"))));
    public static final RegistryObject<Item> ENERGY_DRINK = ITEMS.register("energy_drink",
            () -> new EnergyDrinkItem(new Item.Properties().setId(ITEMS.key("energy_drink"))));
    public static final RegistryObject<Item> HERO_LICENSE = ITEMS.register("hero_license",
            () -> new Item(new Item.Properties().setId(ITEMS.key("hero_license"))));

    public MyHeroAcademiaMod(FMLJavaModLoadingContext context) {
        ITEMS.register(context.getModBusGroup());
        BuildCreativeModeTabContentsEvent.BUS.addListener(MyHeroAcademiaMod::addCreative);
        RegisterCommandsEvent.BUS.addListener(MyHeroAcademiaMod::onRegisterCommands);
        PlayerEvent.PlayerLoggedInEvent.BUS.addListener(MyHeroAcademiaMod::onPlayerJoin);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ONE_FOR_ALL);
            event.accept(HERO_LICENSE);
        }
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(RECOVERY_DRINK);
            event.accept(ENERGY_DRINK);
        }
    }

    private static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("quirk").executes(ctx -> {
            ctx.getSource().sendSuccess(() -> Component.literal(
                    "Your quirk: 'Plus Ultra' — right-click One For All to smash, drink an Energy Drink for a speed burst!"), false);
            return Command.SINGLE_SUCCESS;
        }));
    }

    private static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            player.sendSystemMessage(Component.literal("Welcome to U.A. High! Go beyond — PLUS ULTRA!"));
        }
    }
}
