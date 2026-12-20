package dev.deocsten.potentialfunicular.client;

import dev.deocsten.potentialfunicular.ClientOptions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

public class ClientMenu extends GuiScreen {
    private static boolean editingHud;
    private boolean draggingHud;
    private int dragOffsetX;
    private int dragOffsetY;

    public static ClientMenu create() {
        return new ClientMenu();
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int left = width / 2 - 150;
        int top = 52;
        addToggle(0, left, top, "HUD", ClientOptions.showHud);
        addToggle(1, left + 152, top, "FPS", ClientOptions.showFps);
        addToggle(2, left, top + 25, "CPS", ClientOptions.showCps);
        addToggle(3, left + 152, top + 25, "Keystrokes", ClientOptions.showKeystrokes);
        addToggle(4, left, top + 50, "Ping", ClientOptions.showPing);
        addToggle(5, left + 152, top + 50, "Block damage", ClientOptions.hideBlockDamage);
        addToggle(6, left, top + 75, "Arrow camera", ClientOptions.arrowLook);
        buttonList.add(new GuiButton(7, left + 152, top + 75, 145, 20, "Look speed: " + ClientOptions.arrowLookSpeed));
        buttonList.add(new GuiButton(8, left, top + 100, 145, 20, editingHud ? "Finish HUD layout" : "Move HUD"));
        buttonList.add(new GuiButton(9, left + 152, top + 100, 145, 20, "FPS boost"));
        buttonList.add(new GuiButton(10, left, top + 125, 297, 20, "Done"));
    }
    private void addToggle(int id, int x, int y, String name, boolean enabled) {
        buttonList.add(new GuiButton(id, x, y, 145, 20, name + ": " + (enabled ? "ON" : "OFF")));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0: ClientOptions.showHud = !ClientOptions.showHud; break;
            case 1: ClientOptions.showFps = !ClientOptions.showFps; break;
            case 2: ClientOptions.showCps = !ClientOptions.showCps; break;
            case 3: ClientOptions.showKeystrokes = !ClientOptions.showKeystrokes; break;
            case 4: ClientOptions.showPing = !ClientOptions.showPing; break;
            case 5: ClientOptions.hideBlockDamage = !ClientOptions.hideBlockDamage; break;
            case 6: ClientOptions.arrowLook = !ClientOptions.arrowLook; break;
            case 7: ClientOptions.arrowLookSpeed = ClientOptions.arrowLookSpeed % 10 + 1; break;
            case 8: editingHud = !editingHud; break;
            case 9:
                Minecraft mc = Minecraft.getMinecraft();
                mc.gameSettings.particleSetting = 2;
                mc.gameSettings.fancyGraphics = false;
                mc.gameSettings.ambientOcclusion = 0;
                mc.gameSettings.entityShadows = false;
                mc.gameSettings.renderDistanceChunks = Math.min(mc.gameSettings.renderDistanceChunks, 8);
                mc.gameSettings.saveOptions();
                break;
            case 10:
                ClientOptions.save();
                Minecraft.getMinecraft().displayGuiScreen(null);
                break;
            default: return;
        }
        if (button.id != 10) {
            ClientOptions.save();
            initGui();
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "POTENTIAL FUNICULAR", width / 2, 24, 0xFFFFFF);
        drawCenteredString(fontRendererObj, "Minecraft 1.8.9  |  Client-side settings", width / 2, 38, 0xAAAAAA);
        super.drawScreen(mouseX, mouseY, partialTicks);
        if (editingHud) {
            drawCenteredString(fontRendererObj, "Drag the HUD panel to reposition it", width / 2, height - 24, 0x55FF55);
            int x = ClientOptions.hudX;
            int y = ClientOptions.hudY;
            drawRect(x, y, x + 112, y + 45, 0x90000000);
            drawString(fontRendererObj, "Potential Funicular", x + 5, y + 5, 0xFFFFFF);
            drawString(fontRendererObj, "FPS / CPS / Ping / Keys", x + 5, y + 18, 0xAAAAAA);
            drawString(fontRendererObj, "Drag to move", x + 5, y + 31, 0x55FF55);
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (editingHud && mouseButton == 0 && isOverHud(mouseX, mouseY)) {
            draggingHud = true;
            dragOffsetX = mouseX - ClientOptions.hudX;
            dragOffsetY = mouseY - ClientOptions.hudY;
            return;
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
        if (draggingHud) {
            ClientOptions.hudX = Math.max(0, Math.min(width - 112, mouseX - dragOffsetX));
            ClientOptions.hudY = Math.max(0, Math.min(height - 62, mouseY - dragOffsetY));
        }
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        if (draggingHud) {
            draggingHud = false;
            ClientOptions.save();
        }
        super.mouseReleased(mouseX, mouseY, state);
    }

    private boolean isOverHud(int mouseX, int mouseY) {
        return mouseX >= ClientOptions.hudX && mouseX <= ClientOptions.hudX + 112
            && mouseY >= ClientOptions.hudY && mouseY <= ClientOptions.hudY + 60;
    }

}
