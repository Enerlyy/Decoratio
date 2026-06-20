
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.decoratio.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.decoratio.block.CosmeticTableBlock;
import net.mcreator.decoratio.DecoratioMod;

public class DecoratioModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, DecoratioMod.MODID);
	public static final RegistryObject<Block> COSMETIC_TABLE = REGISTRY.register("cosmetic_table", () -> new CosmeticTableBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}
