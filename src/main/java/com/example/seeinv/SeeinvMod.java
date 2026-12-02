package com.example.seeinv;

import net.fabricmc.api.ModInitializer;

public class SeeinvMod implements ModInitializer {
    public static final String MOD_ID = "seeinv";

    @Override
    public void onInitialize() {
        ModCommands.init();
    }
}