
package pl.kunciak.eclipse.registry;


import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import pl.kunciak.eclipse.Eclipse;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Eclipse.MODID);
    public static final DeferredItem<net.minecraft.world.item.Item> RESONANT_SHARD =
            ITEMS.registerSimpleItem("resonant_shard");
    public static final DeferredItem<net.minecraft.world.item.BlockItem> RESONANT_ORE =
            ITEMS.registerSimpleBlockItem("resonant_ore",ModBlocks.RESONANT_ORE);
    public static final DeferredItem<net.minecraft.world.item.Item> RESONANT_INGOT =
            ITEMS.registerSimpleItem("resonant_ingot");
    public static final DeferredItem<net.minecraft.world.item.BlockItem> RESONANT_SMELTER =
            ITEMS.registerSimpleBlockItem("resonant_smelter", ModBlocks.RESONANT_SMELTER);
}