@SubscribeEvent
public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
    var player = event.getEntity();
    var level = event.getLevel();
    var pos = event.getPos();
    ItemStack heldItem = event.getItemStack();

    // 👇 用聊天框输出，保证能看到 👇
    if (!level.isClientSide) {
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(heldItem.getItem());
        player.sendSystemMessage(Component.literal("§e[AC-DEBUG] 左键触发! shift=" + player.isShiftKeyDown() + " item=" + itemId + " pos=" + pos));
    }

    if (player.isShiftKeyDown() && !level.isClientSide && level instanceof ServerLevel serverLevel) {
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(heldItem.getItem());
        if (itemId.toString().equals("create:wrench")) {
            TerminalData data = TerminalData.get(serverLevel);
            if (data.boundTerminals.containsKey(pos)) {
                CompoundTag config = data.boundTerminals.remove(pos);
                data.setDirty();
                ItemStack returnedTerminal = new ItemStack(AbsoluteControl.WIRELESS_TERMINAL.get());
                returnedTerminal.set(DataComponents.CUSTOM_DATA, CustomData.of(config));
                if (!player.getInventory().add(returnedTerminal)) player.drop(returnedTerminal, false);
                player.sendSystemMessage(Component.literal("§a[绝对控制] 已拆除终端，并返还！"));
                event.setCanceled(true);
            }
        }
    }
}