package dev.evokerking.evokerGUI.menu;

import com.cryptomorin.xseries.XItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;

import java.util.function.Consumer;

public interface Menu extends InventoryHolder {
    void click(Player player, int slot);

    void setItem(int slot, XItemStack item);

    void setItem(int slot, XItemStack item, Consumer<Player> action);

    void onSetItems();

    default void open(Player player) {
        onSetItems();
        player.openInventory(getInventory());
    }
}
