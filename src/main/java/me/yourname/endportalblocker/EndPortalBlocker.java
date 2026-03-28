package me.yourname.endportalblocker;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;

public class EndPortalBlocker extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onPlayerTeleport(PlayerTeleportEvent event) {
        if (!getConfig().getBoolean("settings.block-end-portal")) return;

        if (event.getCause() == PlayerTeleportEvent.TeleportCause.END_PORTAL) {
            Player player = event.getPlayer();
            event.setCancelled(true);

            double strength = getConfig().getDouble("knockback.strength");
            double y = getConfig().getDouble("knockback.y");

            Vector knockback = player.getLocation().getDirection().multiply(-strength).setY(y);
            player.setVelocity(knockback);

            player.getWorld().spawnParticle(Particle.ELECTRIC_SPARK, player.getLocation(), 40, 0.5,1,0.5,0.2);

            Sound sound = Sound.valueOf(getConfig().getString("sound.type"));
            float volume = (float) getConfig().getDouble("sound.volume");
            float pitch = (float) getConfig().getDouble("sound.pitch");

            player.getWorld().playSound(player.getLocation(), sound, volume, pitch);

            player.sendMessage(color(getConfig().getString("messages.prefix") + getConfig().getString("messages.deny")));
        }
    }

    private String color(String msg){
        return ChatColor.translateAlternateColorCodes('&', msg);
    }
}
