
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.decoratio.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.decoratio.item.AppearenceSmitherItem;
import net.mcreator.decoratio.item.AppearenceShadowItem;
import net.mcreator.decoratio.item.AppearencePoisonItem;
import net.mcreator.decoratio.item.AppearenceEnchanterItem;
import net.mcreator.decoratio.item.AppearenceBurnItem;
import net.mcreator.decoratio.item.AppearenceAlchemistItem;
import net.mcreator.decoratio.DecoratioMod;

public class DecoratioModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, DecoratioMod.MODID);
	public static final RegistryObject<Item> COSMETIC_TABLE = block(DecoratioModBlocks.COSMETIC_TABLE);
	public static final RegistryObject<Item> APPEARENCE_SMITHER = REGISTRY.register("appearence_smither", () -> new AppearenceSmitherItem());
	public static final RegistryObject<Item> APPEARENCE_ALCHEMIST = REGISTRY.register("appearence_alchemist", () -> new AppearenceAlchemistItem());
	public static final RegistryObject<Item> APPEARENCE_ENCHANTER = REGISTRY.register("appearence_enchanter", () -> new AppearenceEnchanterItem());
	public static final RegistryObject<Item> APPEARENCE_BURN = REGISTRY.register("appearence_burn", () -> new AppearenceBurnItem());
	public static final RegistryObject<Item> APPEARENCE_POISON = REGISTRY.register("appearence_poison", () -> new AppearencePoisonItem());
	public static final RegistryObject<Item> APPEARENCE_SHADOW = REGISTRY.register("appearence_shadow", () -> new AppearenceShadowItem());

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
