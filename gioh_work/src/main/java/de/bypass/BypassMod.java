package de.bypass;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/** GIOH client menu preview: Freecam and visual swing setting only. */
public class BypassMod implements ClientModInitializer {
    static final String ID = "bypass_mod";
    private static KeyMapping menuKey, freecamKey, swingKey;

    @Override
    public void onInitializeClient() {
        Cfg.load();
        KeyMapping.Category cat = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(ID, "main"));
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.bypass_mod.menu", InputConstants.Type.KEYSYM, InputConstants.KEY_K, cat));
        freecamKey = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.bypass_mod.freecam", InputConstants.Type.KEYSYM, InputConstants.KEY_V, cat));
        swingKey = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.bypass_mod.swing", InputConstants.Type.KEYSYM, InputConstants.KEY_G, cat));

        ClientTickEvents.START_CLIENT_TICK.register(mc -> Freecam.preTick());
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (menuKey.consumeClick()) {
                if (mc.screen instanceof GiohMenuScreen) mc.setScreen(null);
                else mc.setScreen(new GiohMenuScreen(mc.screen));
            }
            while (freecamKey.consumeClick()) {
                Freecam.toggle();
                say("Freecam " + (Freecam.on ? "AN" : "AUS"));
            }
            while (swingKey.consumeClick()) {
                Cfg.swingOn = !Cfg.swingOn;
                say("Slow Swing " + (Cfg.swingOn ? "AN" : "AUS"));
            }
            Freecam.frame();
        });
        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Identifier.fromNamespaceAndPath(ID, "overlay"),
            (g, counter) -> {
                Minecraft mc = Minecraft.getInstance();
                if (mc.player == null || mc.options.hideGui) return;
                g.drawString(mc.font, Component.literal("GIOH  |  Freecam: " + (Freecam.on ? "ON" : "OFF")
                    + "  |  Slow Swing: " + (Cfg.swingOn ? "ON" : "OFF") + "  |  K: Menu"), 6, 6, 0xFFE6D9FF, false);
            });
    }

    static void say(String t) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) mc.player.displayClientMessage(Component.literal("[GIOH] " + t), false);
    }
}
