
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.decoratio.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.decoratio.DecoratioMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DecoratioModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DecoratioMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			tabData.accept(DecoratioModBlocks.COSMETIC_TABLE.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(DecoratioModItems.APPEARENCE_SMITHER.get());
			tabData.accept(DecoratioModItems.APPEARENCE_ALCHEMIST.get());
			tabData.accept(DecoratioModItems.APPEARENCE_ENCHANTER.get());
			tabData.accept(DecoratioModItems.APPEARENCE_BURN.get());
			tabData.accept(DecoratioModItems.APPEARENCE_POISON.get());
			tabData.accept(DecoratioModItems.APPEARENCE_SHADOW.get());
		}
	}
}
