package com.levelscraft7.thelostcamera.fabric.mixin;

import com.levelscraft7.thelostcamera.client.CameraClientEvents;
import com.levelscraft7.thelostcamera.client.ClientPlatform;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    private void thelostcamera$zoomWithScroll(long window, double horizontal, double vertical,
                                               CallbackInfo callback) {
        if (!ClientPlatform.hasScreen(Minecraft.getInstance())
                && CameraClientEvents.onMouseScroll(vertical)) {
            callback.cancel();
        }
    }
}
