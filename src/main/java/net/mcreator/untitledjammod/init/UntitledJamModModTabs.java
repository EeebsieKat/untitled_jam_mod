/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.untitledjammod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.untitledjammod.UntitledJamModMod;

@EventBusSubscriber
public class UntitledJamModModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, UntitledJamModMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
			tabData.accept(UntitledJamModModBlocks.JAM_JAR.get().asItem());
			tabData.accept(UntitledJamModModItems.SWEET_BERRY_JAMSICLE.get());
			tabData.accept(UntitledJamModModBlocks.SWEET_BERRY_JAM.get().asItem());
		}
	}
}