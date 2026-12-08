package com.darkvodou.mobsnogrief.mixin;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.ServerExplosion;
import net.minecraft.world.phys.Vec3;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerExplosion.class)
public abstract class ServerExplosionMixin {
	@Mutable @Shadow @Final private boolean fire;
	@Mutable @Shadow @Final private Explosion.BlockInteraction blockInteraction;

	@Inject(
			method =
					"<init>(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;Lnet/minecraft/world/level/ExplosionDamageCalculator;Lnet/minecraft/world/phys/Vec3;FZLnet/minecraft/world/level/Explosion$BlockInteraction;)V",
			at = @At("RETURN"))
	private void mobsNoGrief$keepBlocks(
			ServerLevel level,
			Entity source,
			DamageSource damageSource,
			ExplosionDamageCalculator damageCalculator,
			Vec3 center,
			float radius,
			boolean fire,
			Explosion.BlockInteraction blockInteraction,
			CallbackInfo callbackInfo) {
		// LargeFireball: ghast fireballs, including ones a player has deflected.
		if (source instanceof Creeper || source instanceof LargeFireball || isHydrogenJellyfish(source)) {
			this.fire = false;
			this.blockInteraction = Explosion.BlockInteraction.KEEP;
		}
	}

	// BetterNether's hydrogen jellyfish explodes on death. Matched by id so BetterNether is not a compile dependency.
	private static boolean isHydrogenJellyfish(Entity source) {
		return source != null
				&& "betternether:hydrogen_jellyfish".equals(BuiltInRegistries.ENTITY_TYPE.getKey(source.getType()).toString());
	}
}
