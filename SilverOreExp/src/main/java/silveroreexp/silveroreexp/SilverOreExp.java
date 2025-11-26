package silveroreexp.silveroreexp;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.EnumSet;
import java.util.Set;

public final class SilverOreExp extends JavaPlugin implements Listener {

    // Set of all ores we want to give XP for
    private static final Set<Material> ORES = EnumSet.of(
            Material.COAL_ORE,
            Material.IRON_ORE,
            Material.GOLD_ORE,
            Material.REDSTONE_ORE,
            Material.LAPIS_ORE,
            Material.DIAMOND_ORE,
            Material.EMERALD_ORE,
            Material.NETHER_QUARTZ_ORE,
            Material.NETHER_GOLD_ORE,
            Material.ANCIENT_DEBRIS
    );

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("SilverOreExp enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("SilverOreExp disabled");
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        Material type = block.getType();

        if (!event.isCancelled() && ORES.contains(type)) {
            int baseExp = 1; // minimal XP for ores without native exp

            switch (type) {
                case COAL_ORE:
                    baseExp = 3;
                    break;
                case IRON_ORE:
                case GOLD_ORE:
                    baseExp = 2;
                    break;
                case REDSTONE_ORE:
                    baseExp = 5;
                    break;
                case LAPIS_ORE:
                case DIAMOND_ORE:
                    baseExp = 7;
                    break;
                case EMERALD_ORE:
                    baseExp = 10;
                    break;
                case NETHER_QUARTZ_ORE:
                    baseExp = 4;
                    break;
                case NETHER_GOLD_ORE:
                    baseExp = 2;
                    break;
                case ANCIENT_DEBRIS:
                    baseExp = 8;
                    break;
            }

            int multiplier = getConfig().getInt("exp-multiplier", 1);

            int finalExp = baseExp * multiplier;

            event.setExpToDrop(finalExp);
        }
    }
}
