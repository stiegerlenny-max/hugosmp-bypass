package de.bypass;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Simple GIOH-themed settings menu. */
public final class GiohMenuScreen extends Screen {
    private final Screen parent;
    private static final int PURPLE = 0xFF9B5CFF;

    public GiohMenuScreen(Screen parent) {
        super(Component.literal("GIOH CLIENT"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int w = 190;
        int x = (this.width - w) / 2;
        int y = this.height / 2 - 68;
        addRenderableWidget(Button.builder(label("Freecam", Freecam.on), b -> {
            Freecam.toggle(); refreshLabels();
        }).bounds(x, y, w, 20).build());
        addRenderableWidget(Button.builder(label("Slow Swing", Cfg.swingOn), b -> {
            Cfg.swingOn = !Cfg.swingOn; refreshLabels();
        }).bounds(x, y + 25, w, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Auto Relog: noch nicht implementiert"), b -> {}).bounds(x, y + 50, w, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Motion Blur: noch nicht implementiert"), b -> {}).bounds(x, y + 75, w, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Schließen (ESC)"), b -> onClose()).bounds(x, y + 105, w, 20).build());
    }

    private Component label(String name, boolean on) {
        return Component.literal(name + ": " + (on ? "AN" : "AUS"));
    }

    private void refreshLabels() {
        clearWidgets();
        init();
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        renderBackground(g, mouseX, mouseY, delta);
        int left = this.width / 2 - 112;
        int top = this.height / 2 - 104;
        g.fill(left, top, left + 224, top + 202, 0xE8101018);
        g.fill(left, top, left + 224, top + 3, PURPLE);
        g.drawCenteredString(this.font, Component.literal("GIOH CLIENT"), this.width / 2, top + 13, 0xFFFFFFFF);
        g.drawCenteredString(this.font, Component.literal("Minecraft 1.21.11 • Fabric"), this.width / 2, top + 29, 0xFFB7A0E8);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public void onClose() {
        Minecraft.getInstance().setScreen(parent);
    }
}
