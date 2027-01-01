package dev.gegy.whats_that_slot;

import dev.gegy.whats_that_slot.ui.SlotQueryInput;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;

public final class WhatsThatSlotInitializer implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        WhatsThatSlot.isDevelopment = FabricLoader.getInstance().isDevelopmentEnvironment();
        KeyBindingHelper.registerKeyBinding(SlotQueryInput.QUERY_KEY);
    }
}
