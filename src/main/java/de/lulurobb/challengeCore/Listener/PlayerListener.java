package de.lulurobb.challengeCore.Listener;

import de.lulurobb.challengeCore.Challenges.AllItems;
import de.lulurobb.challengeCore.ChallengeCore;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        ChallengeCore.getInstance().getBossBarManager().addPlayer(event.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        ChallengeCore.getInstance().getBossBarManager().removePlayer(event.getPlayer());
    }

    @EventHandler
    public void onItemPickup(PlayerPickupItemEvent e) {
        var item = e.getItem().getItemStack().getType();
        if(ChallengeCore.getInstance().getAllItemsChallenge().isSearched(item)) {
            ChallengeCore.getInstance().getAllItemsChallenge().addCollected(item);
            Material newItem = ChallengeCore.getInstance().getAllItemsChallenge().roll();
            ChallengeCore.getInstance().getBossBarManager().updateBossBar();

            String message = "<gray><light_purple>" + e.getPlayer().getName() + "</light_purple> hat gerade das gesuchte Item <light_purple>" + AllItems.TranslateMaterial(item) + "</light_purple> eingesammelt!\n" +
                    "Neues Item: " + AllItems.TranslateMaterial(newItem) + "</gray>";
            MiniMessage mm = MiniMessage.miniMessage();

            for (Player player : Bukkit.getOnlinePlayers()) {
                player.sendMessage(mm.deserialize(message));
            }
        }
    }
}
