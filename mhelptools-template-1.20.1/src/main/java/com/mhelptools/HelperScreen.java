package com.mhelptools;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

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
        super(Text.literal("MHelpTools"));
    }

    @Override
    protected void init() {
        panelX = (this.width - PANEL_W) / 2;
        panelY = (this.height - PANEL_H) / 2;

        int tabW = (PANEL_W - 40) / 3;
        int tabY = panelY + 40;

        // Вкладки-заглушки: наполним на следующих этапах
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.mhelptools.tab.helper"), b -> {})
                .dimensions(panelX + 10, tabY, tabW, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.mhelptools.tab.cheats"), b -> {})
                .dimensions(panelX + 15 + tabW, tabY, tabW, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.mhelptools.tab.pranks"), b -> {})
                .dimensions(panelX + 20 + tabW * 2, tabY, tabW, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, COLOR_BACKDROP);
        context.fill(panelX, panelY, panelX + PANEL_W, panelY + PANEL_H, COLOR_PANEL);
        context.fill(panelX, panelY, panelX + PANEL_W, panelY + 28, COLOR_HEADER);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title,
                this.width / 2, panelY + 10, COLOR_WHITE);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
