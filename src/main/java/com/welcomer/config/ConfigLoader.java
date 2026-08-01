package com.welcomer.config;

import com.welcomer.WelcomerPlugin;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.List;

public class ConfigLoader {

    private final WelcomerPlugin plugin;
    private FileConfiguration config;

    public ConfigLoader(WelcomerPlugin plugin) {
        this.plugin = plugin;
        plugin.saveDefaultConfig();
        this.config = plugin.getConfig();
    }

    public void reload() {
        plugin.reloadConfig();
        this.config = plugin.getConfig();
    }

    public int getMaxMessageLength() {
        return config.getInt("max-message-length", 100);
    }

    public String getRewardCommand() {
        return config.getString("reward-command", "eco give %player% %amount%");
    }

    public int getDefaultRewardAmount() {
        return config.getInt("default-reward-amount", 10);
    }

    public List<Integer> getRewardTiers() {
        return config.getIntegerList("reward-tiers");
    }

    public int getWindowSeconds() {
        return config.getInt("welcome-window-seconds", 10);
    }

    public String getFirstJoinMessage() {
        return config.getString("first-join-message",
            "<#55FF55>✔</#55FF55> <gray>%player%</gray> <#55FF55>joined for the first time!</#55FF55>");
    }

    public String getRewardMessage() {
        return config.getString("reward-message",
            "<#55FF55>✔</#55FF55> <gray>You welcomed</gray> <#55FF55>%target%</#55FF55> <gray>and earned</gray> <gold>%amount%</gold> <gray>coins!</gray>");
    }
}
