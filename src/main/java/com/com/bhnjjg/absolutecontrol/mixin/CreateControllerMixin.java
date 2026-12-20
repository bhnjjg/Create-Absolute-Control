package com.bhnjjg.absolutecontrol.mixin;

import com.bhnjjg.absolutecontrol.TerminalData;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.simibubi.create.content.redstone.link.controller.LinkedControllerServerHandler")
public class CreateControllerMixin {

    @Inject(
        method = "receivePressed(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/util/UUID;Ljava/util/List;Z)V",
        at = @At("HEAD"),
        remap = false
    )
    private static void absolute_control$onReceivePressed(
            LevelAccessor world, BlockPos pos, java.util.UUID uniqueID,
            java.util.List<?> collect, boolean pressed, CallbackInfo ci) {

        if (world instanceof ServerLevel level) {
            TerminalData data = TerminalData.get(level);
            TerminalData.isSignalActive = pressed;

            if (pressed) {
                for (ServerPlayer player : level.players()) {
                    player.sendSystemMessage(Component.literal("§e[AC-DEBUG] 收到遥控器按键包！"));
                }
            }

            for (BlockPos targetPos : data.boundTerminals.keySet()) {
                level.updateNeighborsAt(targetPos, net.minecraft.world.level.block.Blocks.REDSTONE_BLOCK);
            }
        }
    }
}