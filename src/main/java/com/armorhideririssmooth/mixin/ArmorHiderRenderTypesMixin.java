package com.armorhideririssmooth.mixin;

import com.armorhideririssmooth.ArmorHiderIrisSmoothConfig;
import de.zannagh.armorhider.net.packets.PlayerConfig;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * The one and only rendering change: Armor Hider asks this method for the opaque dithered cutout
 * render type while Iris is active. Returning null makes every caller fall through to Armor Hider's
 * normal alpha-blended translucent armor render type (the same fallback it uses when its
 * "Shader Partial Transparency (Iris)" option is Off).
 *
 * <p>Targeted by name, remap = false: this is another mod's class and it keeps official Minecraft
 * names at runtime, so no obfuscation mapping should be applied. require = 0 means a future Armor
 * Hider that drops the method only makes this addon inert; it must not crash the game.</p>
 */
@Mixin(targets = "de.zannagh.armorhider.client.render.rendertype.ArmorHiderRenderTypes", remap = false)
public abstract class ArmorHiderRenderTypesMixin {
	@Inject(
		method = "ditheredArmorCutout(Lnet/minecraft/resources/Identifier;FLde/zannagh/armorhider/net/packets/PlayerConfig;)Lnet/minecraft/client/renderer/rendertype/RenderType;",
		at = @At("HEAD"),
		cancellable = true,
		remap = false,
		require = 0
	)
	private static void armorHiderIrisSmooth$useSmoothTranslucency(
		Identifier base,
		float opacity,
		PlayerConfig config,
		CallbackInfoReturnable<RenderType> callback
	) {
		if (ArmorHiderIrisSmoothConfig.isEnabled()) {
			callback.setReturnValue(null);
		}
	}
}
