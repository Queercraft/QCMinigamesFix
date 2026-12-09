package org.queercraft.QCMinigamesFix;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class tpBlockListener implements Listener {

    private final JavaPlugin plugin;

    public tpBlockListener(JavaPlugin plugin) { this.plugin = plugin; }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {

        String message = event.getMessage();

        String[] args = message.split(" ");

        if (!args[0].equalsIgnoreCase("/tphere")
                && !args[0].equalsIgnoreCase("/essentials:tphere") && !args[0].equalsIgnoreCase("/tp") && !args[0].equalsIgnoreCase("/essentials:tp")) {
            return;
        }

        if (args.length < 2) {
            return;
        }

        Player target = Bukkit.getPlayerExact(args[1]);
        Player sender = event.getPlayer();

        if (target == null) {
            return;
        }

        World targetWorld = target.getWorld();
        World senderWorld = sender.getWorld();

        if (plugin.getConfig().getStringList("restricted-worlds").contains(targetWorld.getName()) && !senderWorld.getName().equals(targetWorld.getName())) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(
                    ChatColor.translateAlternateColorCodes('&', "&cError: Player &e" + target.getName() + "&r&c is in a restricted world! You cannot issue teleport commands to them while they are in &e" + targetWorld.getName() + "&r&c!")
            );
        }
    }
}
