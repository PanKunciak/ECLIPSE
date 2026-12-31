
package pl.kunciak.eclipse;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import pl.kunciak.eclipse.registry.ModBlocks;
import pl.kunciak.eclipse.registry.ModCreativeTabs;
import pl.kunciak.eclipse.registry.ModItems;

@Mod(Eclipse.MODID)
public class Eclipse {

    public static final String MODID = "eclipse";

    public Eclipse(IEventBus modEventBus) {

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);

    }
}
