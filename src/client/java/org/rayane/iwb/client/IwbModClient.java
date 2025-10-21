package org.rayane.iwb.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.rayane.iwb.blockentity.ModBlockEntities;

public class IwbModClient implements ClientModInitializer {
    private static boolean placingMode = true;
    public static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.iwb.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_R, "category.iwb"));
        BlockEntityRendererRegistry.register(ModBlockEntities.INTERACTIVE_WORKBENCH_ENTITY,
                ctx -> new InteractiveWorkbenchRenderer());

        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                placingMode = !placingMode;
                if (client.player != null)
                    client.player.sendMessage(Text.literal("Placing Mode: " + (placingMode ? "ON" : "OFF")), true);
            }
        });
    }

    public static boolean isPlacingMode() { return placingMode; }
}
