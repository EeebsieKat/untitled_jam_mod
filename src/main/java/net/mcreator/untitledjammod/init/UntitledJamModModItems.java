/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.untitledjammod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.untitledjammod.item.SweetBerryJamsicleItem;
import net.mcreator.untitledjammod.UntitledJamModMod;

import java.util.function.Function;

public class UntitledJamModModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(UntitledJamModMod.MODID);
	public static final DeferredItem<Item> JAM_JAR;
	public static final DeferredItem<Item> SWEET_BERRY_JAMSICLE;
	public static final DeferredItem<Item> SWEET_BERRY_JAM;
	static {
		JAM_JAR = block(UntitledJamModModBlocks.JAM_JAR, new Item.Properties().stacksTo(16));
		SWEET_BERRY_JAMSICLE = register("sweet_berry_jamsicle", SweetBerryJamsicleItem::new);
		SWEET_BERRY_JAM = block(UntitledJamModModBlocks.SWEET_BERRY_JAM, new Item.Properties().stacksTo(16));
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), () -> properties);
	}
}