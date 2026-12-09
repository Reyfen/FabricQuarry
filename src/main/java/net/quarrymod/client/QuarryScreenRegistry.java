package net.quarrymod.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;

@Environment(EnvType.CLIENT)
public class QuarryScreenRegistry {

    private QuarryScreenRegistry() {
        // Left empty to hide the original constructor
    }

    public static void init() {
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, GuiType.QUARRY.getIdentifier(), GuiType.QUARRY.getGuiFactory());
    }
}
