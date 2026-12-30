package me.timbas.fabric.stacksizetweaks;

import net.fabricmc.api.ModInitializer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import io.netty.buffer.Unpooled;

public final class StackSizeTweaks implements ModInitializer {
    @Override
    public void onInitialize() {
        me.timbas.stacksizetweaks.StackSizeTweaks.init();
        if (Boolean.getBoolean("stacksizetweaks.testPackets")) {
            FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
            try {
                int[] counts = {1, 9, 127, 128, 384, 65536, 1000000000};
                for (int n : counts) {
                    ItemStack stack = new ItemStack(Items.STONE, n);
                    stack.getOrCreateTag().putInt("probe", n);
                    buf.writeItem(stack);
                    buf.writeItem(ItemStack.EMPTY);
                }
                for (int n : counts) {
                    ItemStack stack = buf.readItem();
                    if (!stack.is(Items.STONE) || stack.getCount() != n || stack.getTag().getInt("probe") != n || !buf.readItem().isEmpty())
                        throw new IllegalStateException("Packet failure at " + n);
                }
                if (buf.isReadable()) throw new IllegalStateException("Unread packet bytes");
                System.out.println("STACK_PACKET_PASS 7 counts + NBT + empty stacks");
            } finally { buf.release(); }
        }
    }
}
