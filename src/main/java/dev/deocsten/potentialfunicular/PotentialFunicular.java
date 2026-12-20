package dev.deocsten.potentialfunicular;

import dev.deocsten.potentialfunicular.client.ClientFeatures;
import dev.deocsten.potentialfunicular.client.ClientMenu;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.ClientRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.lwjgl.input.Keyboard;

@Mod(
    modid = PotentialFunicular.MOD_ID,
    name = "Potential Funicular Client",
    version = "1.0.0",
    acceptedMinecraftVersions = "[1.8.9]",
    clientSideOnly = true
)
public class PotentialFunicular {
    public static final String MOD_ID = "potentialfunicular";
    public static KeyBinding openMenu;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ClientOptions.load(event.getSuggestedConfigurationFile());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        openMenu = new KeyBinding("Open client menu", Keyboard.KEY_RSHIFT, "Potential Funicular");
        ClientRegistry.registerKeyBinding(openMenu);
        ClientFeatures features = new ClientFeatures();
        MinecraftForge.EVENT_BUS.register(features);
        FMLCommonHandler.instance().bus().register(features);
    }
}
