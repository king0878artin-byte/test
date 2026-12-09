package dev.artin.eternalbuddy;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public class EternalBuddyMod implements ModInitializer {
    @Override
    public void onInitialize() {
        BuddyDialogues.load();
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("buddy")
                .then(CommandManager.literal("talk").executes(ctx -> {
                    ServerPlayerEntity player = ctx.getSource().getPlayer();
                    player.sendMessage(Text.literal("§bEternal Buddy: §f" + BuddyDialogues.randomLine()), false);
                    return 1;
                }))
                .then(CommandManager.literal("friendship").executes(ctx -> {
                    ServerPlayerEntity player = ctx.getSource().getPlayer();
                    player.sendMessage(Text.literal("§dدوستی با ربات: §f" + Friendship.get(player) + "/100"), false);
                    return 1;
                }))
                .then(CommandManager.literal("befriend").executes(ctx -> {
                    ServerPlayerEntity player = ctx.getSource().getPlayer();
                    Friendship.add(player, 2);
                    player.sendMessage(Text.literal("§dدوستی افزایش یافت: §f" + Friendship.get(player) + "/100"), false);
                    return 1;
                }))
                .then(CommandManager.literal("help").executes(ctx -> {
                    ctx.getSource().sendFeedback(() -> Text.literal("§b/buddy talk §7گفت‌وگو | §b/buddy friendship §7دوستی | §b/buddy befriend §7افزایش آزمایشی دوستی"), false);
                    return 1;
                }))
            );
        });
    }
}
