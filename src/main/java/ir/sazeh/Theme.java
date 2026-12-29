package ir.sazeh;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

/** flat dark-blue buttons with a gold highlight, used by every screen of the mod */
public class Theme {
    static class Flat extends Button {
        Flat(int x, int y, int w, int h, Component text, OnPress press) { super(x, y, w, h, text, press, DEFAULT_NARRATION); }

        @Override
        public void renderWidget(GuiGraphics g, int mx, int my, float pt) {
            int x = getX(), y = getY(), x2 = x + getWidth(), y2 = y + getHeight();
            boolean hot = isHoveredOrFocused() && active;
            g.fill(x, y, x2, y2, hot ? 0xFFFFC857 : 0xFF3B4A7A);
            g.fillGradient(x + 1, y + 1, x2 - 1, y2 - 1, hot ? 0xFF34447A : 0xFF232D50, hot ? 0xFF26335E : 0xFF171F3A);
            g.drawCenteredString(Minecraft.getInstance().font, getMessage(), x + getWidth() / 2, y + (getHeight() - 8) / 2,
                    !active ? 0x77809A : hot ? 0xFFE9A8 : 0xEAF0FF);
        }
    }

    static Button button(String label, int x, int y, int w, int h, Button.OnPress press) {
        return new Flat(x, y, w, h, Component.literal(label), press);
    }

    static void background(GuiGraphics g, int w, int h) {
        g.fillGradient(0, 0, w, h, 0xE60B1022, 0xE61A1440);
        g.fill(0, 0, w, 3, 0xFFFFC857);
        g.fill(0, h - 3, w, h, 0xFF6A5ACD);
    }
}
