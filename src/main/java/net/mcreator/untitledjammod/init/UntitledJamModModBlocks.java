/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.untitledjammod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import net.mcreator.untitledjammod.block.SweetBerryJamBlock;
import net.mcreator.untitledjammod.block.JamJarBlock;
import net.mcreator.untitledjammod.UntitledJamModMod;

import java.util.function.Function;

public class UntitledJamModModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(UntitledJamModMod.MODID);
	public static final DeferredBlock<Block> JAM_JAR;
	public static final DeferredBlock<Block> SWEET_BERRY_JAM;
	static {
		JAM_JAR = register("jam_jar", JamJarBlock::new);
		SWEET_BERRY_JAM = register("sweet_berry_jam", SweetBerryJamBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}