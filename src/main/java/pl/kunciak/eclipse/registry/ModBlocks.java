
package pl.kunciak.eclipse.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import pl.kunciak.eclipse.Eclipse;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Eclipse.MODID);

    public static final DeferredBlock<Block> RESONANT_ORE =
            BLOCKS.registerSimpleBlock(
                    "resonant_ore",()-> BlockBehaviour.Properties.of()
                            .strength(3.0F, 3.0F)
                            .requiresCorrectToolForDrops()
            );
    public static final DeferredBlock<Block> RESONANT_SMELTER =
            BLOCKS.registerSimpleBlock(
                    "resonant_smelter",
                    () -> BlockBehaviour.Properties.of()
                            .strength(3.0F, 3.0F)
                            .requiresCorrectToolForDrops()
            );
}
