package screenshare;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Screenshare implements CommandExecutor {

    private Main plugin;

    public Screenshare(Main plugin) {
        this.plugin = plugin;
    }

    String prefix = "§bAdvancedScreenshare §7» §f";
    

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player)) {
            return true;
        }

        Player p = (Player) sender;

        if (p.hasPermission("screenshare.use")) {

            if (cmd.getName().equalsIgnoreCase("screenshare")) {

                if (args.length == 0) {
                	p.sendMessage("§bAdvancedScreenshare by Skuno");
                    p.sendMessage("§cUsage: /ss <player|setspawn>");
                    return true;
                }

                if (args[0].equalsIgnoreCase("setspawn")) {

                    if (!p.hasPermission("screenshare.setspawn")) {
                        p.sendMessage(prefix + "§cYou do not have permission.");
                        return true;
                    }

                    Location loc = p.getLocation();
                    plugin.getConfig().set("screenshare.location", loc);
                    plugin.saveConfig();

                    p.sendMessage(prefix + "Location set!");
                    return true;
                }
                
                Player target = Bukkit.getPlayer(args[0]);

                if (target == null) {
                    p.sendMessage(prefix + "§cPlayer not found.");
                    return true;
                }
                
                
                if(args[0].equalsIgnoreCase(target.getName())) {
                	Location loc = (Location) plugin.getConfig().get("screenshare.location");
                	p.teleport(loc);
                	target.teleport(loc);
                	target.sendMessage("§cYou are under control. Please do not log out.");
                	p.sendMessage(prefix + target.getName() + " was moved to screenshare.");
                }
            }
        }
        return true;
    }
}