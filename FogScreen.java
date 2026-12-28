package fog;

import java.util.function.IntConsumer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class FogScreen extends Screen {
    private final Screen parent;

    public FogScreen(Screen parent) {
        super(Component.literal("Настройка тумана"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        addRenderableWidget(Button.builder(state(), b -> {
            FogMod.enabled = !FogMod.enabled;
            b.setMessage(state());
        }).bounds(x, 50, 200, 20).build());
        slider(x, 76, "Дальность", 16, 512, FogMod.distance, v -> FogMod.distance = v);
        slider(x, 102, "Плотность", 0, 100, FogMod.density, v -> FogMod.density = v);
        addRenderableWidget(Button.builder(Component.literal("Готово"), b -> onClose()).bounds(x, 140, 200, 20).build());
    }

    private Component state() {
        return Component.literal("Туман: " + (FogMod.enabled ? "ВКЛ" : "ВЫКЛ"));
    }

    private void slider(int x, int y, String name, int min, int max, int now, IntConsumer set) {
        addRenderableWidget(new AbstractSliderButton(x, y, 200, 20, Component.literal(name + ": " + now),
                (now - min) / (double) (max - min)) {
            private int current() { return min + (int) Math.round(value * (max - min)); }
            @Override protected void updateMessage() { setMessage(Component.literal(name + ": " + current())); }
            @Override protected void applyValue() { set.accept(current()); }
        });
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float d) {
        super.render(g, mx, my, d);
        g.drawCenteredString(font, title, width / 2, 28, 0xFFFFFFFF);
    }

    @Override
    public void onClose() {
        FogMod.save();
        minecraft.setScreen(parent);
    }
}
