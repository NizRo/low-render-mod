package lowrender.mixin;

import lowrender.LowRender;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.TickingBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Именно этот tick() пишет chest / vault / trial_spawner в Pie Chart
@Mixin(targets = "net.minecraft.world.level.chunk.LevelChunk$BoundTickingBlockEntity")
public class TickerMixin {
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void lowrender$onlyInRange(CallbackInfo ci) {
        if (!Minecraft.getInstance().isSameThread()) return; // сервер одиночной игры не трогаем
        BlockPos pos = ((TickingBlockEntity) (Object) this).getPos();
        if (!LowRender.inRange(pos.getX() >> 4, pos.getZ() >> 4)) ci.cancel();
    }
}
