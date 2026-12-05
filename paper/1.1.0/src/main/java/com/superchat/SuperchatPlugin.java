package com.superchat;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;

public class SuperchatPlugin extends JavaPlugin implements CommandExecutor {

    @Override
    public void onEnable() {
        getCommand("superchat").setExecutor(this);
        getCommand("superwhisper").setExecutor(this);
        getLogger().info("Superchat enabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String name = command.getName();

        if (name.equalsIgnoreCase("superchat")) {
            return handleSuperchat(sender, args);
        } else if (name.equalsIgnoreCase("superwhisper")) {
            return handleSuperwhisper(sender, args);
        }
        return false;
    }

    private boolean handleSuperchat(CommandSender sender, String[] args) {
        if (args.length < 1) {
            sender.sendMessage(Component.text("Usage: /superchat <message>", NamedTextColor.RED));
            return true;
        }

        String message = String.join(" ", args);
        String senderName = (sender instanceof Player) ? sender.getName() : "Console";

        // <Steve [SC]> Message   (only [SC] is colored)
        Component formatted = Component.text("<")
                .append(Component.text(senderName))
                .append(Component.text(" "))
                .append(Component.text("[SC]", NamedTextColor.GOLD))
                .append(Component.text("> "))
                .append(Component.text(message));

        // Broadcast to everyone on the server
        Bukkit.getServer().sendMessage(formatted);
        return true;
    }

    private boolean handleSuperwhisper(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(Component.text("Usage: /superwhisper <player> <message>", NamedTextColor.RED));
            return true;
        }

        String targetArg = args[0];
        String message = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
        String senderName = (sender instanceof Player) ? sender.getName() : "Console";

        Player target = Bukkit.getPlayerExact(targetArg);
        if (target == null) {
            sender.sendMessage(Component.text("Player not found: " + targetArg, NamedTextColor.RED));
            return true;
        }

        // Steve whispers [SW] to you: Message   (only [SW] is colored)
        Component toTarget = Component.text(senderName)
                .append(Component.text(" whispers "))
                .append(Component.text("[SW]", NamedTextColor.LIGHT_PURPLE))
                .append(Component.text(" to you: "))
                .append(Component.text(message));

        // You whisper [SW] to Steve: Message
        Component toSender = Component.text("You whisper ")
                .append(Component.text("[SW]", NamedTextColor.LIGHT_PURPLE))
                .append(Component.text(" to " + target.getName() + ": "))
                .append(Component.text(message));

        target.sendMessage(toTarget);
        if (!(sender instanceof Player p) || !p.equals(target)) {
            sender.sendMessage(toSender);
        }
        return true;
    }
}
