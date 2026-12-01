
package com.example.myplugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class MyPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("MyPlugin aktif!");
    }

    @Override
    public void onDisable() {
        getLogger().info("MyPlugin kapandı.");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        player.sendMessage(
            Component.text("Sunucuya hoş geldin, " + player.getName() + "!", NamedTextColor.GREEN)
        );
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("merhaba")) {
            if (sender instanceof Player player) {
                player.sendMessage(Component.text("Merhaba " + player.getName() + "!", NamedTextColor.AQUA));
            } else {
                sender.sendMessage("Merhaba konsol!");
            }
            return true;
        }
        return false;
    }
}
