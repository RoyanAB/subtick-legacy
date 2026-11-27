package cn.royan.subtick.client;

import cn.royan.subtick.client.config.ConfigHandler;
import malilib.event.InitializationHandler;
import malilib.registry.Registry;
import net.ornithemc.osl.entrypoints.api.client.ClientModInitializer;

public class SubtickClientMod implements ClientModInitializer, InitializationHandler {
	@Override
	public void initClient() {
		Registry.INITIALIZATION_DISPATCHER.registerInitializationHandler(new SubtickClientMod());
	}

	@Override
	public void registerModHandlers() {
		Registry.CONFIG_MANAGER.registerConfigHandler(new ConfigHandler());
	}
}
