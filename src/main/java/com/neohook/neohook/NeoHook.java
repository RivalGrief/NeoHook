package com.neohook.neohook;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;

public class NeoHook extends JavaPlugin {

    private NamespacedKey hookKey;

    @Override
    public void onEnable() {
        this.hookKey = new NamespacedKey(this, "neohook");

        // Регистрируем обработчик событий
        getServer().getPluginManager().registerEvents(new HookListener(this), this);

        // Регистрируем команду
        getCommand("hook").setExecutor(new HookCommand(this));

        getLogger().info("NeoHook plugin enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("NeoHook plugin disabled!");
    }

    public ItemStack createHookItem() {
        ItemStack hook = new ItemStack(Material.FISHING_ROD);
        ItemMeta meta = hook.getItemMeta();

        if (meta != null) {
            meta.setDisplayName("§6§lNeoHook");
            meta.setLore(Arrays.asList(
                    "§7ПКМ - кинуть крюк",
                    "§7ЛКМ - отменить бросок",
                    "",
                    "§eТехнологичный грапплинг-крюк"
            ));

            // Добавляем кастомный тег для идентификации
            meta.getPersistentDataContainer().set(hookKey, PersistentDataType.BYTE, (byte) 1);

            hook.setItemMeta(meta);
        }

        return hook;
    }

    public NamespacedKey getHookKey() {
        return hookKey;
    }

    public boolean isHookItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;

        ItemMeta meta = item.getItemMeta();
        return meta != null && meta.getPersistentDataContainer().has(hookKey, PersistentDataType.BYTE);
    }
}