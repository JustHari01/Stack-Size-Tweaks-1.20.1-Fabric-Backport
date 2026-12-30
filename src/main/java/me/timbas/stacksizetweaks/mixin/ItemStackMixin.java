package me.timbas.stacksizetweaks.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Redirect(method = "save", at = @At(value = "INVOKE", target = "Lnet/minecraft/nbt/CompoundTag;putByte(Ljava/lang/String;B)V"))
    private void stacksizetweaks$save(CompoundTag tag, String key, byte value) {
        int count = ((ItemStack)(Object)this).getCount();
        if ("Count".equals(key) && count > 127) tag.putInt(key, count);
        else tag.putByte(key, value);
    }
}
