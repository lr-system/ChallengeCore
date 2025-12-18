package de.lulurobb.challengeCore;

import de.lulurobb.challengeCore.Challenges.AllItems;
import de.lulurobb.challengeCore.Commands.ItemCommand;
import de.lulurobb.challengeCore.Listener.PlayerListener;
import de.lulurobb.challengeCore.managers.BossBarManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class ChallengeCore extends JavaPlugin {

    private static ChallengeCore instance;
    private AllItems allItemsManager;
    private BossBarManager bossBarManager;


    @Override
    public void onEnable() {
        instance = this;

        allItemsManager = new AllItems(this);
        bossBarManager = new BossBarManager(this);
        bossBarManager.createBossBar();
        bossBarManager.startAutoUpdate(20*60);

        Bukkit.getPluginManager().registerEvents(new PlayerListener(), this);
        Objects.requireNonNull(getCommand("item")).setExecutor(new ItemCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static ChallengeCore getInstance() {
        return instance;
    }

    public AllItems getAllItemsChallenge() {
        return allItemsManager;
    }

    public BossBarManager getBossBarManager() {
        return bossBarManager;
    }
}
