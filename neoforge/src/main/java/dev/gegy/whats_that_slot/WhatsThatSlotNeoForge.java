package dev.gegy.whats_that_slot;

import dev.gegy.whats_that_slot.ui.SlotQueryInput;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@Mod(value = WhatsThatSlot.ID, dist = Dist.CLIENT)
public final class WhatsThatSlotNeoForge {
    public WhatsThatSlotNeoForge(IEventBus modBus) {
        WhatsThatSlot.isDevelopment = !FMLEnvironment.production;
        modBus.addListener(this::registerKeyMappings);
    }

    private void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(SlotQueryInput.QUERY_KEY);
    }
}
