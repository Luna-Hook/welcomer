package com.welcomer.manager;

import com.welcomer.WelcomerPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class WelcomeManager {

    private final WelcomerPlugin plugin;
    private final ConcurrentHashMap<UUID, Long> recentJoins;

    public WelcomeManager(WelcomerPlugin plugin) {
        this.plugin = plugin;
        this.recentJoins = new ConcurrentHashMap<>();
    }

    public void recordJoin(Player player) {
        recentJoins.put(player.getUniqueId(), System.currentTimeMillis());
    }

    public Map<UUID, Long> getRecentJoinsSnapshot() {
        return new ConcurrentHashMap<>(recentJoins);
    }

    public boolean isInWindow(UUID targetUUID) {
        Long joinTime = recentJoins.get(targetUUID);
        if (joinTime == null) return false;

        long elapsed = System.currentTimeMillis() - joinTime;
        if (elapsed > plugin.getConfigLoader().getWindowSeconds() * 1000L) {
            recentJoins.remove(targetUUID, joinTime);
            return false;
        }
        return true;
    }

    public int getRewardAmount(Player sender) {
        List<Integer> tiers = new ArrayList<>(plugin.getConfigLoader().getRewardTiers());
        tiers.sort(Comparator.reverseOrder());

        for (int tier : tiers) {
            if (sender.hasPermission("welcomer.rewardamt." + tier)) {
                return tier;
            }
        }
        return plugin.getConfigLoader().getDefaultRewardAmount();
    }

    public void rewardPlayer(Player sender, Player target, int amount) {
        String command = plugin.getConfigLoader().getRewardCommand()
            .replace("%player%", sender.getName())
            .replace("%target%", target.getName())
            .replace("%amount%", String.valueOf(amount));

        Bukkit.getScheduler().runTask(plugin, () ->
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command));

        String msg = plugin.getConfigLoader().getRewardMessage()
            .replace("%player%", sender.getName())
            .replace("%target%", target.getName())
            .replace("%amount%", String.valueOf(amount));

        sender.sendMessage(plugin.getMiniMessage().deserialize(msg));
    }
}
