package dev.coder2195.rearmament.key;

import dev.coder2195.rearmament.Rearmament;
import net.minecraft.references.BlockItemId;

public interface RearmamentBlockItemIds {
	BlockItemId LANDMINE = id("landmine");

	static BlockItemId id(String id) {
		return BlockItemId.create(Rearmament.id(id), Rearmament.id(id));
	}

	static BlockItemId id(String blockId, String itemId) {
		return BlockItemId.create(Rearmament.id(blockId), Rearmament.id(itemId));
	}
}
