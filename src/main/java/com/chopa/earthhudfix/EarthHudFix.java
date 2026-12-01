package com.chopa.earthhudfix;

import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;

/**
 * Sous Forge 1.20.1, CustomizeGuiOverlayEvent.DebugText est envoye a chaque image, meme F3 ferme.
 * Earth Platform y ajoute ses lignes sans verifier F3 : on les retire quand F3 n'est pas ouvert.
 */
@Mod("earthhudfix")
public class EarthHudFix {
    /** Lignes d'Earth Platform : "Cubic: ...", "Far: ...", "Far sharpness ...", et les mesures "xxx 1.23 ms (max 4.5) x 68/s". */
    private static final Pattern EARTH_LINE = Pattern.compile("^(Cubic: |Far[: ]).*|.* ms [(]max [0-9.,]+[)] x [0-9]+/s.*");

    public EarthHudFix() {
        DistExecutor.safeRunWhenOn(Dist.CLIENT, () -> EarthHudFix::registerClient);
    }

    private static void registerClient() {
        MinecraftForge.EVENT_BUS.addListener(EventPriority.LOWEST, EarthHudFix::onDebugText);
    }

    private static void onDebugText(CustomizeGuiOverlayEvent.DebugText event) {
        if (Minecraft.getInstance().options.renderDebug) return;
        event.getLeft().removeIf(line -> line != null && EARTH_LINE.matcher(line).matches());
    }
}
