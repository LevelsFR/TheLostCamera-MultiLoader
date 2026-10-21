package com.levelscraft7.thelostcamera.client;

import com.levelscraft7.thelostcamera.TheLostCamera;
import com.levelscraft7.thelostcamera.client.album.ClientAlbumState;
import com.levelscraft7.thelostcamera.client.photo.ClientPhotoCache;
import com.levelscraft7.thelostcamera.client.photo.ClientPhotoCapture;
import com.levelscraft7.thelostcamera.item.LostCameraItem;
import com.levelscraft7.thelostcamera.network.payload.LowerCameraPayload;
import com.levelscraft7.thelostcamera.platform.PlatformServices;
import com.levelscraft7.thelostcamera.registry.ModItems;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/** Shared client camera behavior. Loader adapters forward their native events here. */
public final class CameraClientEvents {
    private static final Identifier VIEWFINDER = Identifier.fromNamespaceAndPath(
            TheLostCamera.MOD_ID, "textures/gui/viewfinder.png");
    private static final int OUTSIDE_FRAME_COLOR = 0xFF080808;
    private static final int EXPOSURE_TEXT = 0xFFFFF2D0;
    private static final int EXPOSURE_PANEL = 0xB0000000;
    private static final int EXPOSURE_BORDER = 0xFFD2A65A;
    private static final int RUIN_LOCK_TEXT = 0xFFFFE3A0;
    private static Boolean hudHiddenBeforeCamera;

    private CameraClientEvents() {
    }

    /** Returns true when the loader event must be canceled after drawing the viewfinder. */
    public static boolean renderOverlay(GuiGraphicsExtractor graphics) {
        Minecraft minecraft = Minecraft.getInstance();
        if (ClientPlatform.hasScreen(minecraft) || !isCameraActive()) {
            return false;
        }
        minecraft.options.setCameraType(CameraType.FIRST_PERSON);
        drawViewfinder(graphics, minecraft);
        return true;
    }

    public static boolean onMouseScroll(double delta) {
        return CameraZoomManager.scroll(delta);
    }

    public static boolean shouldHideHand() {
        return isCameraActive() || ClientPhotoCapture.isCapturing();
    }

    public static boolean shouldSuppressVanillaHud() {
        Minecraft minecraft = Minecraft.getInstance();
        return !ClientPlatform.hasScreen(minecraft) && (isCameraActive() || ClientPhotoCapture.isCapturing());
    }

    public static boolean shouldUseCameraFov() {
        Minecraft minecraft = Minecraft.getInstance();
        return !ClientPlatform.hasScreen(minecraft) && (isCameraActive() || ClientPhotoCapture.isCapturing());
    }

    public static float fov(float baseFov) {
        return CameraZoomManager.fov(baseFov);
    }

    public static CameraAngles cameraAngles() {
        CameraShakeManager.Offsets shake = CameraShakeManager.offsets();
        CameraShutterEffect.Offsets shutter = CameraShutterEffect.offsets();
        return new CameraAngles(shake.yaw(), shake.pitch() + shutter.pitch(), shake.roll() + shutter.roll());
    }

    public static void onClientTick() {
        Minecraft minecraft = Minecraft.getInstance();
        boolean cameraHudActive = shouldSuppressVanillaHud();
        updateCameraHudVisibility(minecraft, cameraHudActive);
        CameraZoomManager.update(cameraHudActive);
    }

    public static void onRenderFrame() {
        ClientPhotoCapture.onRenderFrame();
    }

    public static void onLogout() {
        updateCameraHudVisibility(Minecraft.getInstance(), false);
        ClientAlbumState.clear();
        ClientPhotoCache.clear();
        CameraShutterEffect.reset();
        CameraShakeManager.reset();
    }

    private static void updateCameraHudVisibility(Minecraft minecraft, boolean cameraHudActive) {
        if (cameraHudActive) {
            if (hudHiddenBeforeCamera == null) {
                hudHiddenBeforeCamera = ClientPlatform.isHudHidden(minecraft);
            }
            if (ClientPlatform.isHudHidden(minecraft)) {
                ClientPlatform.setHudHidden(minecraft, false);
            }
            return;
        }

        if (hudHiddenBeforeCamera != null) {
            if (ClientPlatform.isHudHidden(minecraft) != hudHiddenBeforeCamera) {
                ClientPlatform.setHudHidden(minecraft, hudHiddenBeforeCamera);
            }
            hudHiddenBeforeCamera = null;
        }
    }

