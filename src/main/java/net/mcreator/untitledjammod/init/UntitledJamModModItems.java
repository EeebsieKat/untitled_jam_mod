/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.untitledjammod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.untitledjammod.item.SweetBerryJamsicleItem;
import net.mcreator.untitledjammod.UntitledJamModMod;

import java.util.function.Function;

public class UntitledJamModModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(UntitledJamModMod.MODID);
	public static final DeferredItem<Item> SWEET_BERRY_JAMSICLE;
	static {
		SWEET_BERRY_JAMSICLE = register("sweet_berry_jamsicle", SweetBerryJamsicleItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}
}