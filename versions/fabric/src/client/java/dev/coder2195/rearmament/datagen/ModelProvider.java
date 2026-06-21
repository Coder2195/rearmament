package dev.coder2195.rearmament.datagen;

import dev.coder2195.rearmament.registry.RearmamentBlocks;
import dev.coder2195.rearmament.registry.RearmamentItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModelProvider extends FabricModelProvider {
	public ModelProvider(FabricPackOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
		blockModelGenerators.createWeightedPressurePlate(RearmamentBlocks.LANDMINE.value(), RearmamentBlocks.LANDMINE.value());
	}

	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerators) {
		itemModelGenerators.generateFlatItem(RearmamentItems.LANDMINE.value(), ModelTemplates.FLAT_ITEM);
	}
}
