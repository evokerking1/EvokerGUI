package dev.evokerking.evokerGUI.menu;

import com.cryptomorin.xseries.XItemStack;
import dev.evokerking.evokerGUI.menu.components.FooterProvider;
import dev.evokerking.evokerGUI.menu.components.HeaderProvider;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class SimpleMenu implements Menu {
    private final Map<Integer, Consumer<Player>> actions = new HashMap<>();
    private final Inventory inventory;
    /**
     * Creates a new SimpleMenu with the specified title and rows, and .
     * @param title The title of the menu**/

    public SimpleMenu(String title, Rows rows, FooterProvider footerProvider, HeaderProvider headerProvider) {
        this.inventory = Bukkit.createInventory(this, rows.getSize(), title);
    }
    @Override
    public void click(Player player, int slot) {
        final Consumer<Player> action = this.actions.get(slot);

        if(action != null) {
            action.accept(player);
        }
    }

    @Override
    public void setItem(int slot, ItemStack item) {
        setItem(slot, item, player -> {});
    }

    @Override
    public void setItem(int slot, ItemStack item, Consumer<Player> action) {
        this.actions.put(slot, action);
        getInventory().setItem(slot, item);
    }

    @Override
    public void setItem(int slotX, int slotY, ItemStack item, Consumer<Player> action) {
        int i = ((slotY - 1) * 9) + slotX;
        this.actions.put(i, action);

        getInventory().setItem(i, item);
    }

    @Override
    public void setItem(int slotX, int slotY, ItemStack item) {
        int i = ((slotY - 1) * 9) + slotX;

        setItem(i , item, player -> {});
    }

    @Override
    public void onSetItems() {

    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }

    public enum Rows {
        ONE(1),
        TWO(2),
        THREE(3),
        FOUR(4),
        FIVE(5),
        SIX(6);
        private final int size;
        Rows(int rows) {
            this.size = rows * 9;
        }

        public int getSize() {
            return size;
        }
    }
}
