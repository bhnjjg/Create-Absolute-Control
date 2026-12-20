package com.bhnjjg.absolutecontrol.mixin;

import com.bhnjjg.absolutecontrol.TerminalData;
import com.simibubi.create.content.redstone.link.controller.LinkedControllerServerHandler;
import com.simibubi.create.content.redstone.link.RedstoneLinkNetworkHandler.Frequency;
import net.createmod.catnip.data.Couple;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.UUID;

@Mixin(LinkedControllerServerHandler.class)
public class CreateControllerMixin {
    @Inject(method = "receivePressed", at = @At("HEAD"))
    private static void absolute_control$onReceivePressed(LevelAccessor world, BlockPos pos, UUID uniqueID,
                                                           List<Couple<Frequency>> collect,
                                                           boolean pressed, CallbackInfo ci) {
        if (world instanceof ServerLevel level) {
            TerminalData data = TerminalData.get(level);
            TerminalData.isSignalActive = pressed;
            for (BlockPos targetPos : data.boundTerminals.keySet()) {
                level.updateNeighborsAt(targetPos, net.minecraft.world.level.block.Blocks.REDSTONE_BLOCK);
            }
        }
    }
}