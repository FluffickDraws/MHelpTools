package com.mhelptools;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class HelperScreen extends Screen {
    // Цвета в формате ARGB
    private static final int COLOR_BACKDROP = 0xAA06140D; // затемнение фона
    private static final int COLOR_PANEL    = 0xFF0F2A1E; // тёмно-зелёный
    private static final int COLOR_HEADER   = 0xFF7A1F3D; // бордовый
    private static final int COLOR_WHITE    = 0xFFFFFFFF; // белый

    private static final int PANEL_W = 320;
    private static final int PANEL_H = 200;

    private int panelX;
    private int panelY;

    public HelperScreen() {
        super(Component.literal("MHelpTools"));
    }

    @Override
    protected void init() {
        panelX = (this.width - PANEL_W) / 2;
        panelY = (this.height - PANEL_H) / 2;

        int tabW = (PANEL_W - 40) / 3;
        int tabY = panelY + 40;

        // Вкладки-заглушки: наполним на следующих этапах
        addRenderableWidget(Button.builder(Component.translatable("gui.mhelptools.tab.helper"), b -> {})
                .bounds(panelX + 10, tabY, tabW, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("gui.mhelptools.tab.cheats"), b -> {})
                .bounds(panelX + 15 + tabW, tabY, tabW, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("gui.mhelptools.tab.pranks"), b -> {})
                .bounds(panelX + 20 + tabW * 2, tabY, tabW, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        graphics.fill(0, 0, this.width, this.height, COLOR_BACKDROP);
        graphics.fill(panelX, panelY, panelX + PANEL_W, panelY + PANEL_H, COLOR_PANEL);
        graphics.fill(panelX, panelY, panelX + PANEL_W, panelY + 28, COLOR_HEADER);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, panelY + 10, COLOR_WHITE);

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