    /** Consumes the first Escape press while the viewfinder is active. */
    public static boolean consumeEscape() {
        Minecraft minecraft = Minecraft.getInstance();
        if (ClientPlatform.hasScreen(minecraft) || (!isCameraActive() && !ClientPhotoCapture.isCapturing())) {
            return false;
        }
        ClientPhotoCapture.cancelPending();
        lowerLocalCamera();
        PlatformServices.sendToServer(new LowerCameraPayload());
        return true;
    }

    public static boolean isCameraActive() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft.player != null
                && (isActiveCameraStack(minecraft.player.getMainHandItem())
                || isActiveCameraStack(minecraft.player.getOffhandItem()));
    }

    private static boolean isActiveCameraStack(ItemStack stack) {
        return stack.getItem() == ModItems.LOST_CAMERA.get() && LostCameraItem.isActive(stack);
    }

    private static void lowerLocalCamera() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }
        ItemStack mainHand = minecraft.player.getMainHandItem();
        if (isActiveCameraStack(mainHand)) {
            LostCameraItem.setActive(mainHand, false);
        }
        ItemStack offHand = minecraft.player.getOffhandItem();
        if (isActiveCameraStack(offHand)) {
            LostCameraItem.setActive(offHand, false);
        }
    }

    private static void drawViewfinder(GuiGraphicsExtractor graphics, Minecraft minecraft) {
        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();
        int frameSize = Math.min((int) (screenWidth * 0.92F), (int) (screenHeight * 0.86F));
        int x = (screenWidth - frameSize) / 2;
        int y = (screenHeight - frameSize) / 2;

        drawPanel(graphics, 0, 0, x, screenHeight);
        drawPanel(graphics, x + frameSize, 0, screenWidth - x - frameSize, screenHeight);
        drawPanel(graphics, x, 0, frameSize, y);
        drawPanel(graphics, x, y + frameSize, frameSize, screenHeight - y - frameSize);
        graphics.blit(RenderPipelines.GUI_TEXTURED, VIEWFINDER, x, y, 0.0F, 0.0F,
                frameSize, frameSize, 512, 384, 512, 384);
        drawExposureHud(graphics, minecraft, x, y, frameSize);

        Component zoomHint = Component.translatable("gui.thelostcamera.camera.zoom_hint");
        int hintWidth = minecraft.font.width(zoomHint);
        int hintHeight = minecraft.font.lineHeight + 8;
        int hintX = x + (frameSize - hintWidth - 16) / 2;
        int hintY = y + 31;
        graphics.fill(hintX, hintY, hintX + hintWidth + 16, hintY + hintHeight, EXPOSURE_PANEL);
        graphics.outline(hintX, hintY, hintWidth + 16, hintHeight, EXPOSURE_BORDER);
        graphics.text(minecraft.font, zoomHint.getVisualOrderText(), hintX + 8, hintY + 4, EXPOSURE_TEXT, true);

        if (CameraZoomManager.hasFramedRuin()) {
            Component lock = Component.translatable("gui.thelostcamera.camera.ruin_lock");
            graphics.text(minecraft.font, lock.getVisualOrderText(),
                    x + (frameSize - minecraft.font.width(lock)) / 2, y + 10, RUIN_LOCK_TEXT, true);
        }
    }

    private static void drawExposureHud(GuiGraphicsExtractor graphics, Minecraft minecraft,
                                        int frameX, int frameY, int frameSize) {
        CameraZoomManager.Exposure exposure = CameraZoomManager.exposure();
        Component settings = Component.literal(CameraZoomManager.focalLengthMm() + " mm   f/"
                + exposure.aperture() + "   1/" + exposure.shutterDenominator()
                + " s   ISO " + exposure.iso());
        int horizontalPadding = 10;
        int verticalPadding = 4;
        int settingsWidth = minecraft.font.width(settings);
        int panelWidth = Math.min(frameSize - 20, settingsWidth + horizontalPadding * 2);
        int panelHeight = minecraft.font.lineHeight + verticalPadding * 2;
        int panelX = frameX + (frameSize - panelWidth) / 2;
        int panelY = frameY + frameSize - panelHeight - 7;
        graphics.fill(panelX, panelY, panelX + panelWidth, panelY + panelHeight, EXPOSURE_PANEL);
        graphics.outline(panelX, panelY, panelWidth, panelHeight, EXPOSURE_BORDER);
        graphics.text(minecraft.font, settings.getVisualOrderText(),
                panelX + (panelWidth - settingsWidth) / 2, panelY + verticalPadding, EXPOSURE_TEXT, true);
    }

    private static void drawPanel(GuiGraphicsExtractor graphics, int x, int y, int width, int height) {
        if (width > 0 && height > 0) {
            graphics.fill(x, y, x + width, y + height, OUTSIDE_FRAME_COLOR);
        }
    }

    public record CameraAngles(float yaw, float pitch, float roll) {
    }
}
