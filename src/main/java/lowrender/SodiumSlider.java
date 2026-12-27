package lowrender;

import net.caffeinemc.mods.sodium.api.config.ConfigEntryPoint;
import net.caffeinemc.mods.sodium.api.config.structure.ConfigBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class SodiumSlider implements ConfigEntryPoint {
    // ID тот же, что у Sodium: другой ID переименует ползунок, и Sodium Extra его не найдёт
    private static final Identifier SLIDER = Identifier.parse("sodium:general.render_distance");

    @Override
    public void registerConfigLate(ConfigBuilder builder) {
        builder.registerOwnModOptions().registerOptionOverlay(SLIDER,
                builder.createIntegerOption(SLIDER)
                        .setRange(0, 32, 1)
                        .setValueFormatter(v -> v == 0
                                ? Component.literal("0 (под собой)")
                                : Component.translatable("options.chunks", v)));
    }
}
