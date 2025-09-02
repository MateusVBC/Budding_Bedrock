package net.creatorma.budding_bedrock.worldgen;

import net.creatorma.budding_bedrock.BuddingBedrock;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.registries.ForgeRegistries;

    public class ModBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_BUDDING_BEDROCK = registerKey("add_budding_bedrock");


    public static void bootstrap(BootstapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        context.register(ADD_BUDDING_BEDROCK, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
//                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
//                biomes.getOrThrow(BiomeTags.IS_BADLANDS),
                HolderSet.direct(biomes.getOrThrow(Biomes.DESERT)),
//                HolderSet.direct(biomes.getOrThrow(ResourceKey.create(
//                        Registries.BIOME,
//                        new ResourceLocation("terralith", "deep_caves_1")
//                ))),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.BUDDING_BEDROCK_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

//        context.register(ADD_BUDDING_BEDROCK, new ForgeBiomeModifiers.AddFeaturesBiomeModifier( //gpt code
//                HolderSet.direct(biomes.getOrThrow(Biomes.DESERT)),
//                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.BUDDING_BEDROCK_PLACED_KEY)),
//                GenerationStep.Decoration.UNDERGROUND_ORES
//        ));

    }



    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS, new ResourceLocation(BuddingBedrock.MOD_ID, name));
    }
}
