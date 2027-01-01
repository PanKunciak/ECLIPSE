package pl.kunciak.eclipse.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import pl.kunciak.eclipse.Eclipse;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Eclipse.MODID);

   //public static final DeferredRegister<CreativeModeTab> TABS= CREATIVE_MODE_TABS;
   public static final net.neoforged.neoforge.registries.DeferredHolder<CreativeModeTab, CreativeModeTab> ECLIPSE_TAB=
           CREATIVE_MODE_TABS.register("eclipse",()->CreativeModeTab.builder()
                   .title(Component.translatable("itemGroup.eclipse"))
                   .icon(()-> new ItemStack((ModItems.RESONANT_SHARD.get())))
                   .displayItems((paramaters,output)->{
                       output.accept(ModItems.RESONANT_SHARD.get());
                       output.accept(ModItems.RESONANT_INGOT.get());
                       output.accept(ModItems.RESONANT_ORE.get());
                       output.accept(ModItems.RESONANT_SMELTER.get());
                   })
                   .build()
           );

}