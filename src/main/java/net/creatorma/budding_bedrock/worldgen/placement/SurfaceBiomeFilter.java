package net.creatorma.budding_bedrock.worldgen.placement;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.core.BlockPos;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class SurfaceBiomeFilter extends PlacementFilter {

    // Permite passar uma LISTA de biomas ou uma TAG no JSON
    public static final Codec<SurfaceBiomeFilter> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Biome.LIST_CODEC.fieldOf("biomes").forGetter(f -> f.allowedBiomes)
            ).apply(instance, SurfaceBiomeFilter::new)
    );

    private final HolderSet<Biome> allowedBiomes;

    public SurfaceBiomeFilter(HolderSet<Biome> allowedBiomes) {
        this.allowedBiomes = allowedBiomes;
    }

    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        WorldGenLevel level = context.getLevel();
        int x = pos.getX();
        int z = pos.getZ();

        // Y do topo sólido (sem folhas)
        int ySurface = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z) - 1;
        if (ySurface < level.getMinBuildHeight()) return false;

        Holder<Biome> surfaceBiome = level.getBiome(new BlockPos(x, ySurface, z));
        return allowedBiomes.contains(surfaceBiome);
    }

    @Override
    public PlacementModifierType<?> type() {
        return ModPlacementModifiers.SURFACE_BIOME_FILTER.get();
    }
}