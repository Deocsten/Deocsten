package dev.deocsten.potentialfunicular.client;

import dev.deocsten.potentialfunicular.ClientOptions;
import dev.deocsten.potentialfunicular.PotentialFunicular;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

import java.util.ArrayDeque;
import java.util.Deque;

public class ClientFeatures {
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static final Deque<Long> LEFT_CLICKS = new ArrayDeque<Long>();
    private static final Deque<Long> RIGHT_CLICKS = new ArrayDeque<Long>();

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        while (PotentialFunicular.openMenu.isPressed()) {
            if (MC.currentScreen == null) {
                MC.displayGuiScreen(ClientMenu.create());
            }
        }
        if (!ClientOptions.arrowLook || MC.currentScreen != null || MC.thePlayer == null
            || !MC.inGameHasFocus) {
            return;
        }

        float speed = ClientOptions.arrowLookSpeed;
        if (Keyboard.isKeyDown(Keyboard.KEY_LEFT)) {
            MC.thePlayer.rotationYaw -= speed;
        }
        if (Keyboard.isKeyDown(Keyboard.KEY_RIGHT)) {
            MC.thePlayer.rotationYaw += speed;
        }
        if (Keyboard.isKeyDown(Keyboard.KEY_UP)) {
            MC.thePlayer.rotationPitch -= speed;
        }
        if (Keyboard.isKeyDown(Keyboard.KEY_DOWN)) {
            MC.thePlayer.rotationPitch += speed;
        }
        MC.thePlayer.rotationPitch = Math.max(-90.0F, Math.min(90.0F, MC.thePlayer.rotationPitch));
    }

    @SubscribeEvent
    public void onMouseInput(InputEvent.MouseInputEvent event) {
        if (!Mouse.getEventButtonState()) {
            return;
        }
        long now = System.currentTimeMillis();
        if (Mouse.getEventButton() == 0) {
            LEFT_CLICKS.addLast(now);
        } else if (Mouse.getEventButton() == 1) {
            RIGHT_CLICKS.addLast(now);
        }
        trimClicks(now);
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.TEXT || !ClientOptions.showHud
            || MC.thePlayer == null || MC.gameSettings.hideGUI) {
            return;
        }

        trimClicks(System.currentTimeMillis());
        ScaledResolution resolution = event.resolution;
        int x = Math.min(ClientOptions.hudX, Math.max(0, resolution.getScaledWidth() - 112));
        int y = Math.min(ClientOptions.hudY, Math.max(0, resolution.getScaledHeight() - 62));
        int lineCount = 1;
        if (ClientOptions.showFps) lineCount++;
        if (ClientOptions.showCps) lineCount++;
        if (ClientOptions.showPing) lineCount++;
        int height = 6 + lineCount * 11 + (ClientOptions.showKeystrokes ? 26 : 0);

        GlStateManager.disableDepth();
        net.minecraft.client.gui.Gui.drawRect(x, y, x + 112, y + height, 0x90000000);
        int textY = y + 4;
        MC.fontRendererObj.drawStringWithShadow("Potential Funicular", x + 5, textY, 0xFFFFFF);
        textY += 11;
        if (ClientOptions.showFps) {
            MC.fontRendererObj.drawStringWithShadow("FPS: " + Minecraft.getDebugFPS(), x + 5, textY, 0x55FF55);
            textY += 11;
        }
        if (ClientOptions.showCps) {
            MC.fontRendererObj.drawStringWithShadow(
                "CPS: " + LEFT_CLICKS.size() + " | " + RIGHT_CLICKS.size(), x + 5, textY, 0xFFFFFF
            );
            textY += 11;
        }
        if (ClientOptions.showPing) {
            NetworkPlayerInfo info = MC.getNetHandler() == null ? null
                : MC.getNetHandler().getPlayerInfo(MC.thePlayer.getUniqueID());
            String ping = info == null ? "--" : Integer.toString(info.getResponseTime());
            MC.fontRendererObj.drawStringWithShadow("Ping: " + ping + " ms", x + 5, textY, 0x55AAFF);
            textY += 11;
        }
        if (ClientOptions.showKeystrokes) {
            String keys = key(Keyboard.KEY_W, "W") + " " + key(Keyboard.KEY_A, "A") + " "
                + key(Keyboard.KEY_S, "S") + " " + key(Keyboard.KEY_D, "D");
            MC.fontRendererObj.drawStringWithShadow(keys, x + 5, textY, 0xFFFFFF);
            textY += 11;
            MC.fontRendererObj.drawStringWithShadow(
                key(Keyboard.KEY_LSHIFT, "SHIFT") + "  " + key(Keyboard.KEY_SPACE, "SPACE"),
                x + 5, textY, 0xFFFFFF
            );
        }
        GlStateManager.enableDepth();
    }

    private static String key(int keyCode, String label) {
        return (Keyboard.isKeyDown(keyCode) ? "\u00a7a" : "\u00a77") + "[" + label + "]";
    }

    private static void trimClicks(long now) {
        while (!LEFT_CLICKS.isEmpty() && now - LEFT_CLICKS.peekFirst() >= 1000L) {
            LEFT_CLICKS.removeFirst();
        }
        while (!RIGHT_CLICKS.isEmpty() && now - RIGHT_CLICKS.peekFirst() >= 1000L) {
            RIGHT_CLICKS.removeFirst();
        }
    }
}
