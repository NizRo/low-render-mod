package lowrender.compat;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import lowrender.LowRender;
import net.caffeinemc.mods.sodium.client.render.chunk.RenderSection;
import net.caffeinemc.mods.sodium.client.render.chunk.occlusion.OcclusionCuller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = OcclusionCuller.class, remap = false)
public class OcclusionCullerMixin {
    @ModifyReturnValue(method = "isWithinRenderDistance", at = @At("RETURN"), require = 0)
    private static boolean lowrender$cut(boolean original, @Local(argsOnly = true) RenderSection section) {
        return original && LowRender.inRange(section.getChunkX(), section.getChunkZ());
    }

    // Sodium отдельно дорисовывает соседей камеры, при 0 это отключаем
    @Inject(method = "addNearbySections", at = @At("HEAD"), cancellable = true, require = 0)
    private void lowrender$noNeighbours(CallbackInfo ci) {
        if (LowRender.radius() == 0) ci.cancel();
    }
}
