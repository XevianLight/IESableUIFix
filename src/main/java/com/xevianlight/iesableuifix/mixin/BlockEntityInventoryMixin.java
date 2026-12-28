package com.xevianlight.iesableuifix.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "blusunrize.immersiveengineering.common.gui.BlockEntityInventory", remap = false)
public abstract class BlockEntityInventoryMixin {

    @Redirect(
            method = "isValidForPlayer",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/phys/Vec3;distanceToSqr(Lnet/minecraft/world/phys/Vec3;)D"),
            remap = false
    )
    private static double iesableuifix$useEntityDistance(
            Vec3 blockCenter, Vec3 playerPos,
            BlockEntity be, Player player) {
        return player.distanceToSqr(blockCenter);
    }
}