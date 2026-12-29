package net.butteredtoast.magic;

import net.butteredtoast.magic.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Magic implements ModInitializer {
	public static final String MOD_ID = "magic";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.RegisterModItems();
	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
