package com.yourname.setmod;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = SetMod.MODID, version = SetMod.VERSION)
public class SetMod {
    public static final String MODID = "setmod";
    public static final String VERSION = "1.0";

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        KeyBindingHandler.register();
    }
}
