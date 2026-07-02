package screenshare;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    public static Main instance;

    @Override
    public void onEnable() {
    	instance = this;
        System.out.println("Screenshare enabled.");
        getCommand("screenshare").setExecutor(new Screenshare(this));
        saveDefaultConfig();
    }

    @Override
    public void onDisable() {
    	System.out.println("Screenshare disabled.");
    }

    public static Main getInstance() {
        return instance;
    }
}