package net.creatorma.budding_bedrock.worldgen.placement;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public class ModPlacementModifiers {
    public static final String MODID = "budding_bedrock";

    public static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIER_TYPES =
            DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, MODID);

    public static final RegistryObject<PlacementModifierType<SurfaceBiomeFilter>> SURFACE_BIOME_FILTER =
            PLACEMENT_MODIFIER_TYPES.register("surface_biome_filter",
                    () -> () -> SurfaceBiomeFilter.CODEC
            );

    // chame isto no construtor do seu mod principal:
    public static void register(IEventBus eventBus) {
        PLACEMENT_MODIFIER_TYPES.register(eventBus);
    }
}