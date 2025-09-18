package dioshy.freecursor;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class FreeCursorClient implements ClientModInitializer {

    public static FreeCursorClient INSTANCE;

    private boolean freeCursorEnabled = false;

    @Override
    public void onInitializeClient() {
        INSTANCE = this;

        final var toggleFreeCursor = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.freecursor.toggle",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_V,
                        "key.category.freecursor"
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleFreeCursor.wasPressed()) {
                freeCursorEnabled = !freeCursorEnabled;

                if (!freeCursorEnabled) {
                    if (client.getOverlay() == null && client.currentScreen == null && !client.mouse.isCursorLocked()) {
                        client.mouse.lockCursor();
                    }
                } else {
                    client.mouse.unlockCursor();
                }
            }
        });
    }

    public boolean isFreeCursorEnabled() {
        return freeCursorEnabled;
    }
}
