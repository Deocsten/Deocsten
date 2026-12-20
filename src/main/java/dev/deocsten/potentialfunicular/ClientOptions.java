package dev.deocsten.potentialfunicular;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public final class ClientOptions {
    public static boolean showFps = true;
    public static boolean showCps = true;
    public static boolean showKeystrokes = true;
    public static boolean showPing = true;
    public static boolean hideBlockDamage;
    public static boolean arrowLook = true;
    public static boolean showHud = true;
    public static int arrowLookSpeed = 2;
    public static int hudX = 8;
    public static int hudY = 8;

    private static Configuration configuration;

    private ClientOptions() {
    }

    public static void load(File file) {
        configuration = new Configuration(file);
        configuration.load();

        showHud = configuration.getBoolean("showHud", "hud", showHud, "Show the client HUD.");
        showFps = configuration.getBoolean("showFps", "hud", showFps, "Show frames per second.");
        showCps = configuration.getBoolean("showCps", "hud", showCps, "Show left and right clicks per second.");
        showKeystrokes = configuration.getBoolean("showKeystrokes", "hud", showKeystrokes, "Show movement keys.");
        showPing = configuration.getBoolean("showPing", "hud", showPing, "Show your server ping.");
        hideBlockDamage = configuration.getBoolean(
            "hideBlockDamage", "visuals", hideBlockDamage,
            "Hide the vanilla block-breaking crack overlay."
        );
        arrowLook = configuration.getBoolean(
            "arrowLook", "controls", arrowLook,
            "Use the arrow keys to rotate the camera while playing."
        );
        arrowLookSpeed = configuration.getInt(
            "arrowLookSpeed", "controls", arrowLookSpeed, 1, 10,
            "Camera degrees per tick while an arrow key is held."
        );
        hudX = configuration.getInt("hudX", "hud", hudX, 0, 10000, "HUD panel X position.");
        hudY = configuration.getInt("hudY", "hud", hudY, 0, 10000, "HUD panel Y position.");

        if (configuration.hasChanged()) {
            configuration.save();
        }
    }

    public static void save() {
        if (configuration == null) {
            return;
        }

        configuration.get("hud", "showHud", showHud).set(showHud);
        configuration.get("hud", "showFps", showFps).set(showFps);
        configuration.get("hud", "showCps", showCps).set(showCps);
        configuration.get("hud", "showKeystrokes", showKeystrokes).set(showKeystrokes);
        configuration.get("hud", "showPing", showPing).set(showPing);
        configuration.get("visuals", "hideBlockDamage", hideBlockDamage).set(hideBlockDamage);
        configuration.get("controls", "arrowLook", arrowLook).set(arrowLook);
        configuration.get("controls", "arrowLookSpeed", arrowLookSpeed).set(arrowLookSpeed);
        configuration.get("hud", "hudX", hudX).set(hudX);
        configuration.get("hud", "hudY", hudY).set(hudY);
        configuration.save();
    }
}
