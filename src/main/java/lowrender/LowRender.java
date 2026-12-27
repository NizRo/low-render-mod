package lowrender;

import net.minecraft.client.Minecraft;

public final class LowRender {
    // Значение ползунка: 0 = только свой чанк, 1 = 3x3, 2 = 5x5 и т.д.
    public static int radius() {
        return Minecraft.getInstance().options.renderDistance().get();
    }

    public static boolean inRange(int chunkX, int chunkZ) {
        var player = Minecraft.getInstance().player;
        if (player == null) return true;
        int r = radius();
        return Math.abs(chunkX - (player.getBlockX() >> 4)) <= r
                && Math.abs(chunkZ - (player.getBlockZ() >> 4)) <= r;
    }
}
