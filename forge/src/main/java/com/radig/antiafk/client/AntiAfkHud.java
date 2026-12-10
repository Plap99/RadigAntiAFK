package com.radig.antiafk.client;

import com.radig.antiafk.RadigAntiAFK;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
import net.minecraftforge.client.gui.overlay.ForgeLayeredDraw;

public final class AntiAfkHud {
    private static final Identifier HUD_LAYER = Identifier.fromNamespaceAndPath(RadigAntiAFK.MOD_ID, "anti_afk_status");

    private AntiAfkHud() {}

    public static void registerForgeHud(AddGuiOverlayLayersEvent event) {
        event.getLayeredDraw().add(ForgeLayeredDraw.PRE_SLEEP_STACK, HUD_LAYER, (graphics, tickDelta) -> {
            if (!AntiAfkClient.isEnabled()) return;
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.player == null) return;
            String text = "Anti-AFK: ON | Próxima acción: " + AntiAfkClient.getSecondsUntilNextAction() + "s";
            float scale = 0.75f;
            graphics.pose().pushMatrix();
            graphics.pose().scale(scale, scale);
            graphics.text(minecraft.font, text, (int) (10 / scale), (int) (10 / scale), 0xFF55FF55, true);
            graphics.pose().popMatrix();
        });
    }
}
