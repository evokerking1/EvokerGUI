package dev.evokerking.evokerGUI.menu;

import com.cryptomorin.xseries.XItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

import java.util.function.Consumer;

public interface Menu extends InventoryHolder {
    void click(Player player, int slot);

    void setItem(int slot, ItemStack item);

    void setItem(int slot, ItemStack item, Consumer<Player> action);

    void setItem(int slotX, int slotY, ItemStack item, Consumer<Player> action);

    void setItem(int slotX, int slotY, ItemStack item);


    void onSetItems();

    default void open(Player player) {
        onSetItems();
        player.openInventory(getInventory());
    }
}
