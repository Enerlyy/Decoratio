
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.decoratio.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.Block;

import net.mcreator.decoratio.block.entity.CosmeticTableBlockEntity;
import net.mcreator.decoratio.DecoratioMod;

public class DecoratioModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, DecoratioMod.MODID);
	public static final RegistryObject<BlockEntityType<?>> COSMETIC_TABLE = register("cosmetic_table", DecoratioModBlocks.COSMETIC_TABLE, CosmeticTableBlockEntity::new);

	private static RegistryObject<BlockEntityType<?>> register(String registryname, RegistryObject<Block> block, BlockEntityType.BlockEntitySupplier<?> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}
}
