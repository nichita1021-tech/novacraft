package nova;

import java.nio.file.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class Nova implements ClientModInitializer {
    static final String KEY = "NOVA-7XQ9-KD42-MZ8P-L3VW-R6TH-2026";
    static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("novacraft.unlocked");
    static boolean unlocked = Files.exists(FILE);

    static void unlock() {
        unlocked = true;
        try { Files.writeString(FILE, "ok"); } catch (Exception ignored) {}
    }

    @Override
    public void onInitializeClient() {
        KeyBinding menu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "Nova Craft menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_F, "Nova Craft"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!unlocked) {
                if (client.getOverlay() == null && !(client.currentScreen instanceof LockScreen))
                    client.setScreen(new LockScreen());
                return;
            }
            while (menu.wasPressed()) client.setScreen(new MenuScreen());
        });
    }
}
