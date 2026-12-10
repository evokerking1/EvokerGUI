package dev.evokerking.evokerGUI;

import dev.evokerking.evokerGUI.listeners.InventoryListener;
import org.bukkit.plugin.Plugin;

import java.util.logging.Level;

@SuppressWarnings("unused")
public final class EvokerGUI {
    private static boolean initialized = false;
    public static boolean bedrockSupport = false;

    private EvokerGUI() {
        throw new UnsupportedOperationException("EvokerGUI is a utility class and should not be instantiated.");
    }


    /**
     * Initializes EvokerGUI and registers its listeners with bedrock support disabled.
     * <p>
     * Bedrock support can be enabled by passing true to the overloaded init method.
     * <p>
     * Call this once from your plugin's onEnable method:
     * <p>
     * EvokerGUI.init(this);
     *
     * @param plugin the plugin using EvokerGUI
     */
    @SuppressWarnings("unused")
    public static void init(Plugin plugin) {
        init(plugin, false);
    }

    /**
     * Initializes EvokerGUI and optionally attempts to enable bedrock support.
     *
     * @param plugin the plugin using EvokerGUI
     * @param tryBedrockSupport whether to try to enable bedrock support
     */
    public static void init(Plugin plugin, Boolean tryBedrockSupport) {
        plugin.getLogger().log(Level.INFO, "[EvokerGUI] Initializing EvokerGUI");
        if (initialized) {
            plugin.getLogger().log(Level.WARNING, "[EvokerGUI] Detected a double init for EvokerGUI");
            return;
        }

        plugin.getServer().getPluginManager().registerEvents(new InventoryListener(), plugin);
        initialized = true;

        if (tryBedrockSupport == true) {
            plugin.getLogger().log(Level.INFO, "[EvokerGUI] EvokerGUI Initialized, now trying to enable bedrock support");

            if (plugin.getServer().getPluginManager().isPluginEnabled("Geyser-Spigot")) {
                bedrockSupport = true;
                plugin.getLogger().log(Level.INFO, "[EvokerGUI] Bedrock support initialized successfully");
            } else  {
                bedrockSupport = false;
                plugin.getLogger().log(Level.WARNING, "[EvokerGUI] Bedrock support failed to initialize, this is not crucial UNLESS you want to add bedrock support, then please check that Geyser is installed");
            }
        } else {
            plugin.getLogger().log(Level.INFO, "[EvokerGUI] EvokerGUI Initialized, bedrock support is disabled");
        }
    }

    /**
     * Returns whether EvokerGUI has already been initialized.
     *
     * @return true if initialized, otherwise false
     */
    public static boolean isInitialized() {
        return initialized;
    }
}
