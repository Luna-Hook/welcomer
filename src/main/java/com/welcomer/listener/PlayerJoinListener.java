package com.welcomer.listener;

import com.welcomer.WelcomerPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {

    private final WelcomerPlugin plugin;

    public PlayerJoinListener(WelcomerPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        plugin.getWelcomeManager().recordJoin(player);

        if (!player.hasPlayedBefore()) {
            event.joinMessage(null);
            String msg = plugin.getConfigLoader().getFirstJoinMessage()
                .replace("%player%", player.getName());
            Bukkit.broadcast(plugin.getMiniMessage().deserialize(msg));
        }
    }
}
