package fog.mixin;

import fog.FogMod;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.FogParameters;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.world.level.material.FogType;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public class FogMixin {
    @Inject(method = "setupFog", at = @At("RETURN"), cancellable = true)
    private static void customFog(Camera camera, FogRenderer.FogMode mode, Vector4f color, float view,
            boolean thick, float tick, CallbackInfoReturnable<FogParameters> cir) {
        if (!FogMod.enabled || mode != FogRenderer.FogMode.FOG_TERRAIN || camera.getFluidInCamera() != FogType.NONE) return;
        FogParameters f = cir.getReturnValue();
        float end = FogMod.distance;
        float start = end * (1f - FogMod.density / 100f);
        cir.setReturnValue(new FogParameters(Math.min(start, end - 0.1f), end, f.shape(),
            f.red(), f.green(), f.blue(), f.alpha()));
    }
}
