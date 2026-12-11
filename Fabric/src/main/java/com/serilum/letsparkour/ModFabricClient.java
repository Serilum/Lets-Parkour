package com.serilum.letsparkour;

import net.fabricmc.api.ClientModInitializer;
import com.serilum.letsparkour.util.Reference;
import com.serilum.collective.check.ShouldLoadCheck;

public class ModFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() { 
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		registerEvents();
	}
	
	private void registerEvents() {

	}
}
