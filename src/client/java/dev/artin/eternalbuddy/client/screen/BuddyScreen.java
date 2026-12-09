package dev.artin.eternalbuddy.client.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BuddyScreen extends Screen {
    public BuddyScreen() { super(Text.literal("Eternal Buddy")); }
    @Override
    protected void init() {
        int cx = width / 2;
        int y = height / 2 - 40;
        addDrawableChild(ButtonWidget.builder(Text.literal("گفت‌وگو"), b -> send("buddy talk"))
            .dimensions(cx-100, y, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("میزان دوستی"), b -> send("buddy friendship"))
            .dimensions(cx-100, y+25, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("افزایش آزمایشی دوستی"), b -> send("buddy befriend"))
            .dimensions(cx-100, y+50, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("بستن"), b -> close())
            .dimensions(cx-100, y+75, 200, 20).build());
    }
    private void send(String command) {
        if (client != null && client.player != null) {
            client.player.networkHandler.sendChatCommand(command);
            close();
        }
    }
    @Override public boolean shouldPause() { return false; }
}
