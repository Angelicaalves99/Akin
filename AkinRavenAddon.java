package br.akin.ravenbpp;

import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = "akinravenbppaddon", name = "Akin Raven B++ Addon", version = "0.1.0", clientSideOnly = true)
public class AkinRavenAddon {
    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new FpsOverlay());
        ClientCommandHandler.instance.registerCommand(new FpsCommand());
    }
}
