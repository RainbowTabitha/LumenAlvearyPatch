package com.furtabs.lumenalvearypatch.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Container class for mixins targeting TileEntityLumenAlveary inner classes.
 * Note: This class itself is not a mixin - it just holds the inner mixin classes.
 */
public class MixinTileEntityLumenAlveary {

    /**
     * Targets the TemperatureMatchingEffect inner class to make it work 24/7
     */
    @Mixin(
        targets = "Reika.ChromatiCraft.ModInterface.Bees.TileEntityLumenAlveary$TemperatureMatchingEffect",
        remap = false)
    public static abstract class MixinTemperatureMatchingEffect {

        @Inject(method = "worksWhenBeesDoNot", at = @At("HEAD"), cancellable = true, remap = false)
        private void forceWorksWhenBeesDoNot(CallbackInfoReturnable<Boolean> cir) {
            System.out
                .println("[LumenAlvearyPatch] TemperatureMatchingEffect.worksWhenBeesDoNot() called -> returning TRUE");
            cir.setReturnValue(true);
        }
    }

    /**
     * Targets the HumidityMatchingEffect inner class to make it work 24/7
     */
    @Mixin(
        targets = "Reika.ChromatiCraft.ModInterface.Bees.TileEntityLumenAlveary$HumidityMatchingEffect",
        remap = false)
    public static abstract class MixinHumidityMatchingEffect {

        @Inject(method = "worksWhenBeesDoNot", at = @At("HEAD"), cancellable = true, remap = false)
        private void forceWorksWhenBeesDoNot(CallbackInfoReturnable<Boolean> cir) {
            System.out
                .println("[LumenAlvearyPatch] HumidityMatchingEffect.worksWhenBeesDoNot() called -> returning TRUE");
            cir.setReturnValue(true);
        }
    }
}
