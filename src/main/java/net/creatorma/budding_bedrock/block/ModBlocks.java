package net.creatorma.budding_bedrock.block;

import net.creatorma.budding_bedrock.BuddingBedrock;
import net.creatorma.budding_bedrock.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.creatorma.budding_bedrock.block.custom.BuddingBedrockBlock;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, BuddingBedrock.MOD_ID);


    public static final RegistryObject<Block> BUDDING_BEDROCK_BLOCK = registerBlock("budding_bedrock_block",
            () -> new BuddingBedrockBlock(
                    BlockBehaviour.Properties
                            .copy(Blocks.BEDROCK)
                            .sound(SoundType.AMETHYST_CLUSTER)
                            .randomTicks()
            )
    );

    public static final RegistryObject<Block> RAW_SHARD_BLOCK = registerBlock("raw_shard_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BEDROCK).sound(SoundType.AMETHYST_CLUSTER)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> supplier) {
        RegistryObject<T> toReturn = BLOCKS.register(name, supplier);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name,
                () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
