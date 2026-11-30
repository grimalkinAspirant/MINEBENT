package com.grimalkinAspirant.minebent.world;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class MINEBENTFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> COBALT_TREE = key("cobalt_tree");

    private static ResourceKey<ConfiguredFeature<?, ?>> key(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath("minebent", name));
    }
}
