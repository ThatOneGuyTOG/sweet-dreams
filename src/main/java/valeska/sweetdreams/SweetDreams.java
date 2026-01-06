package valeska.sweetdreams;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SweetDreams implements ModInitializer {
	public static final String MOD_ID = "sweet-dreams";


	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		LOGGER.info("Sweet Dreams are made of these.");
	}
}