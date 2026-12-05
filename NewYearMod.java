package com.newyear;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class NewYearMod implements ModInitializer {
    public static final String MOD_ID = "newyear";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        ModItems.initialize();
        ModEvents.initialize();
    }
}
