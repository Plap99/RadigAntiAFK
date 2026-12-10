package com.radig.antiafk.forge;

import com.radig.antiafk.RadigAntiAFK;
import com.radig.antiafk.client.AntiAfkClient;
import com.radig.antiafk.client.AntiAfkHud;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(RadigAntiAFK.MOD_ID)
public final class RadigAntiAFKForge {
    public RadigAntiAFKForge() {
        RegisterKeyMappingsEvent.BUS.addListener(AntiAfkClient::registerKeys);
        TickEvent.ClientTickEvent.Post.BUS.addListener(AntiAfkClient::onForgeClientTick);
        AddGuiOverlayLayersEvent.BUS.addListener(AntiAfkHud::registerForgeHud);
        AntiAfkClient.initializeForge();
    }
}
