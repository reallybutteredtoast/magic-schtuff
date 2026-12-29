package net.butteredtoast.magic.item;

import net.butteredtoast.magic.Magic;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item SHARD = registerItem("shard", new Item(new FabricItemSettings()));
    public static final Item MANA_FOCUS = registerItem("mana_focus", new Item(new FabricItemSettings()));

    private static void addItemsToIngredientsItemGroup(FabricItemGroupEntries entries){
        entries.add(SHARD);

    }
    private static void addItemsToCombatItemGroup(FabricItemGroupEntries entries){
        entries.add(MANA_FOCUS);
    }

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, new Identifier(Magic.MOD_ID, name), item);
    }


    public static void RegisterModItems(){
        Magic.LOGGER.info("Registering items for " + Magic.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::addItemsToIngredientsItemGroup);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(ModItems::addItemsToCombatItemGroup);
    }


}
