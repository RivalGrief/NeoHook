package com.neohook.neohook;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class HookCommand implements CommandExecutor {

    private final NeoHook plugin;

    public HookCommand(NeoHook plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cЭта команда только для игроков!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("neohook.use")) {
            player.sendMessage("§cУ вас нет прав на использование грапплинг-крюка!");
            return true;
        }

        // Выдаем грапплинг-крюк
        player.getInventory().addItem(plugin.createHookItem());
        player.sendMessage("§aВы получили §6NeoHook§a! Используйте ПКМ для броска.");

        return true;
    }
}