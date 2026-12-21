package nova;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class LockScreen extends Screen {
    private TextFieldWidget field;
    private String status = "Введите ключ доступа";

    public LockScreen() { super(Text.literal("Nova Craft")); }

    @Override
    protected void init() {
        field = new TextFieldWidget(textRenderer, width / 2 - 120, height / 2 - 10, 240, 20, Text.literal("key"));
        field.setMaxLength(64);
        addDrawableChild(field);
        setInitialFocus(field);
        addDrawableChild(ButtonWidget.builder(Text.literal("Подтвердить"), b -> {
            if (field.getText().trim().equals(Nova.KEY)) { Nova.unlock(); close(); }
            else status = "Неверный ключ";
        }).dimensions(width / 2 - 60, height / 2 + 20, 120, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Выйти из игры"), b -> client.scheduleStop())
            .dimensions(width / 2 - 60, height / 2 + 45, 120, 20).build());
    }

    @Override
    public void render(DrawContext c, int x, int y, float d) {
        super.render(c, x, y, d);
        c.drawCenteredTextWithShadow(textRenderer, status, width / 2, height / 2 - 30, 0xFF5555);
    }

    @Override
    public boolean shouldCloseOnEsc() { return false; }
}
