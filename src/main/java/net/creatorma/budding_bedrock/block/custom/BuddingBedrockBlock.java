package net.creatorma.budding_bedrock.block.custom;

import net.creatorma.budding_bedrock.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;

public class BuddingBedrockBlock extends Block {

    public BuddingBedrockBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void randomTick(@NotNull BlockState state, @NotNull ServerLevel level, @NotNull BlockPos pos, RandomSource random) {
        // chance de gerar — menor número = mais rápido
        if (random.nextInt(5) == 0) {
            Direction direction = Direction.values()[random.nextInt(6)];
            BlockPos targetPos = pos.relative(direction);
            BlockState targetState = level.getBlockState(targetPos);

            // Só gera se for ar ou água
            if (targetState.isAir() || targetState.getFluidState().getType() == Fluids.WATER) {
                level.setBlock(targetPos,
                        ModBlocks.RAW_SHARD_BLOCK.get().defaultBlockState(),
                        3
                );
            }
        }
    }
}
