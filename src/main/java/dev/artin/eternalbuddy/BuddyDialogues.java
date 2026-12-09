package dev.artin.eternalbuddy;

import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;
import java.util.*;
import java.io.IOException;

public final class BuddyDialogues {
    private static final List<String> LINES = new ArrayList<>();
    private static final Random RANDOM = new Random();
    private BuddyDialogues() {}
    public static void load() {
        try {
            Path path = FabricLoader.getInstance().getConfigDir().resolve("eternal_buddy/dialogues_fa.txt");
            if (!Files.exists(path)) {
                Files.createDirectories(path.getParent());
                try (var in = BuddyDialogues.class.getResourceAsStream("/data/eternal_buddy/dialogues_fa.txt")) {
                    if (in != null) Files.copy(in, path);
                }
            }
            if (Files.exists(path)) {
                LINES.clear();
                for (String line : Files.readAllLines(path)) if (!line.isBlank()) LINES.add(line.trim());
            }
        } catch (IOException ignored) {}
        if (LINES.isEmpty()) LINES.addAll(List.of("من آماده‌ام کمکت کنم!", "امروز چه ماجرایی در پیش داریم؟", "اگر چیزی لازم داری، بهم بگو."));
    }
    public static String randomLine() {
        if (LINES.isEmpty()) load();
        return LINES.get(RANDOM.nextInt(LINES.size()));
    }
}
