package com.yourname.setmod;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;

@SideOnly(Side.CLIENT)
public class KeyBindingHandler {
    public static KeyBinding[] keyBindings;

    public static final int EQUIP_SET_1 = 0;
    public static final int EQUIP_SET_2 = 1;
    public static final int EQUIP_SET_3 = 2;
    public static final int EQUIP_SET_4 = 3;
    public static final int EQUIP_SET_5 = 4;

    public static void register() {
        keyBindings = new KeyBinding[5];
        keyBindings[EQUIP_SET_1] = new KeyBinding("key.setmod.set1", Keyboard.KEY_F1, "Set Mod");
        keyBindings[EQUIP_SET_2] = new KeyBinding("key.setmod.set2", Keyboard.KEY_F2, "Set Mod");
        keyBindings[EQUIP_SET_3] = new KeyBinding("key.setmod.set3", Keyboard.KEY_F3, "Set Mod");
        keyBindings[EQUIP_SET_4] = new KeyBinding("key.setmod.set4", Keyboard.KEY_F4, "Set Mod");
        keyBindings[EQUIP_SET_5] = new KeyBinding("key.setmod.set5", Keyboard.KEY_F5, "Set Mod");

        for (KeyBinding kb : keyBindings) {
            ClientRegistry.registerKeyBinding(kb);
        }

        FMLCommonHandler.instance().bus().register(new KeyInputHandler());
    }
}
