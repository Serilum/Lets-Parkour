package com.serilum.letsparkour.block.specific;

import com.serilum.letsparkour.block.base.ParkourSlab;
import com.serilum.letsparkour.config.ConfigHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class JumpParkourSlab extends ParkourSlab {
	public JumpParkourSlab(Properties properties) {
		super(properties);
	}

	public float getJumpFactor() {
		return this.jumpFactor;
	}

	@Override
	public void fallOn(@NotNull Level level, @NotNull BlockState state, @NotNull BlockPos pos, @NotNull Entity entity, double fallDistance) {
		if (!ConfigHandler.enableJumpParkourBlock) {
			super.fallOn(level, state, pos, entity, fallDistance);
			return;
		}

		entity.causeFallDamage(fallDistance, 0.0F, level.damageSources().fall());
	}
}
