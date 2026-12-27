package lowrender.mixin;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(KeyboardHandler.class)
public class KeyboardMixin {
    // Вызывается только пока зажат F3. F3+F: +1 чанк, F3+Shift+F: -1 чанк (0..32)
    @Inject(method = "handleDebugKeys", at = @At("HEAD"), cancellable = true)
    private void lowrender$changeDistance(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        Minecraft mc = Minecraft.getInstance();
        if (event.key() != GLFW.GLFW_KEY_F || mc.level == null) return;

        int step = (event.modifiers() & GLFW.GLFW_MOD_SHIFT) != 0 ? -1 : 1;
        var option = mc.options.renderDistance();
        int next = Math.max(0, Math.min(32, option.get() + step));
        option.set(next);
        mc.options.save(); // сохраняет и сообщает серверу новую дальность
        mc.gui.setOverlayMessage(Component.literal(
                next == 0 ? "Прогрузка: 0 (под собой)" : "Прогрузка: " + next), false);

        cir.setReturnValue(true); // чтобы отпускание F3 не открыло отладку, а F не поменял руки
    }
}
