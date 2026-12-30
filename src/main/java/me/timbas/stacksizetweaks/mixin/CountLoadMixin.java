package me.timbas.stacksizetweaks.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStack.class)
public abstract class CountLoadMixin {
    @Inject(method = "<init>(Lnet/minecraft/nbt/CompoundTag;)V", at = @At("RETURN"))
    private void stacksizetweaks$load(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("Count", 3)) ((ItemStack)(Object)this).setCount(tag.getInt("Count"));
    }
}
