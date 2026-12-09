package dev.artin.eternalbuddy;

import net.minecraft.entity.player.PlayerEntity;
import java.util.List;

public final class Friendship {
    private static final String PREFIX = "eternal_buddy_friendship_";
    private Friendship() {}

    public static int get(PlayerEntity player) {
        for (String tag : player.getCommandTags()) {
            if (tag.startsWith(PREFIX)) {
                try {
                    return Math.max(0, Math.min(100,
                            Integer.parseInt(tag.substring(PREFIX.length()))));
                } catch (NumberFormatException ignored) {
                    return 0;
                }
            }
        }
        return 0;
    }

    public static void add(PlayerEntity player, int amount) {
        int next = Math.max(0, Math.min(100, get(player) + amount));
        for (String tag : List.copyOf(player.getCommandTags())) {
            if (tag.startsWith(PREFIX)) {
                player.getCommandTags().remove(tag);
            }
        }
        player.addCommandTag(PREFIX + next);
    }
}
