package nova;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import java.util.function.Consumer;

public class MenuScreen extends Screen {
    private static boolean fly;

    public MenuScreen() { super(Text.literal("Nova Craft")); }

    @Override
    protected void init() {
        add(0, "Полёт", () -> server(p -> {
            fly = !p.getAbilities().allowFlying;
            if (fly) p.getAbilities().allowFlying = true;
            else p.interactionManager.getGameMode().setAbilities(p.getAbilities());
            p.sendAbilitiesUpdate();
        }));
        add(1, "Ночное зрение", () -> server(p -> {
            if (!p.removeStatusEffect(StatusEffects.NIGHT_VISION))
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, -1));
        }));
        add(2, "Камера сзади", () -> client.options.setPerspective(Perspective.THIRD_PERSON_BACK));
        add(3, "Камера спереди", () -> client.options.setPerspective(Perspective.THIRD_PERSON_FRONT));
        add(4, "Обычная камера", () -> client.options.setPerspective(Perspective.FIRST_PERSON));
        add(5, "Взмах рукой", () -> client.player.swingHand(Hand.MAIN_HAND));
    }

    private void add(int i, String name, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(name), b -> { action.run(); close(); })
            .dimensions(width / 2 - 75, 30 + i * 24, 150, 20).build());
    }

    // Только одиночный мир: на чужих серверах эти функции не действуют
    private void server(Consumer<ServerPlayerEntity> action) {
        var s = client.getServer();
        if (s == null) return;
        var id = client.player.getUuid();
        s.execute(() -> {
            var p = s.getPlayerManager().getPlayer(id);
            if (p != null) action.accept(p);
        });
    }
}
