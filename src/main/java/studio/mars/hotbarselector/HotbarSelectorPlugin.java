package studio.mars.hotbarselector;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class HotbarSelectorPlugin extends JavaPlugin implements Listener {
    private static final int MIDDLE_HOTBAR_SLOT = 4;

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        event.getPlayer().getInventory().setHeldItemSlot(MIDDLE_HOTBAR_SLOT);
    }
}
