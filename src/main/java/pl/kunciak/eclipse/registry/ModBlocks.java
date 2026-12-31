
package pl.kunciak.eclipse.registry;

import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import pl.kunciak.eclipse.Eclipse;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Eclipse.MODID);
    public static final DeferredBlock<net.minecraft.world.level.block.Block> RESONANT_ORE=
            BLOCKS.registerSimpleBlock("resonant_ore");
}