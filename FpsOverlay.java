package br.akin.ravenbpp;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class FpsOverlay {
    private static boolean enabled = true;

    public static void setEnabled(boolean value) { enabled = value; }
    public static boolean isEnabled() { return enabled; }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Post event) {
        if (!enabled || event.type != RenderGameOverlayEvent.ElementType.ALL) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.fontRendererObj == null) return;

        String text = "FPS: " + Minecraft.getDebugFPS();
        int x = 5;
        int y = 5;
        GL11.glPushMatrix();
        mc.fontRendererObj.drawStringWithShadow(text, x, y, 0xFFFFFF);
        GL11.glPopMatrix();
    }
}
