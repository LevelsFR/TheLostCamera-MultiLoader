package com.levelscraft7.thelostcamera.fabric.mixin;

import com.levelscraft7.thelostcamera.client.CameraClientEvents;
import com.levelscraft7.thelostcamera.client.photo.ClientPhotoCapture;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(method = "renderItemInHand", at = @At("HEAD"), cancellable = true)
    private void thelostcamera$hideCameraItem(CallbackInfo callback) {
        if (CameraClientEvents.shouldHideHand()) {
            callback.cancel();
        }
    }

    @Inject(method = "renderLevel", at = @At("TAIL"))
    private void thelostcamera$captureRenderedFrame(CallbackInfo callback) {
        ClientPhotoCapture.onRenderFrame();
    }
}
