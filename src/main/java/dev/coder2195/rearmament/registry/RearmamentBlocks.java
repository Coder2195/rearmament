package dev.coder2195.rearmament.registry;

import dev.coder2195.rearmament.key.RearmamentBlockItemIds;
import net.minecraft.core.Holder;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.WeightedPressurePlateBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import static dev.coder2195.rearmament.Rearmament.LOGGER;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

//? fabric {
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

//? } else {
/*import static dev.coder2195.rearmament.Rearmament.MOD_ID;
import net.neoforged.neoforge.registries.DeferredRegister;
*///? }

public interface RearmamentBlocks {
	//? neoforge
	//DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);

	Holder<Block> LANDMINE = register(RearmamentBlockItemIds.LANDMINE, p -> new WeightedPressurePlateBlock(100,BlockSetType.IRON, p), BlockBehaviour.Properties.of().mapColor(MapColor.NONE).strength(1F)
		.pushReaction(PushReaction.DESTROY));

	static Holder<Block> register(BlockItemId key, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties settings) {
		var blockKey = key.block();
		settings.setId(blockKey);

		//? fabric
		return Registry.registerForHolder(BuiltInRegistries.BLOCK, blockKey, blockFactory.apply(settings));
		//? neoforge
		//return BLOCKS.registerBlock(blockKey.identifier().getPath(), blockFactory, () -> settings);
	}

	static Holder<Block> register(BlockItemId key, BlockBehaviour.Properties settings) {
		return register(key, Block::new, settings);
	}

	static void init() {
		LOGGER.info("Initializing Rearmament Blocks...");
	}
}
