
package dev.coder2195.rearmament;

import dev.coder2195.rearmament.registry.RearmamentBlocks;
import dev.coder2195.rearmament.registry.RearmamentItems;
import net.fabricmc.api.ModInitializer;
import static dev.coder2195.rearmament.Rearmament.LOGGER;

public class RearmamentFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		RearmamentBlocks.init();
		RearmamentItems.init();

		LOGGER.info("Fabric!");
	}
}