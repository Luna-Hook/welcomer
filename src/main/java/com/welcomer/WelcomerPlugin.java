package com.welcomer;

import com.welcomer.config.ConfigLoader;
import com.welcomer.listener.ChatListener;
import com.welcomer.listener.PlayerJoinListener;
import com.welcomer.manager.WelcomeManager;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.plugin.java.JavaPlugin;

public final class WelcomerPlugin extends JavaPlugin {

    private ConfigLoader configLoader;
    private WelcomeManager welcomeManager;
    private MiniMessage miniMessage;

    @Override
    public void onEnable() {
        this.miniMessage = MiniMessage.miniMessage();
        this.configLoader = new ConfigLoader(this);
        this.welcomeManager = new WelcomeManager(this);

        getServer().getPluginManager().registerEvents(new PlayerJoinListener(this), this);
        getServer().getPluginManager().registerEvents(new ChatListener(this), this);

        getLogger().info("Welcomer enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Welcomer disabled!");
    }

    public ConfigLoader getConfigLoader() {
        return configLoader;
    }

    public WelcomeManager getWelcomeManager() {
        return welcomeManager;
    }

    public MiniMessage getMiniMessage() {
        return miniMessage;
    }
}
