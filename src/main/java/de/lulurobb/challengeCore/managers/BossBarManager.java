package de.lulurobb.challengeCore.managers;

import de.lulurobb.challengeCore.ChallengeCore;
import de.lulurobb.challengeCore.Challenges.AllItems;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.joml.Math;

public class BossBarManager {
    private final ChallengeCore plugin;
    private BossBar bossBar;

    public BossBarManager(ChallengeCore plugin) {
        this.plugin = plugin;
    }

    public void createBossBar() {
        if (bossBar == null) {
            bossBar = Bukkit.createBossBar(
                    "0/0",
                    BarColor.PINK,
                    BarStyle.SOLID
            );
        }
        updateBossBar();
    }

    public void addPlayer(Player player) {
        if (bossBar != null) {
            bossBar.addPlayer(player);
        }
    }

    public void removePlayer(Player player) {
        if (bossBar != null) {
            bossBar.removePlayer(player);
        }
    }

    public void removeAll() {
        if (bossBar != null) {
            bossBar.removeAll();
        }
    }

    public void updateBossBar() {
        int collected = plugin.getAllItemsChallenge().getTotalCollected();
        int total = plugin.getAllItemsChallenge().getTotalAll();

        bossBar.setTitle("§d§l" + collected + "§8/§7" + total + "   §7Aktuelles Item: §d§l" + AllItems.TranslateMaterial(plugin.getAllItemsChallenge().getSearchedItem()));

        double progress = total == 0 ? 0 : (double) collected / total;
        bossBar.setProgress(Math.max(0, Math.min(progress, 1.0)));
    }

    public void startAutoUpdate(long period) {
        new BukkitRunnable() {
            @Override
            public void run() {
                updateBossBar();
            }
        }.runTaskTimer(plugin, 0L, period);
    }
}
