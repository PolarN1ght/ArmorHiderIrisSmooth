package com.armorhideririssmooth.mixin;

import com.armorhideririssmooth.ArmorHiderIrisSmoothConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Armor Hider sends "Armor Hider is using dithering..." to chat on join while a shader pack is
 * active. Once this addon bypasses the dither path that message is no longer true, so hide just
 * that one message. Other Armor Hider chat messages are untouched.
 */
@Mixin(targets = "de.zannagh.armorhider.client.utils.McClientUtils", remap = false)
public abstract class McClientUtilsMixin {
	private static final String DITHERING_NOTICE_KEY = "armorhider.notice.dithering_on_join";

	@Inject(
		method = "showChatMessage(Lnet/minecraft/network/chat/Component;)V",
		at = @At("HEAD"),
		cancellable = true,
		remap = false,
		require = 0
	)
	private static void armorHiderIrisSmooth$hideDitherNotice(Component message, CallbackInfo callback) {
		if (!ArmorHiderIrisSmoothConfig.isEnabled() || !ArmorHiderIrisSmoothConfig.isHideDitherNotice()) {
			return;
		}
		if (message.getContents() instanceof TranslatableContents contents
			&& DITHERING_NOTICE_KEY.equals(contents.getKey())) {
			callback.cancel();
		}
	}
}
