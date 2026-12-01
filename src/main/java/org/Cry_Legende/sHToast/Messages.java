package org.Cry_Legende.sHToast;

import org.bukkit.ChatColor;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;

/** Textes de messages.yml, codes couleur en &. Une clé absente du fichier retombe sur celui du jar. */
final class Messages {

    private volatile FileConfiguration file;

    Messages(JavaPlugin plugin) {
        try {
            file = SHToast.read(plugin, "messages.yml");
        } catch (IOException | InvalidConfigurationException e) {
            plugin.getLogger().severe("messages.yml illisible, textes du jar utilisés : " + e.getMessage());
            file = SHToast.jarOnly(plugin, "messages.yml");
        }
    }

    /** Remplace les textes par ceux d'un messages.yml déjà lu sans erreur. */
    void use(FileConfiguration loaded) {
        file = loaded;
    }

    /** Message de la clé ; chaque paire de {@code values} est un {nom} à remplacer par sa valeur. */
    String get(String key, String... values) {
        String text = file.getString(key);
        if (text == null) {
            text = key;
        }
        for (int i = 0; i + 1 < values.length; i += 2) {
            text = text.replace("{" + values[i] + "}", values[i + 1]);
        }
        return ChatColor.translateAlternateColorCodes('&', text);
    }
}
