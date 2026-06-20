
package net.mcreator.decoratio.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class AppearenceAlchemistItem extends Item {
	public AppearenceAlchemistItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
