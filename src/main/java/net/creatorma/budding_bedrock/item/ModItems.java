package net.creatorma.budding_bedrock.item;

import net.creatorma.budding_bedrock.BuddingBedrock;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, BuddingBedrock.MOD_ID);

    public static final RegistryObject<Item> BUDDING_BEDROCK = ITEMS.register("budding_bedrock",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_SHARD = ITEMS.register("raw_shard",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
