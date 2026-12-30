package me.timbas.stacksizetweaks.mixin;
import me.timbas.stacksizetweaks.StackSizeHelper;
import me.timbas.stacksizetweaks.StackSizeTweaks;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;

@Mixin(Item.class)
public abstract class ItemLimitMixin {
    @ModifyReturnValue(method = "getMaxStackSize", at = @At("RETURN"))
    private int stacksizetweaks$limit(int original) {
        if (StackSizeTweaks.CONFIG == null) return original;
        return StackSizeHelper.getMaxStackSize((Item)(Object)this, original);
    }
}
