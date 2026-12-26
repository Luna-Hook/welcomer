package com.welcomer.listener;

import com.welcomer.WelcomerPlugin;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.util.Map;
import java.util.UUID;

public class ChatListener implements Listener {

    private final WelcomerPlugin plugin;
    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();

    public ChatListener(WelcomerPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onAsyncChat(AsyncChatEvent event) {
        if (event.isCancelled()) return;

        String plainMessage = PLAIN.serialize(event.message());
        Player sender = event.getPlayer();

        if (plainMessage.length() > plugin.getConfigLoader().getMaxMessageLength()) return;

        String lowerMessage = plainMessage.toLowerCase();
        if (!lowerMessage.contains("welcome")) return;

        for (Map.Entry<UUID, Long> entry : plugin.getWelcomeManager().getRecentJoinsSnapshot().entrySet()) {
            Player target = Bukkit.getPlayer(entry.getKey());
            if (target == null) continue;

            String targetName = target.getName();
            if (!lowerMessage.contains(targetName.toLowerCase())) continue;
            if (!plugin.getWelcomeManager().isInWindow(target.getUniqueId())) continue;

            int amount = plugin.getWelcomeManager().getRewardAmount(sender);
            plugin.getWelcomeManager().rewardPlayer(sender, target, amount);
            break;
        }
    }
}
