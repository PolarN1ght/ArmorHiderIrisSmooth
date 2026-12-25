package com.armorhideririssmooth;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Armor Hider Iris Smooth - a client-only compatibility addon.
 *
 * <p>Armor Hider 0.17.x deliberately replaces partially transparent armor with an opaque
 * "screen-door" dithered texture whenever an Iris shader pack is active. With some packs and custom
 * armor sets that shows up as dark/black blocks. This addon makes Armor Hider take its ordinary
 * alpha-blended armor path (the same path it uses when that option is set to Off) instead, so the
 * armor stays smoothly semi-transparent under shaders.</p>
 */
public final class ArmorHiderIrisSmooth implements ClientModInitializer {
	public static final String MOD_ID = "armorhider_iris_smooth";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		ArmorHiderIrisSmoothConfig.load();
		LOGGER.info("[ArmorHiderIrisSmooth] loaded (enabled={}, hideDitherNotice={})",
			ArmorHiderIrisSmoothConfig.isEnabled(),
			ArmorHiderIrisSmoothConfig.isHideDitherNotice());
	}
}
