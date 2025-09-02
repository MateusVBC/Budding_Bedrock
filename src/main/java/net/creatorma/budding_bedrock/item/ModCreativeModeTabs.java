package net.creatorma.budding_bedrock.item;

import net.creatorma.budding_bedrock.BuddingBedrock;
import net.creatorma.budding_bedrock.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BuddingBedrock.MOD_ID);

    public static final RegistryObject<CreativeModeTab> BUDDING_BEDROCK_TAB = CREATIVE_MODE_TABS.register("budding_bedrock_tab",
            () -> CreativeModeTab.builder()
                    //icone da aba
                    .icon(() -> new ItemStack(ModItems.BUDDING_BEDROCK.get()))
                    .title(Component.translatable("creativetab.budding_bedrock_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.RAW_SHARD.get());
                        pOutput.accept(ModItems.BUDDING_BEDROCK.get());

                        for(RegistryObject<Block> block : ModBlocks.BLOCKS.getEntries()) {
                            pOutput.accept(block.get());
                        }
                    })
                    .build());

    /*
     .displayItems((pParameters, pOutput) -> {
        for(RegistryObject<Item> item : ModItems.ITEMS.getEntries()) {
            pOutput.accept(item.get());
        }
    })
    */

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
