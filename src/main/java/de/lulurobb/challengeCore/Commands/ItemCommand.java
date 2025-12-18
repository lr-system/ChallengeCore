package de.lulurobb.challengeCore.Commands;

import de.lulurobb.challengeCore.Challenges.AllItems;
import de.lulurobb.challengeCore.ChallengeCore;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ItemCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args) {
        Material searchedItem = ChallengeCore.getInstance().getAllItemsChallenge().getSearchedItem();
        Player p = (Player) sender;

        if (args.length == 0) {
            Inventory inventory = Bukkit.createInventory(null, 27, "§7Aktuell Gesuchtes Item");
            ItemStack placeholderItem = new ItemStack(Material.AIR);
            for (int i = 0; i < inventory.getSize(); i++) {
                inventory.setItem(i, placeholderItem);
            }

            inventory.setItem(13, new ItemStack(searchedItem));

            p.openInventory(inventory);
            return true;
        } else if (args.length == 1) {
            if(args[0].equalsIgnoreCase("skip")) {
                ChallengeCore.getInstance().getAllItemsChallenge().addCollected(searchedItem);
                Bukkit.broadcast(Component.text("New Item: " + AllItems.TranslateMaterial(ChallengeCore.getInstance().getAllItemsChallenge().roll())));
                ChallengeCore.getInstance().getBossBarManager().updateBossBar();
            }
        }


        return false;
    }
}
