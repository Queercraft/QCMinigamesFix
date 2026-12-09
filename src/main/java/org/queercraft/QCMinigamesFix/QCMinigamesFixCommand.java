package org.queercraft.QCMinigamesFix;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.ArrayList;
import java.util.List;

public final class QCMinigamesFixCommand implements CommandExecutor {

    private final JavaPlugin plugin;

    public QCMinigamesFixCommand(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (args.length == 0) {
            sender.sendMessage(Component.text("Usage: /" + label + " <reload|enable|disable|status|list|add/remove <world>>", NamedTextColor.RED));
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "reload" -> {
                plugin.reloadConfig();
                sender.sendMessage(Component.text("QCMinigamesFix config reloaded.", NamedTextColor.GREEN));
            }
            case "enable" -> {
                plugin.getConfig().set("enabled", true);
                plugin.saveConfig();
                sender.sendMessage(Component.text("Spectator world restriction enabled.", NamedTextColor.GREEN));
            }
            case "disable" -> {
                plugin.getConfig().set("enabled", false);
                plugin.saveConfig();
                sender.sendMessage(Component.text("Spectator world restriction disabled.", NamedTextColor.YELLOW));
            }
            case "status" -> {
                boolean enabled = plugin.getConfig().getBoolean("enabled", true);
                sender.sendMessage(Component.text("Spectator world restriction is currently "
                        + (enabled ? "enabled" : "disabled") + ".", NamedTextColor.AQUA));
            }
            case "add" -> {

                if (args.length != 2) {
                    sender.sendMessage(Component.text(
                            "Usage: /" + label + " add <world>",
                            NamedTextColor.RED
                    ));
                    break;
                }

                String world = args[1];

                List<String> restrictedWorlds =
                        new ArrayList<>(plugin.getConfig().getStringList("restricted-worlds"));

                if (restrictedWorlds.stream().anyMatch(w -> w.equalsIgnoreCase(world))) {
                    sender.sendMessage(Component.text(
                            world + " is already a restricted world.",
                            NamedTextColor.YELLOW
                    ));
                    break;
                }

                restrictedWorlds.add(world);

                plugin.getConfig().set("restricted-worlds", restrictedWorlds);
                plugin.saveConfig();

                sender.sendMessage(Component.text(
                        "Added " + world + " to restricted worlds.",
                        NamedTextColor.GREEN
                ));
            }

            case "remove" -> {
                if (args.length != 2) {
                    sender.sendMessage(Component.text(
                            "Usage: /" + label + " remove <world>",
                            NamedTextColor.RED
                    ));
                    return true;
                }

                String world = args[1];

                List<String> restrictedWorlds = new ArrayList<>(
                        plugin.getConfig().getStringList("restricted-worlds")
                );

                boolean removed = restrictedWorlds.removeIf(
                        w -> w.equalsIgnoreCase(world)
                );

                if (!removed) {
                    sender.sendMessage(Component.text(
                            world + " is not a restricted world.",
                            NamedTextColor.YELLOW
                    ));
                    return true;
                }

                plugin.getConfig().set("restricted-worlds", restrictedWorlds);
                plugin.saveConfig();

                sender.sendMessage(Component.text(
                        "Removed " + world + " from restricted worlds.",
                        NamedTextColor.GREEN
                ));
            }

            case "list" -> {

                List<String> restrictedWorlds =
                        plugin.getConfig().getStringList("restricted-worlds");

                if (restrictedWorlds.isEmpty()) {
                    sender.sendMessage(Component.text(
                            "There are currently no restricted worlds.",
                            NamedTextColor.YELLOW
                    ));
                    return true;
                }

                sender.sendMessage(Component.text(
                        "Restricted Worlds (" + restrictedWorlds.size() + "):",
                        NamedTextColor.AQUA
                ));

                for (String world : restrictedWorlds) {
                    sender.sendMessage(Component.text(
                            "- " + world,
                            NamedTextColor.GRAY
                    ));
                }
            }
            default -> sender.sendMessage(Component.text("Usage: /" + label + " <reload|enable|disable|status|list|add/remove <world>>", NamedTextColor.RED));
        }

        return true;
    }
}
