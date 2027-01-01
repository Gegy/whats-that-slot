package dev.gegy.whats_that_slot.ui;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import dev.gegy.whats_that_slot.mixin.KeyMappingAccess;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class SlotQueryInput {
    public static final int REQUEST_TICKS = 20;
    public static final KeyMapping QUERY_KEY = new KeyMapping(
            "key.whats_that_slot.query",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_LEFT_ALT,
            KeyMapping.CATEGORY_INVENTORY
    );

    public static boolean isRequestingQuery(Window window) {
        InputConstants.Key key = ((KeyMappingAccess) QUERY_KEY).whatsThatSlot$getKey();
        if (key.equals(InputConstants.UNKNOWN)) {
            return false;
        }
        if (key.getType() == InputConstants.Type.MOUSE) {
            return GLFW.glfwGetMouseButton(window.getWindow(), key.getValue()) == GLFW.GLFW_PRESS;
        }
        return key.getType() == InputConstants.Type.KEYSYM && InputConstants.isKeyDown(window.getWindow(), key.getValue());
    }
}
