package com.levelscraft7.thelostcamera.fabric.mixin;

import com.levelscraft7.thelostcamera.client.CameraClientEvents;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class CameraFovMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void thelostcamera$applyCameraZoom(CallbackInfoReturnable<Float> callback) {
        if (CameraClientEvents.shouldUseCameraFov()) {
            callback.setReturnValue(CameraClientEvents.fov(callback.getReturnValue()));
        }
    }

    @ModifyArg(
            method = "update",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setupPerspective(FFFFF)V"),
            index = 2
    )
    private float thelostcamera$zoomRenderedProjection(float baseFov) {
        return CameraClientEvents.shouldUseCameraFov() ? CameraClientEvents.fov(baseFov) : baseFov;
    }
}
