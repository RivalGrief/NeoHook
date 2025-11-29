package com.neohook.neohook;

import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class HookListener implements Listener {

    private final NeoHook plugin;

    public HookListener(NeoHook plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        // Проверяем, что это наш крюк
        if (item != null && plugin.isHookItem(item)) {
            if (event.getAction().toString().contains("LEFT")) {
                // ЛКМ - отмена броска
                player.sendMessage("§eБросок крюка отменен");
            }
        }
    }

    @EventHandler
    public void onPlayerFish(PlayerFishEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();

        // Проверяем, что ловим нашим крюком
        if (!plugin.isHookItem(item)) return;

        FishHook hook = event.getHook();

        switch (event.getState()) {
            case IN_GROUND:
            case CAUGHT_ENTITY:
                // Крюк зацепился - телепортируем игрока
                Location hookLocation = hook.getLocation();
                Location playerLocation = player.getLocation();

                // Вычисляем вектор движения
                Vector vector = hookLocation.toVector().subtract(playerLocation.toVector());

                // Умножаем для скорости (но не слишком сильно)
                vector.multiply(0.3);

                // Устанавливаем вертикальную составляющую
                vector.setY(vector.getY() * 0.5 + 0.35);

                // Применяем импульс
                player.setVelocity(vector);

                // Эффекты
                player.playSound(playerLocation, Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.5f);
                player.sendMessage("§b>>> Телепортация! <<<");

                // Убираем крюк
                hook.remove();
                break;

            case FAILED_ATTEMPT:
                player.sendMessage("§cКрюк не зацепился!");
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0f, 0.5f);
                break;
        }
    }
}