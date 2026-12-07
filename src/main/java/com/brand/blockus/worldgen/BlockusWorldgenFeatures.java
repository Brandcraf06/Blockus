package com.brand.blockus.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.function.Predicate;

import static com.brand.blockus.worldgen.BlockusWorldgenProvider.*;


public class BlockusWorldgenFeatures {
    public static final Predicate<BiomeSelectionContext> OVERWORLD_NO_ICE_CAVES = BiomeSelectors.foundInOverworld().and(BiomeSelectors.excludeByKey(Biomes.ICE_CAVES));
    public static final Predicate<BiomeSelectionContext> ICE_CAVES = BiomeSelectors.includeByKey(Biomes.ICE_CAVES);

    public static void registerFeature() {
        addOreWithIceCaves(PLACED_LIMESTONE_UPPER, PLACED_ICE_CAVE_LIMESTONE_UPPER);
        addOreWithIceCaves(PLACED_LIMESTONE_LOWER, PLACED_ICE_CAVE_LIMESTONE_LOWER);
        addOre(OVERWORLD_NO_ICE_CAVES, PLACED_MARBLE);
        addOreWithIceCaves(PLACED_BLUESTONE, PLACED_ICE_CAVE_BLUESTONE);
        addOre(OVERWORLD_NO_ICE_CAVES, PLACED_VIRIDITE);
        addOre(BiomeSelectors.includeByKey(Biomes.DEEP_DARK), PLACED_VIRIDITE_EXTRA);

        addVegetation(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.DARK_FOREST, Biomes.FLOWER_FOREST, Biomes.CHERRY_GROVE), PLACED_WHITE_OAK);
        addVegetation(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.FLOWER_FOREST), PLACED_FALLEN_WHITE_OAK);
        addVegetation(BiomeSelectors.tag(ConventionalBiomeTags.IS_PLAINS), PLACED_WHITE_OAK_RARE);
        addVegetation(BiomeSelectors.tag(ConventionalBiomeTags.IS_PLAINS), PLACED_FALLEN_WHITE_OAK);

        addVegetation(BiomeSelectors.tag(ConventionalBiomeTags.IS_FLOWER_FOREST), PLACED_RAINBOW_ROSE);
        addVegetation(BiomeSelectors.includeByKey(Biomes.MEADOW), PLACED_RAINBOW_ROSE);
    }


    public static void addOre(Predicate<BiomeSelectionContext> biomeSelector, ResourceKey<PlacedFeature> placedFeatureKey) {
        BiomeModifications.addFeature(biomeSelector, GenerationStep.Decoration.UNDERGROUND_ORES, placedFeatureKey);
    }

    public static void addOreWithIceCaves(ResourceKey<PlacedFeature> ore, ResourceKey<PlacedFeature> iceCaveOre) {
        addOre(OVERWORLD_NO_ICE_CAVES, ore);
        addOre(ICE_CAVES, iceCaveOre);
    }

    public static void addVegetation(Predicate<BiomeSelectionContext> biomeSelector, ResourceKey<PlacedFeature> placedFeatureKey) {
        BiomeModifications.addFeature(biomeSelector, GenerationStep.Decoration.VEGETAL_DECORATION, placedFeatureKey);
    }
}
