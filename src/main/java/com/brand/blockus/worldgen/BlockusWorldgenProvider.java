package com.brand.blockus.worldgen;

import com.brand.blockus.Blockus;
import com.brand.blockus.registry.content.BlockusBlocks;
import com.brand.blockus.worldgen.foliage.WhiteOakFoliagePlacer;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BlockStateProviders;
import net.minecraft.data.worldgen.BootstrapContext;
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
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AlterGroundDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLogsDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class BlockusWorldgenProvider extends FabricDynamicRegistryProvider {

    public static final ResourceKey<BlockStateProvider> LEGACY_GRASS_BENEATH_TREE = ResourceKey.create(Registries.BLOCK_STATE_PROVIDER, Blockus.id("legacy_grass_beneath_tree"));

    public static final ResourceKey<Feature> LIMESTONE = configured("ore_limestone");
    public static final ResourceKey<PlacedFeature> PLACED_LIMESTONE_UPPER = placed("ore_limestone_upper");
    public static final ResourceKey<PlacedFeature> PLACED_LIMESTONE_LOWER = placed("ore_limestone_lower");
    public static final ResourceKey<Feature> ICE_CAVE_LIMESTONE = configured("ice_cave_ore_limestone");
    public static final ResourceKey<PlacedFeature> PLACED_ICE_CAVE_LIMESTONE_UPPER = placed("ice_cave_ore_limestone_upper");
    public static final ResourceKey<PlacedFeature> PLACED_ICE_CAVE_LIMESTONE_LOWER = placed("ice_cave_ore_limestone_lower");

    public static final ResourceKey<Feature> MARBLE = configured("ore_marble");
    public static final ResourceKey<PlacedFeature> PLACED_MARBLE = placed("ore_marble");

    public static final ResourceKey<Feature> BLUESTONE = configured("ore_bluestone");
    public static final ResourceKey<PlacedFeature> PLACED_BLUESTONE = placed("ore_bluestone");
    public static final ResourceKey<Feature> ICE_CAVE_BLUESTONE = configured("ice_cave_ore_bluestone");
    public static final ResourceKey<PlacedFeature> PLACED_ICE_CAVE_BLUESTONE = placed("ice_cave_ore_bluestone");

    public static final ResourceKey<Feature> VIRIDITE = configured("ore_viridite");
    public static final ResourceKey<PlacedFeature> PLACED_VIRIDITE = placed("ore_viridite");

    public static final ResourceKey<Feature> VIRIDITE_EXTRA = configured("ore_viridite_extra");
    public static final ResourceKey<PlacedFeature> PLACED_VIRIDITE_EXTRA = placed("ore_viridite_extra");

    public static final ResourceKey<Feature> WHITE_OAK = configured("white_oak");
    public static final ResourceKey<PlacedFeature> PLACED_WHITE_OAK = placed("white_oak");
    public static final ResourceKey<PlacedFeature> PLACED_WHITE_OAK_RARE = placed("white_oak_rare");
    public static final ResourceKey<PlacedFeature> WHITE_OAK_CHECKED = placed("white_oak_checked");
    public static final ResourceKey<Feature> FALLEN_WHITE_OAK = configured("fallen_white_oak");
    public static final ResourceKey<PlacedFeature> PLACED_FALLEN_WHITE_OAK = placed("fallen_white_oak");

    public static final ResourceKey<Feature> LEGACY_OAK = configured("legacy_oak");
    public static final ResourceKey<PlacedFeature> LEGACY_OAK_CHECKED = placed("legacy_oak_checked");

    public static final ResourceKey<Feature> RAINBOW_ROSE = configured("rainbow_rose");
    public static final ResourceKey<PlacedFeature> PLACED_RAINBOW_ROSE = placed("rainbow_rose");

    public BlockusWorldgenProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    public static TreeFeature.Builder createWhiteOak(Holder<BlockStateProvider> belowTrunkProvider) {
        return new TreeFeature.Builder(BlockStateProvider.of(BlockusBlocks.WHITE_OAK_LOG), new StraightTrunkPlacer(7, 1, 0), BlockStateProvider.of(BlockusBlocks.WHITE_OAK_LEAVES), new WhiteOakFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(6), 0.33F, 0.25F, 0.25F, 0.50F), new TwoLayersFeatureSize(1, 0, 1), belowTrunkProvider).ignoreVines();
    }

    public static TreeFeature.Builder createLegacyOak(Holder<BlockStateProvider> belowTrunkProvider, Holder<BlockStateProvider> legacyGrass) {
        return new TreeFeature.Builder(BlockStateProvider.of(BlockusBlocks.LEGACY_LOG), new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.of(BlockusBlocks.LEGACY_LEAVES), new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3), new TwoLayersFeatureSize(1, 0, 1), belowTrunkProvider).decorators(List.of(new AlterGroundDecorator(legacyGrass)));
    }

    public static FallenTreeFeature.Builder createFallenTrees(Block logBlock, int minLength, int maxLength) {
        return FallenTreeFeature.builder(BlockStateProvider.of(logBlock), UniformInt.of(minLength, maxLength)).logDecorator(new AttachedToLogsDecorator(0.1F, Holder.direct(new WeightedStateProvider(WeightedList.<BlockState>builder().add(Blocks.RED_MUSHROOM.defaultBlockState(), 2).add(Blocks.BROWN_MUSHROOM.defaultBlockState(), 1))), List.of(Direction.UP)));
    }

    @Override
    protected void configure(HolderLookup.Provider registries, FabricDynamicRegistryProvider.Entries entries) {
        entries.add(registries.lookupOrThrow(Registries.FEATURE), LIMESTONE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_LIMESTONE_UPPER);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_LIMESTONE_LOWER);
        entries.add(registries.lookupOrThrow(Registries.FEATURE), ICE_CAVE_LIMESTONE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_ICE_CAVE_LIMESTONE_UPPER);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_ICE_CAVE_LIMESTONE_LOWER);

        entries.add(registries.lookupOrThrow(Registries.FEATURE), MARBLE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_MARBLE);

        entries.add(registries.lookupOrThrow(Registries.FEATURE), BLUESTONE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_BLUESTONE);
        entries.add(registries.lookupOrThrow(Registries.FEATURE), ICE_CAVE_BLUESTONE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_ICE_CAVE_BLUESTONE);

        entries.add(registries.lookupOrThrow(Registries.FEATURE), VIRIDITE);
        entries.add(registries.lookupOrThrow(Registries.FEATURE), VIRIDITE_EXTRA);

        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_VIRIDITE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_VIRIDITE_EXTRA);

        entries.add(registries.lookupOrThrow(Registries.FEATURE), WHITE_OAK);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_WHITE_OAK);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_WHITE_OAK_RARE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), WHITE_OAK_CHECKED);
        entries.add(registries.lookupOrThrow(Registries.FEATURE), FALLEN_WHITE_OAK);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_FALLEN_WHITE_OAK);

        entries.add(registries.lookupOrThrow(Registries.FEATURE), LEGACY_OAK);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), LEGACY_OAK_CHECKED);

        entries.add(registries.lookupOrThrow(Registries.FEATURE), RAINBOW_ROSE);
        entries.add(registries.lookupOrThrow(Registries.PLACED_FEATURE), PLACED_RAINBOW_ROSE);

        entries.add(registries.lookupOrThrow(Registries.BLOCK_STATE_PROVIDER), LEGACY_GRASS_BENEATH_TREE);
    }

    public static void bootstrapBlockStateProvider(BootstrapContext<BlockStateProvider> context) {
        context.register(LEGACY_GRASS_BENEATH_TREE, RuleBasedStateProvider.ifTrueThenProvide(BlockPredicate.matchesTag(BlockTags.SUBSTRATE_OVERWORLD), BlockusBlocks.LEGACY_GRASS_BLOCK));
    }

    public static void bootstrapFeatures(BootstrapContext<Feature> context) {
        RuleTest naturalStone = new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD);
        RuleTest naturalStoneOrIce = RuleTest.anyOf(naturalStone, new TagMatchTest(BlockTags.ICE_CAVE_ORE_REPLACEABLES));
        RuleTest naturalDeepslate = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);
        Holder<BlockStateProvider> belowTrunkProvider = blockStateProviders.getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE);

        context.register(LIMESTONE, new OreFeature(naturalStone, BlockusBlocks.LIMESTONE.block().defaultBlockState(), 64));
        context.register(ICE_CAVE_LIMESTONE, new OreFeature(naturalStoneOrIce, BlockusBlocks.LIMESTONE.block().defaultBlockState(), 33));

        context.register(MARBLE, new OreFeature(naturalStone, BlockusBlocks.MARBLE.block().defaultBlockState(), 64));
        context.register(BLUESTONE, new OreFeature(naturalStone, BlockusBlocks.BLUESTONE.block().defaultBlockState(), 64));
        context.register(ICE_CAVE_BLUESTONE, new OreFeature(naturalStoneOrIce, BlockusBlocks.BLUESTONE.block().defaultBlockState(), 64));

        context.register(VIRIDITE, new OreFeature(naturalDeepslate, BlockusBlocks.VIRIDITE.block().defaultBlockState(), 33));
        context.register(VIRIDITE_EXTRA, new OreFeature(naturalDeepslate, BlockusBlocks.VIRIDITE.block().defaultBlockState(), 42));

        context.register(WHITE_OAK, createWhiteOak(belowTrunkProvider).build());
        context.register(FALLEN_WHITE_OAK, createFallenTrees(BlockusBlocks.WHITE_OAK_LOG, 4, 9).build());
        context.register(LEGACY_OAK, createLegacyOak(belowTrunkProvider, blockStateProviders.getOrThrow(LEGACY_GRASS_BENEATH_TREE)).build());
        context.register(RAINBOW_ROSE, new SimpleBlockFeature(BlockStateProvider.of(BlockusBlocks.RAINBOW_ROSE)));
    }

    public static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<Feature> configuredFeatures = context.lookup(Registries.FEATURE);

        // limestone
        Holder<Feature> limestone = configuredFeatures.getOrThrow(LIMESTONE);
        Holder<Feature> iceCaveLimestone = configuredFeatures.getOrThrow(ICE_CAVE_LIMESTONE);
        List<PlacementModifier> depositUpperModifiers = rareOrePlacement(6, HeightRangePlacement.uniform(VerticalAnchor.absolute(64), VerticalAnchor.absolute(128)));
        List<PlacementModifier> depositLowerModifiers = commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(60)));

        PlacementUtils.register(context, PLACED_LIMESTONE_UPPER, limestone, depositUpperModifiers);
        PlacementUtils.register(context, PLACED_ICE_CAVE_LIMESTONE_UPPER, iceCaveLimestone, depositUpperModifiers);
        PlacementUtils.register(context, PLACED_LIMESTONE_LOWER, limestone, depositLowerModifiers);
        PlacementUtils.register(context, PLACED_ICE_CAVE_LIMESTONE_LOWER, iceCaveLimestone, depositLowerModifiers);

        // marble
        PlacementUtils.register(context, PLACED_MARBLE, configuredFeatures.getOrThrow(MARBLE), commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(64))));

        // bluestone
        List<PlacementModifier> oreBluestoneModifiers = commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(0)));
        PlacementUtils.register(context, PLACED_BLUESTONE, configuredFeatures.getOrThrow(BLUESTONE), oreBluestoneModifiers);
        PlacementUtils.register(context, PLACED_ICE_CAVE_BLUESTONE, configuredFeatures.getOrThrow(ICE_CAVE_BLUESTONE), oreBluestoneModifiers);

        // viridite
        PlacementUtils.register(context, PLACED_VIRIDITE, configuredFeatures.getOrThrow(VIRIDITE), commonOrePlacement(1, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(-16))));
        PlacementUtils.register(context, PLACED_VIRIDITE_EXTRA, configuredFeatures.getOrThrow(VIRIDITE_EXTRA), commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(-16))));

        // white oak
        Holder<Feature> whiteOak = configuredFeatures.getOrThrow(WHITE_OAK);
        PlacementUtils.register(context, PLACED_WHITE_OAK, whiteOak, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.04F, 1), BlockusBlocks.WHITE_OAK_SAPLING));
        PlacementUtils.register(context, PLACED_WHITE_OAK_RARE, whiteOak, VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.01F, 1), BlockusBlocks.WHITE_OAK_SAPLING));
        PlacementUtils.register(context, WHITE_OAK_CHECKED, whiteOak, PlacementUtils.filteredByBlockSurvival(BlockusBlocks.WHITE_OAK_SAPLING));
        PlacementUtils.register(context, PLACED_FALLEN_WHITE_OAK, configuredFeatures.getOrThrow(FALLEN_WHITE_OAK), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.01F, 1), BlockusBlocks.WHITE_OAK_SAPLING));

        // legacy oak
        PlacementUtils.register(context, LEGACY_OAK_CHECKED, configuredFeatures.getOrThrow(LEGACY_OAK), PlacementUtils.filteredByBlockSurvival(BlockusBlocks.LEGACY_SAPLING));

        // rainbow rose
        PlacementUtils.register(context, PLACED_RAINBOW_ROSE, configuredFeatures.getOrThrow(RAINBOW_ROSE), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome(), CountPlacement.of(12), OffsetPlacement.ofTriangle(7, 2), BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE));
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

    public static ResourceKey<Feature> configured(String name) {
        return ResourceKey.create(Registries.FEATURE, Blockus.id(name));
    }

    public static ResourceKey<PlacedFeature> placed(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Blockus.id(name));
    }

    @Override
    public String getName() {
        return "Blockus World Gen";
    }
}
