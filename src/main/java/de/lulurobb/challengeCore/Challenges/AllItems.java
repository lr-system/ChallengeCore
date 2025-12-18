package de.lulurobb.challengeCore.Challenges;

import de.lulurobb.challengeCore.ChallengeCore;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.kyori.adventure.translation.GlobalTranslator;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class AllItems {
    private final ChallengeCore plugin;
    private File file;
    private FileConfiguration config;

    public AllItems(ChallengeCore plugin) {
        this.plugin = plugin;
        load();
    }

    public void load() {
        file = new File(plugin.getDataFolder(), "save.yml");

        if (!file.exists()) {
            plugin.getDataFolder().mkdirs();
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }

            config = YamlConfiguration.loadConfiguration(file);

            // Liste aller Materialien speichern
            List<String> allItems = new ArrayList<>();
            for (Material mat : Material.values()) {
                allItems.add(mat.name());
            }
            config.set("ChallengeCore.AllItems", allItems);
            config.set("ChallengeCore.Collection", new ArrayList<>());
            config.set("ChallengeCore.SearchedItem", "NONE");

            save();
        } else {
            config = YamlConfiguration.loadConfiguration(file);
        }
    }

    public void save() {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addCollected(Material material) {
        List<String> collected = getCollectedItems();

        if (!collected.contains(material.name())) {
            collected.add(material.name());
            config.set("ChallengeCore.Collection", collected);
            save();
        }
    }

    public boolean isCollected(Material material) {
        return getCollectedItems().contains(material.name());
    }
    public boolean isSearched(Material material) {
        return getSearchedItem() == material;
    }

    public List<String> getAllItems() {
        return config.getStringList("ChallengeCore.AllItems");
    }

    public List<String> getCollectedItems() {
        return config.getStringList("ChallengeCore.Collection");
    }

    public int getTotalAll() {
        return getAllItems().size();
    }

    public int getTotalCollected() {
        return getCollectedItems().size();
    }

    public Material getSearchedItem() {
        String name = config.getString("ChallengeCore.SearchedItem", "NONE");
        try {
            return Material.valueOf(name);
        } catch (Exception e) {
            return Material.AIR;
        }
    }

    public void setSearchedItem(Material material) {
        config.set("ChallengeCore.SearchedItem", material.name());
        save();
    }

    public Material roll() {
        List<String> all = getAllItems();
        List<String> collected = getCollectedItems();

        // Liste der "nicht gesammelten" Items erstellen
        List<String> remaining = new ArrayList<>();
        for (String itm : all) {
            if (!collected.contains(itm)) {
                remaining.add(itm);
            }
        }

        if (remaining.isEmpty()) {
            // Falls alles collected ist → NONE setzen
            setSearchedItem(Material.AIR);
            return Material.AIR;
        }

        // Zufälliges auswählen
        Random rnd = new Random();
        String chosen = remaining.get(rnd.nextInt(remaining.size()));

        Material mat = Material.valueOf(chosen);

        // In save.yml speichern
        setSearchedItem(mat);

        return mat;
    }

    public static String TranslateMaterial(Material mat) {
        Component translated = GlobalTranslator.render(
                Component.translatable(mat.translationKey()),
                Locale.GERMANY
        );

        return PlainTextComponentSerializer.plainText().serialize(translated);
    }
}
