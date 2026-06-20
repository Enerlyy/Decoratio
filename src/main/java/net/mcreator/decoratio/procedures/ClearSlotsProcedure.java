package net.mcreator.decoratio.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.common.capabilities.ForgeCapabilities;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.client.gui.components.EditBox;

import net.mcreator.decoratio.network.DecoratioModVariables;

import java.util.HashMap;

public class ClearSlotsProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, HashMap guistate) {
		if (entity == null || guistate == null)
			return;
		{
			BlockEntity _ent = world.getBlockEntity(BlockPos.containing((entity.getCapability(DecoratioModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DecoratioModVariables.PlayerVariables())).cosmeticTablePosX,
					(entity.getCapability(DecoratioModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DecoratioModVariables.PlayerVariables())).cosmeticTablePosY,
					(entity.getCapability(DecoratioModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DecoratioModVariables.PlayerVariables())).cosmeticTablePosZ));
			if (_ent != null) {
				final int _slotid = 0;
				final int _amount = 1;
				_ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
					if (capability instanceof IItemHandlerModifiable) {
						ItemStack _stk = capability.getStackInSlot(_slotid).copy();
						_stk.shrink(_amount);
						((IItemHandlerModifiable) capability).setStackInSlot(_slotid, _stk);
					}
				});
			}
		}
		{
			BlockEntity _ent = world.getBlockEntity(BlockPos.containing((entity.getCapability(DecoratioModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DecoratioModVariables.PlayerVariables())).cosmeticTablePosX,
					(entity.getCapability(DecoratioModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DecoratioModVariables.PlayerVariables())).cosmeticTablePosY,
					(entity.getCapability(DecoratioModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new DecoratioModVariables.PlayerVariables())).cosmeticTablePosZ));
			if (_ent != null) {
				final int _slotid = 1;
				final int _amount = 1;
				_ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
					if (capability instanceof IItemHandlerModifiable) {
						ItemStack _stk = capability.getStackInSlot(_slotid).copy();
						_stk.shrink(_amount);
						((IItemHandlerModifiable) capability).setStackInSlot(_slotid, _stk);
					}
				});
			}
		}
		if (guistate.get("text:name") instanceof EditBox _tf)
			_tf.setValue("");
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.villager.work_cartographer")), SoundSource.BLOCKS, 1, 1);
			} else {
				_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.villager.work_cartographer")), SoundSource.BLOCKS, 1, 1, false);
			}
		}
	}
}
