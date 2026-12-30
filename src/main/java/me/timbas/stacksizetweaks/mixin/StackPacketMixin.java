package me.timbas.stacksizetweaks.mixin;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FriendlyByteBuf.class)
public abstract class StackPacketMixin {
    // Positive counts through 127 retain their original encoding.
    @ModifyArg(method="writeItem", at=@At(value="INVOKE", target="Lnet/minecraft/network/FriendlyByteBuf;writeByte(I)Lio/netty/buffer/ByteBuf;"), index=0)
    private int stacksizetweaks$marker(int count) {
        return count > 127 ? 0 : count;
    }

    @Inject(method="writeItem", at=@At("RETURN"))
    private void stacksizetweaks$write(ItemStack stack, CallbackInfoReturnable<FriendlyByteBuf> cir) {
        if (!stack.isEmpty() && stack.getCount() > 127)
            ((FriendlyByteBuf)(Object)this).writeVarInt(stack.getCount());
    }

    @Inject(method="readItem", at=@At("RETURN"))
    private void stacksizetweaks$read(CallbackInfoReturnable<ItemStack> cir) {
        ItemStack stack = cir.getReturnValue();
        if (stack != ItemStack.EMPTY && stack.getCount() == 0) {
            int count = ((FriendlyByteBuf)(Object)this).readVarInt();
            if (count <= 127 || count > 1_000_000_000)
                throw new io.netty.handler.codec.DecoderException("Invalid extended stack count");
            stack.setCount(count);
        }
    }
}
