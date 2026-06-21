package dev.coder2195.rearmament.registry;

import dev.coder2195.rearmament.key.RearmamentBlockItemIds;
import net.minecraft.core.Holder;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

import static dev.coder2195.rearmament.Rearmament.LOGGER;

//? fabric {
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
//? } else {
/*import static dev.coder2195.rearmament.Rearmament.MOD_ID;

import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
*///? }

public interface RearmamentItems {
	//? neoforge
	//DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);

	Holder<Item> LANDMINE = registerBlock(RearmamentBlockItemIds.LANDMINE, RearmamentBlocks.LANDMINE);

	static Holder<Item> register(ResourceKey<Item> key, Function<Item.Properties, Item> itemFactory, Item.Properties properties) {
		properties.setId(key);

		//? fabric
		return Registry.registerForHolder(BuiltInRegistries.ITEM, key, itemFactory.apply(properties));
		//? neoforge
		//return ITEMS.registerItem(key.identifier().getPath(), itemFactory, () -> properties);
	}

	static Holder<Item> registerBlock(BlockItemId key, Holder<Block> block) {
		return registerBlock(key, block, new Item.Properties());
	}

	static Holder<Item> registerBlock(BlockItemId key, Holder<Block> block, Item.Properties properties) {
		var itemKey = key.item();
		properties.useBlockDescriptionPrefix().setId(itemKey);

		//? fabric
		return register(itemKey, properties1 -> new BlockItem(block.value(), properties), properties);
		//? neoforge
		//return ITEMS.registerSimpleBlockItem(itemKey.identifier().getPath(), block::value, () -> properties);
	}


	static Holder<Item> register(ResourceKey<Item> key, Function<Item.Properties, Item> itemFactory) {
		return register(key, itemFactory, new Item.Properties());
	}

	static Holder<Item> register(ResourceKey<Item> key) {
		return register(key, Item::new);
	}

	static Holder<Item> register(ResourceKey<Item> key, Item.Properties properties) {
		return register(key, Item::new, properties);
	}

	static void init() {
		LOGGER.info("Initializing Rearmament Items...");
	}
}
