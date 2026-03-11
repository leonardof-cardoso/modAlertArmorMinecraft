package com.yourname.setmod;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventbus.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class KeyInputHandler {

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) return;

        InventoryPlayer inventory = mc.thePlayer.inventory;

        // F1 - Equipar Set 1 (Espada + Armadura Diamante)
        if (KeyBindingHandler.keyBindings[KeyBindingHandler.EQUIP_SET_1].isPressed()) {
            equipSet(inventory, 1);
        }
        // F2 - Equipar Set 2
        if (KeyBindingHandler.keyBindings[KeyBindingHandler.EQUIP_SET_2].isPressed()) {
            equipSet(inventory, 2);
        }
        // F3 - Equipar Set 3
        if (KeyBindingHandler.keyBindings[KeyBindingHandler.EQUIP_SET_3].isPressed()) {
            equipSet(inventory, 3);
        }
        // F4 - Equipar Set 4
        if (KeyBindingHandler.keyBindings[KeyBindingHandler.EQUIP_SET_4].isPressed()) {
            equipSet(inventory, 4);
        }
        // F5 - Equipar Set 5
        if (KeyBindingHandler.keyBindings[KeyBindingHandler.EQUIP_SET_5].isPressed()) {
            equipSet(inventory, 5);
        }
    }

    private void equipSet(InventoryPlayer inventory, int setNumber) {
        // Basicamente swapeia itens da hotbar para o slot de armadura
        // Você pode customizar os slots aqui
        ItemStack head = null;
        ItemStack chest = null;
        ItemStack legs = null;
        ItemStack feet = null;
        ItemStack mainHand = null;

        switch (setNumber) {
            case 1:
                // Set 1: Pega itens dos slots 0-4 da hotbar
                mainHand = inventory.getStackInSlot(0);
                head = inventory.getStackInSlot(1);
                chest = inventory.getStackInSlot(2);
                legs = inventory.getStackInSlot(3);
                feet = inventory.getStackInSlot(4);
                break;
            case 2:
                // Set 2: Pega itens dos slots 5-9
                mainHand = inventory.getStackInSlot(5);
                head = inventory.getStackInSlot(6);
                chest = inventory.getStackInSlot(7);
                legs = inventory.getStackInSlot(8);
                feet = inventory.getStackInSlot(9);
                break;
            // Adicione mais sets conforme necessário
        }

        // Equipa os itens
        swapArmor(inventory, 0, mainHand);
        swapArmor(inventory, 1, head);
        swapArmor(inventory, 2, chest);
        swapArmor(inventory, 3, legs);
    }

    private void swapArmor(InventoryPlayer inventory, int armorSlot, ItemStack item) {
        if (item == null) return;
        
        // Armor slots: 0=feet, 1=legs, 2=chest, 3=head
        // Inventory slots: 36=feet, 37=legs, 38=chest, 39=head
        ItemStack temp = inventory.armorInventory[armorSlot];
        inventory.armorInventory[armorSlot] = item;
        
        // Find and put back the old armor
        for (int i = 0; i < 36; i++) {
            if (inventory.getStackInSlot(i) == null) {
                inventory.setInventorySlotContents(i, temp);
                break;
            }
        }
    }
}
