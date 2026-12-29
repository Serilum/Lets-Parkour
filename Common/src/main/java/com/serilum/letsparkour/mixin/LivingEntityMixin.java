package com.serilum.letsparkour.mixin;

import com.serilum.letsparkour.block.base.ParkourSlab;
import com.serilum.letsparkour.block.specific.SlipperyParkourSlab;
import com.serilum.letsparkour.config.ConfigHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = LivingEntity.class, priority = 1001)
public abstract class LivingEntityMixin {
	@ModifyVariable(method = "travelInAir(Lnet/minecraft/world/phys/Vec3;)V", at = @At(value = "STORE"), ordinal = 0)
	public float travelInAir_blockFriction(float blockFriction) {
		if (!ConfigHandler.enableSlipperyParkourBlock) {
			return blockFriction;
		}

		LivingEntity livingEntity = (LivingEntity)(Object)this;
		if (!livingEntity.onGround()) {
			return blockFriction;
		}

		BlockState blockState = livingEntity.level().getBlockState(livingEntity.blockPosition());
		if (!(blockState.getBlock() instanceof SlipperyParkourSlab)) {
			blockState = livingEntity.level().getBlockState(livingEntity.blockPosition().below());
			if (!(blockState.getBlock() instanceof SlipperyParkourSlab)) {
				return blockFriction;
			}
		}

		return Math.min(0.9999F, (float)ConfigHandler.slipperyBlockBaseFrictionFactor + ((blockState.getValue(ParkourSlab.BLOCK_HEIGHT) - 1) * 0.025F));
	}
}
