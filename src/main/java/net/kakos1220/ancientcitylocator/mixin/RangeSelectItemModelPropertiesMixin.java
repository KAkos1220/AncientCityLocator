package net.kakos1220.ancientcitylocator.mixin;

import com.mojang.serialization.MapCodec;
import net.kakos1220.ancientcitylocator.AncientCityLocator;
import net.kakos1220.ancientcitylocator.client.ModCompassAngle;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;

@Mixin(RangeSelectItemModelProperties.class)
public class RangeSelectItemModelPropertiesMixin {

    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void registerCustomProperties(final WritableRegistry<MapCodec<? extends RangeSelectItemModelProperty>> registry, CallbackInfo ci) {
        Registry.register(registry, Identifier.fromNamespaceAndPath(AncientCityLocator.MOD_ID, "ancient_compass"), ModCompassAngle.MAP_CODEC);
    }
}
