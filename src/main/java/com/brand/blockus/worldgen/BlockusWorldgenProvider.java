package com.brand.blockus.worldgen;

import com.brand.blockus.Blockus;
import com.brand.blockus.registry.content.BlockusBlocks;
import com.brand.blockus.worldgen.foliage.WhiteOakFoliagePlacer;
import com.google.common.collect.ImmutableList;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.features.VegetationFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FallenTreeConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AlterGroundDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLogsDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.PlaceOnGroundDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class BlockusWorldgenProvider extends FabricDynamicRegistryProvider {

    public static final ResourceKey<ConfiguredFeature<?, ?>> LIMESTONE = configured("ore_limestone");
    public static final ResourceKey<PlacedFeature> PLACED_LIMESTONE_UPPER = placed("ore_limestone_upper");
    public static final ResourceKey<PlacedFeature> PLACED_LIMESTONE_LOWER = placed("ore_limestone_lower");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MARBLE = configured("ore_marble");
    public static final ResourceKey<PlacedFeature> PLACED_MARBLE = placed("ore_marble");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BLUESTONE = configured("ore_bluestone");
    public static final ResourceKey<PlacedFeature> PLACED_BLUESTONE = placed("ore_bluestone");

    public static final ResourceKey<ConfiguredFeature<?, ?>> VIRIDITE = configured("ore_viridite");
    public static final ResourceKey<PlacedFeature> PLACED_VIRIDITE = placed("ore_viridite");

    public static final ResourceKey<ConfiguredFeature<?, ?>> VIRIDITE_EXTRA = configured("ore_viridite_extra");
    public static final ResourceKey<PlacedFeature> PLACED_VIRIDITE_EXTRA = placed("ore_viridite_extra");

    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_OAK = configured("white_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_OAK_LEAF_LITTER = configured("white_oak_leaf_litter");
    public static final ResourceKey<PlacedFeature> PLACED_WHITE_OAK = placed("white_oak");
    public static final ResourceKey<PlacedFeature> PLACED_WHITE_OAK_RARE = placed("white_oak_rare");
    public static final ResourceKey<PlacedFeature> WHITE_OAK_CHECKED = placed("white_oak_checked");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_WHITE_OAK = configured("fallen_white_oak");
    public static final ResourceKey<PlacedFeature> PLACED_FALLEN_WHITE_OAK = placed("fallen_white_oak");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LEGACY_OAK = configured("legacy_oak");
    public static final ResourceKey<PlacedFeature> LEGACY_OAK_CHECKED = placed("legacy_oak_checked");

    public static final ResourceKey<ConfiguredFeature<?, ?>> RAINBOW_ROSE = configured("rainbow_rose");
    public static final ResourceKey<PlacedFeature> PLACED_RAINBOW_ROSE = placed("rainbow_rose");

    public BlockusWorldgenProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    public static TreeConfiguration.TreeConfigurationBuilder createWhiteOak(BlockStateProvider belowTrunkProvider) {
        return new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(BlockusBlocks.WHITE_OAK_LOG), new StraightTrunkPlacer(7, 1, 0), BlockStateProvider.simple(BlockusBlocks.WHITE_OAK_LEAVES), new WhiteOakFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(6), 0.33F, 0.25F, 0.25F, 0.50F), new TwoLayersFeatureSize(1, 0, 1), belowTrunkProvider).ignoreVines();
    }

    public static TreeConfiguration.TreeConfigurationBuilder createLegacyOak(BlockStateProvider belowTrunkProvider) {
        return new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(BlockusBlocks.LEGACY_LOG), new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.simple(BlockusBlocks.LEGACY_LEAVES), new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3), new TwoLayersFeatureSize(1, 0, 1), belowTrunkProvider).decorators(ImmutableList.of(new AlterGroundDecorator(RuleBasedStateProvider.ifTrueThenProvide(BlockPredicate.matchesTag(BlockTags.SUBSTRATE_OVERWORLD), BlockusBlocks.LEGACY_GRASS_BLOCK))));
    }

    public static FallenTreeConfiguration.FallenTreeConfigurationBuilder createFallenTrees(Block log, int minLength, int maxLength) {
        return (new FallenTreeConfiguration.FallenTreeConfigurationBuilder(BlockStateProvider.simple(log), UniformInt.of(minLength, maxLength))).logDecorators(ImmutableList.of(new AttachedToLogsDecorator(0.1F, new WeightedStateProvider(WeightedList.<BlockState>builder().add(Blocks.RED_MUSHROOM.defaultBlockState(), 2).add(Blocks.BROWN_MUSHROOM.defaultBlockState(), 1)), List.of(Direction.UP))));
    }

    @Override
    protected void configure(HolderLookup.Provider registries, FabricDynamicRegistryProvider.Entries entries) {
        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), LIMESTONE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_LIMESTONE_UPPER);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_LIMESTONE_LOWER);

        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), MARBLE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_MARBLE);

        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), BLUESTONE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_BLUESTONE);

        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), VIRIDITE);
        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), VIRIDITE_EXTRA);

        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_VIRIDITE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_VIRIDITE_EXTRA);

        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), WHITE_OAK);
        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), WHITE_OAK_LEAF_LITTER);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_WHITE_OAK);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_WHITE_OAK_RARE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), WHITE_OAK_CHECKED);
        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), FALLEN_WHITE_OAK);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_FALLEN_WHITE_OAK);

        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), LEGACY_OAK);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), LEGACY_OAK_CHECKED);

        entries.add(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE), RAINBOW_ROSE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_RAINBOW_ROSE);
    }

    public static void bootstrapConfiguredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest naturalStone = new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD);
        RuleTest naturalDeepslate = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        BlockStateProvider belowTrunkProvider = TreeConfiguration.defaultPlaceBelowTreeTrunkProvider(context.lookup(Registries.BIOME));
        FeatureUtils.register(context, LIMESTONE, Feature.ORE, new OreConfiguration(naturalStone, BlockusBlocks.LIMESTONE.block().defaultBlockState(), 64));
        FeatureUtils.register(context, MARBLE, Feature.ORE, new OreConfiguration(naturalStone, BlockusBlocks.MARBLE.block().defaultBlockState(), 64));
        FeatureUtils.register(context, BLUESTONE, Feature.ORE, new OreConfiguration(naturalStone, BlockusBlocks.BLUESTONE.block().defaultBlockState(), 64));
        FeatureUtils.register(context, VIRIDITE, Feature.ORE, new OreConfiguration(naturalDeepslate, BlockusBlocks.VIRIDITE.block().defaultBlockState(), 33));
        FeatureUtils.register(context, VIRIDITE_EXTRA, Feature.ORE, new OreConfiguration(naturalDeepslate, BlockusBlocks.VIRIDITE.block().defaultBlockState(), 42));

        PlaceOnGroundDecorator placeOnGroundTreeDecorator = new PlaceOnGroundDecorator(96, 4, 2, new WeightedStateProvider(VegetationFeatures.leafLitterPatchBuilder(1, 3)));
        PlaceOnGroundDecorator placeOnGroundTreeDecorator2 = new PlaceOnGroundDecorator(150, 2, 2, new WeightedStateProvider(VegetationFeatures.leafLitterPatchBuilder(1, 4)));
        FeatureUtils.register(context, WHITE_OAK, Feature.TREE, createWhiteOak(belowTrunkProvider).build());
        FeatureUtils.register(context, WHITE_OAK_LEAF_LITTER, Feature.TREE, createWhiteOak(belowTrunkProvider).decorators(ImmutableList.of(placeOnGroundTreeDecorator, placeOnGroundTreeDecorator2)).build());
        FeatureUtils.register(context, FALLEN_WHITE_OAK, Feature.FALLEN_TREE, createFallenTrees(BlockusBlocks.WHITE_OAK_LOG, 4, 9).build());

        FeatureUtils.register(context, LEGACY_OAK, Feature.TREE, createLegacyOak(belowTrunkProvider).build());
        FeatureUtils.register(context, RAINBOW_ROSE, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(BlockusBlocks.RAINBOW_ROSE)));
    }

    public static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        // limestone
        Holder<ConfiguredFeature<?, ?>> limestone = configuredFeatures.getOrThrow(LIMESTONE);
        PlacementUtils.register(context, PLACED_LIMESTONE_UPPER, limestone, rareOrePlacement(6, HeightRangePlacement.uniform(VerticalAnchor.absolute(64), VerticalAnchor.absolute(128))));
        PlacementUtils.register(context, PLACED_LIMESTONE_LOWER, limestone, commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(64))));

        // limestone
        PlacementUtils.register(context, PLACED_MARBLE, configuredFeatures.getOrThrow(MARBLE), commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(64))));

        // bluestone
        PlacementUtils.register(context, PLACED_BLUESTONE, configuredFeatures.getOrThrow(BLUESTONE), commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(0))));

        // viridite
        PlacementUtils.register(context, PLACED_VIRIDITE, configuredFeatures.getOrThrow(VIRIDITE), commonOrePlacement(1, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(-16))));
        PlacementUtils.register(context, PLACED_VIRIDITE_EXTRA, configuredFeatures.getOrThrow(VIRIDITE_EXTRA), commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(-16))));

        // white oak
        Holder<ConfiguredFeature<?, ?>> whiteOakLeafLitter = configuredFeatures.getOrThrow(WHITE_OAK_LEAF_LITTER);
        PlacementUtils.register(context, PLACED_WHITE_OAK, whiteOakLeafLitter, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.04F, 1), BlockusBlocks.WHITE_OAK_SAPLING));
        PlacementUtils.register(context, PLACED_WHITE_OAK_RARE, whiteOakLeafLitter, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.0125F, 1), BlockusBlocks.WHITE_OAK_SAPLING));
        PlacementUtils.register(context, WHITE_OAK_CHECKED, configuredFeatures.getOrThrow(WHITE_OAK), PlacementUtils.filteredByBlockSurvival(BlockusBlocks.WHITE_OAK_SAPLING));
        PlacementUtils.register(context, PLACED_FALLEN_WHITE_OAK, configuredFeatures.getOrThrow(FALLEN_WHITE_OAK), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.0125F, 1), BlockusBlocks.WHITE_OAK_SAPLING));

        // legacy oak
        PlacementUtils.register(context, LEGACY_OAK_CHECKED, configuredFeatures.getOrThrow(LEGACY_OAK), PlacementUtils.filteredByBlockSurvival(BlockusBlocks.LEGACY_SAPLING));

        // rainbow rose
        PlacementUtils.register(context, PLACED_RAINBOW_ROSE, configuredFeatures.getOrThrow(RAINBOW_ROSE), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome(), CountPlacement.of(12), RandomOffsetPlacement.ofTriangle(7, 2), BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE));
    }

    private static List<PlacementModifier> orePlacement(final PlacementModifier frequencyModifier, final PlacementModifier heightRange) {
        return List.of(frequencyModifier, InSquarePlacement.spread(), heightRange, BiomeFilter.biome());
    }

    private static List<PlacementModifier> commonOrePlacement(final int count, final PlacementModifier heightRange) {
        return orePlacement(CountPlacement.of(count), heightRange);
    }

    private static List<PlacementModifier> rareOrePlacement(final int rarity, final PlacementModifier heightRange) {
        return orePlacement(RarityFilter.onAverageOnceEvery(rarity), heightRange);
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> configured(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Blockus.id(name));
    }

    public static ResourceKey<PlacedFeature> placed(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Blockus.id(name));
    }

    @Override
    public String getName() {
        return "Blockus World Gen";
    }
}
