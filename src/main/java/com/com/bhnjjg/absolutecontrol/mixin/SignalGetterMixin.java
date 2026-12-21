package 
package com.bhnjjg.absolutecontrol.mixin;

import com.bhnjjg.absolutecontrol.TerminalData;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.world.level.SignalGetter")
public interface SignalGetterMixin {

    @Inject(
        method = "getBestNeighborSignal(Lnet/minecraft/core/BlockPos;)I",
        at = @At("HEAD"),
        cancellable = true,
        remap = false
    )
    default void absolute_control$getBestNeighborSignal(BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        if ((Object) this instanceof ServerLevel level) {
            TerminalData data = TerminalData.get(level);
            if (TerminalData.isSignalActive && data.boundTerminals.containsKey(pos)) {
                cir.setReturnValue(15);
            }
        }
    }
}