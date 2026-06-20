
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.decoratio.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.extensions.IForgeMenuType;

import net.minecraft.world.inventory.MenuType;

import net.mcreator.decoratio.world.inventory.CosmeticTableGUIMenu;
import net.mcreator.decoratio.DecoratioMod;

public class DecoratioModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, DecoratioMod.MODID);
	public static final RegistryObject<MenuType<CosmeticTableGUIMenu>> COSMETIC_TABLE_GUI = REGISTRY.register("cosmetic_table_gui", () -> IForgeMenuType.create(CosmeticTableGUIMenu::new));
}
