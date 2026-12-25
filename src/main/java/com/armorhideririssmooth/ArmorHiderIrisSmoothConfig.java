package com.armorhideririssmooth;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Small properties file, read once at client startup. Values are intentionally simple:
 *
 * <pre>
 * enabled=true            - false restores Armor Hider's default dithered look
 * hideDitherNotice=true   - hides Armor Hider's "using dithering" join message while this fix is on
 * </pre>
 *
 * <p>The file is written with UTF-8 so the Chinese comments survive; reading uses a Reader rather
 * than the classic ISO-8859-1 Properties.load(InputStream) so that also works.</p>
 */
public final class ArmorHiderIrisSmoothConfig {
	private static final Path PATH = FabricLoader.getInstance().getConfigDir()
		.resolve("armorhider-iris-smooth.properties");

	private static volatile boolean enabled = true;
	private static volatile boolean hideDitherNotice = true;

	private ArmorHiderIrisSmoothConfig() {
	}

	public static void load() {
		if (!Files.isRegularFile(PATH)) {
			writeDefault();
			return;
		}

		Properties properties = new Properties();
		try (Reader reader = Files.newBufferedReader(PATH, StandardCharsets.UTF_8)) {
			properties.load(reader);
		} catch (IOException exception) {
			ArmorHiderIrisSmooth.LOGGER.warn("[ArmorHiderIrisSmooth] cannot read {}, keeping defaults", PATH, exception);
			return;
		}

		enabled = booleanOf(properties, "enabled", enabled);
		hideDitherNotice = booleanOf(properties, "hideDitherNotice", hideDitherNotice);
	}

	private static void writeDefault() {
		String text = """
			# Armor Hider Iris Smooth - client compatibility addon
			# 设为 false 可关闭本修复，恢复 Armor Hider 默认的光影抖动(dithering)半透明。修改后需重启游戏。
			enabled=true
			# 设为 false 则仍显示 Armor Hider 的“正在使用抖动半透明”进服提示。修改后需重启游戏。
			hideDitherNotice=true
			""";
		try {
			Files.createDirectories(PATH.getParent());
			Files.writeString(PATH, text, StandardCharsets.UTF_8);
		} catch (IOException exception) {
			ArmorHiderIrisSmooth.LOGGER.warn("[ArmorHiderIrisSmooth] cannot write default config {}", PATH, exception);
		}
	}

	private static boolean booleanOf(Properties properties, String key, boolean fallback) {
		String value = properties.getProperty(key);
		return value == null ? fallback : Boolean.parseBoolean(value.trim());
	}

	public static boolean isEnabled() {
		return enabled;
	}

	public static boolean isHideDitherNotice() {
		return hideDitherNotice;
	}
}
