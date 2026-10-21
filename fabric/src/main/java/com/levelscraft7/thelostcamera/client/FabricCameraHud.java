package com.levelscraft7.thelostcamera.client;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.resources.Identifier;

import java.util.List;

/** Keeps the camera interface visible while replacing the vanilla HUD. */
final class FabricCameraHud {
    private static final List<Identifier> VANILLA_ELEMENTS = List.of(
            VanillaHudElements.MISC_OVERLAYS,
            VanillaHudElements.CROSSHAIR,
            VanillaHudElements.SPECTATOR_MENU,
            VanillaHudElements.HOTBAR,
            VanillaHudElements.ARMOR_BAR,
            VanillaHudElements.HEALTH_BAR,
            VanillaHudElements.FOOD_BAR,
            VanillaHudElements.AIR_BAR,
            VanillaHudElements.MOUNT_HEALTH,
            VanillaHudElements.INFO_BAR,
            VanillaHudElements.EXPERIENCE_LEVEL,
            VanillaHudElements.HELD_ITEM_TOOLTIP,
            VanillaHudElements.SPECTATOR_TOOLTIP,
            VanillaHudElements.MOB_EFFECTS,
            VanillaHudElements.BOSS_BAR,
            VanillaHudElements.SLEEP,
            VanillaHudElements.DEMO_TIMER,
            VanillaHudElements.SCOREBOARD,
            VanillaHudElements.OVERLAY_MESSAGE,
            VanillaHudElements.TITLE_AND_SUBTITLE,
            VanillaHudElements.CHAT,
            VanillaHudElements.PLAYER_LIST,
            VanillaHudElements.SUBTITLES
    );

    private FabricCameraHud() {
    }

    static void register() {
        for (Identifier elementId : VANILLA_ELEMENTS) {
            HudElementRegistry.replaceElement(elementId, vanillaElement -> (graphics, deltaTracker) -> {
                if (!CameraClientEvents.shouldSuppressVanillaHud()) {
                    vanillaElement.extractRenderState(graphics, deltaTracker);
                }
            });
        }
    }
}
