package lowrender.mixin;

import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Options.class)
public class OptionsMixin {
    // Минимум ползунка 0 вместо 2
    @ModifyConstant(method = "<init>", constant = @Constant(intValue = 2, ordinal = 0),
            slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=options.renderDistance")))
    private int lowrender$minZero(int two) {
        return 0;
    }

    // Движку и туману отдаём минимум 2, иначе при 0 всё затянет туманом
    @Inject(method = "getEffectiveRenderDistance", at = @At("RETURN"), cancellable = true)
    private void lowrender$engineMin(CallbackInfoReturnable<Integer> cir) {
        if (cir.getReturnValueI() < 2) cir.setReturnValue(2);
    }
}
