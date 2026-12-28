package fog;

import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.network.chat.Component;

public class FogMod implements ClientModInitializer {
    public static boolean enabled = true;
    public static int distance = 96, density = 60;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("customfog.txt");

    @Override
    public void onInitializeClient() {
        try {
            String[] s = Files.readString(FILE).trim().split(" ");
            enabled = Boolean.parseBoolean(s[0]);
            distance = Integer.parseInt(s[1]);
            density = Integer.parseInt(s[2]);
        } catch (Exception ignored) {}
        ScreenEvents.AFTER_INIT.register((mc, screen, w, h) -> {
            if (screen instanceof PauseScreen)
                Screens.getButtons(screen).add(Button.builder(Component.literal("Настройка тумана"),
                    b -> mc.setScreen(new FogScreen(screen))).bounds(8, 8, 120, 20).build());
        });
    }

    public static void save() {
        try { Files.writeString(FILE, enabled + " " + distance + " " + density); } catch (Exception ignored) {}
    }
}
