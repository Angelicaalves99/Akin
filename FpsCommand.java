package br.akin.ravenbpp;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

public class FpsCommand extends CommandBase {
    @Override public String getCommandName() { return "akinfps"; }
    @Override public String getCommandUsage(ICommandSender sender) { return "/akinfps on|off"; }
    @Override public int getRequiredPermissionLevel() { return 0; }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length != 1 || !(args[0].equalsIgnoreCase("on") || args[0].equalsIgnoreCase("off"))) {
            sender.addChatMessage(new ChatComponentText("Use: /akinfps on ou /akinfps off"));
            return;
        }
        boolean enabled = args[0].equalsIgnoreCase("on");
        FpsOverlay.setEnabled(enabled);
        sender.addChatMessage(new ChatComponentText("FPS overlay: " + (enabled ? "ON" : "OFF")));
    }
}
