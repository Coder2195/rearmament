package dev.coder2195.rearmament;

import dev.coder2195.rearmament.datagen.ModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.jspecify.annotations.NonNull;

public class RearmamentDatagen implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(@NonNull FabricDataGenerator generator) {
		var pack = generator.createPack();

		pack.addProvider(ModelProvider::new);
	}
}
