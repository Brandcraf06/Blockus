package com.brand.blockus.registry.content;

import com.brand.blockus.Blockus;
import com.brand.blockus.blocks.base.*;
import com.brand.blockus.blocks.base.amethyst.AmethystLampBlock;
import com.brand.blockus.blocks.base.amethyst.AmethystPillarBlock;
import com.brand.blockus.blocks.base.asphalt.RainbowAsphalt;
import com.brand.blockus.blocks.base.redstone.FallingRedstoneBlock;
import com.brand.blockus.blocks.base.redstone.RedstoneLantern;
import com.brand.blockus.blocks.base.redstone.RedstonePumpkinBlock;
import com.brand.blockus.blocks.generator.BlockusTreeGrower;
import com.brand.blockus.registry.content.bundles.*;
import com.brand.blockus.utils.blocks.ColorBlockItemCollection;
import com.brand.blockus.utils.blocks.CopperBlockItemCollection;
import com.brand.blockus.utils.helper.BlockBuilder;
import com.brand.blockus.utils.helper.BlockFactory;
import com.brand.blockus.utils.helper.WoodMaps;
import com.brand.blockus.utils.references.BlockusIds;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Optional;
import java.util.function.UnaryOperator;

public class BlockusBlocks extends BlockFactory {

    // Stone
    public static final BSSWBundle COBBLESTONE_BRICKS = BSSWBundle.of("cobblestone_bricks", Blocks.COBBLESTONE).register();
    public static final BSSWBundle MOSSY_COBBLESTONE_BRICKS = BSSWBundle.of("mossy_cobblestone_bricks", Blocks.MOSSY_COBBLESTONE).register();
    public static final Block CHISELED_STONE = registerCopy("chiseled_stone", Blocks.STONE);
    public static final BSSWBundle STONE_TILES = BSSWBundle.of("stone_tiles", Blocks.STONE_BRICKS).register();
    public static final Block STONE_BRICK_PILLAR = pillar(Blocks.STONE_BRICKS);
    public static final Block HERRINGBONE_STONE_BRICKS = registerCopy("herringbone_stone_bricks", Blocks.STONE_BRICKS);
    public static final Block STONE_CIRCULAR_PAVING = registerCopy("stone_circular_paving", OrientableBlockBase::new, Blocks.STONE_BRICKS);
    public static final Block STONE_DOOR = stoneDoor("stone_door", 1.5f, 20.0f, BlockSoundSets.STONE, MapColor.STONE, BlockSetType.STONE);
    public static final Block STONE_TRAPDOOR = stoneTrapdoor("stone_trapdoor", 1.5f, 20.0f, BlockSoundSets.STONE, MapColor.STONE, BlockSetType.STONE);
    public static final Block SMOOTH_STONE_STAIRS = stairs(Blocks.SMOOTH_STONE);
    public static final Block STURDY_STONE = pistonProof("sturdy_stone", Blocks.COBBLESTONE);

    // Andesite
    public static final BSSWBundle ANDESITE_BRICKS = BSSWBundle.of("andesite_bricks", Blocks.POLISHED_ANDESITE).register();
    public static final Block CRACKED_ANDESITE_BRICKS = registerCopy("cracked_andesite_bricks", BlockusBlocks.ANDESITE_BRICKS.block());
    public static final Block CHISELED_ANDESITE_BRICKS = registerCopy("chiseled_andesite_bricks", BlockusBlocks.ANDESITE_BRICKS.block());
    public static final Block POLISHED_ANDESITE_PILLAR = pillar(Blocks.POLISHED_ANDESITE);
    public static final Block HERRINGBONE_ANDESITE_BRICKS = registerCopy("herringbone_andesite_bricks", BlockusBlocks.ANDESITE_BRICKS.block());
    public static final Block ANDESITE_CIRCULAR_PAVING = registerCopy("andesite_circular_paving", OrientableBlockBase::new, BlockusBlocks.ANDESITE_BRICKS.block());

    // Diorite
    public static final BSSWBundle DIORITE_BRICKS = BSSWBundle.of("diorite_bricks", Blocks.POLISHED_DIORITE).register();
    public static final Block CRACKED_DIORITE_BRICKS = registerCopy("cracked_diorite_bricks", BlockusBlocks.DIORITE_BRICKS.block());
    public static final Block CHISELED_DIORITE_BRICKS = registerCopy("chiseled_diorite_bricks", BlockusBlocks.DIORITE_BRICKS.block());
    public static final Block POLISHED_DIORITE_PILLAR = pillar(Blocks.POLISHED_DIORITE);
    public static final Block HERRINGBONE_DIORITE_BRICKS = registerCopy("herringbone_diorite_bricks", BlockusBlocks.DIORITE_BRICKS.block());
    public static final Block DIORITE_CIRCULAR_PAVING = registerCopy("diorite_circular_paving", OrientableBlockBase::new, BlockusBlocks.DIORITE_BRICKS.block());

    // Granite
    public static final BSSWBundle GRANITE_BRICKS = BSSWBundle.of("granite_bricks", Blocks.POLISHED_GRANITE).register();
    public static final Block CRACKED_GRANITE_BRICKS = registerCopy("cracked_granite_bricks", BlockusBlocks.GRANITE_BRICKS.block());
    public static final Block CHISELED_GRANITE_BRICKS = registerCopy("chiseled_granite_bricks", BlockusBlocks.GRANITE_BRICKS.block());
    public static final Block POLISHED_GRANITE_PILLAR = pillar(Blocks.POLISHED_GRANITE);
    public static final Block HERRINGBONE_GRANITE_BRICKS = registerCopy("herringbone_granite_bricks", BlockusBlocks.GRANITE_BRICKS.block());
    public static final Block GRANITE_CIRCULAR_PAVING = registerCopy("granite_circular_paving", OrientableBlockBase::new, BlockusBlocks.GRANITE_BRICKS.block());

    // Mud
    public static final Block CHISELED_MUD_BRICKS = registerCopy("chiseled_mud_bricks", Blocks.MUD_BRICKS);
    public static final Block MUD_BRICK_PILLAR = pillar(Blocks.MUD_BRICKS);

    // Dripstone
    public static final BSSWBundle POLISHED_DRIPSTONE = BSSWBundle.of("polished_dripstone", Blocks.DRIPSTONE_BLOCK).register();
    public static final BSSWBundle DRIPSTONE_BRICKS = BSSWBundle.of("dripstone_bricks", BlockusBlocks.POLISHED_DRIPSTONE.block()).register();
    public static final BSSWBundle MOSSY_DRIPSTONE_BRICKS = BSSWBundle.of("mossy_dripstone_bricks", BlockusBlocks.DRIPSTONE_BRICKS.block()).register();
    public static final Block CRACKED_DRIPSTONE_BRICKS = registerCopy("cracked_dripstone_bricks", BlockusBlocks.DRIPSTONE_BRICKS.block());
    public static final Block CHISELED_DRIPSTONE = registerCopy("chiseled_dripstone", BlockusBlocks.DRIPSTONE_BRICKS.block());
    public static final Block DRIPSTONE_PILLAR = pillar("dripstone", BlockusBlocks.DRIPSTONE_BRICKS.block());

    // Sulfur
    public static final BSSWBundle SULFUR_TILES = BSSWBundle.of("sulfur_tiles", Blocks.SULFUR_BRICKS).register();
    public static final Block HERRINGBONE_SULFUR_BRICKS = registerCopy("herringbone_sulfur_bricks", Blocks.SULFUR_BRICKS);
    public static final Block SULFUR_CIRCULAR_PAVING = registerCopy("sulfur_circular_paving", OrientableBlockBase::new, Blocks.SULFUR_BRICKS);
    public static final Block SULFUR_PILLAR = pillar("sulfur", Blocks.SULFUR_BRICKS);

    // Cinnabar
    public static final BSSWBundle CINNABAR_TILES = BSSWBundle.of("cinnabar_tiles", Blocks.CINNABAR_BRICKS).register();
    public static final Block HERRINGBONE_CINNABAR_BRICKS = registerCopy("herringbone_cinnabar_bricks", Blocks.CINNABAR_BRICKS);
    public static final Block CINNABAR_CIRCULAR_PAVING = registerCopy("cinnabar_circular_paving", OrientableBlockBase::new, Blocks.CINNABAR_BRICKS);
    public static final Block CINNABAR_PILLAR = pillar("cinnabar", Blocks.CINNABAR_BRICKS);

    // Calcite
    public static final BSSWBundle POLISHED_CALCITE_TILES = BSSWBundle.of("polished_calcite_tiles", Blocks.POLISHED_CALCITE_BRICKS).register();
    public static final Block CHISELED_POLISHED_CALCITE = registerCopy("chiseled_polished_calcite", Blocks.POLISHED_CALCITE_BRICKS);
    public static final Block POLISHED_CALCITE_PILLAR = pillar("polished_calcite", Blocks.POLISHED_CALCITE_BRICKS);
    public static final Block HERRINGBONE_POLISHED_CALCITE_BRICKS = registerCopy("herringbone_polished_calcite_bricks", Blocks.POLISHED_CALCITE_BRICKS);
    public static final Block POLISHED_CALCITE_CIRCULAR_PAVING = registerCopy("polished_calcite_circular_paving", OrientableBlockBase::new, Blocks.POLISHED_CALCITE_BRICKS);

    // Tuff
    public static final BSSWBundle MOSSY_TUFF_BRICKS = BSSWBundle.of("mossy_tuff_bricks", Blocks.TUFF_BRICKS).register();
    public static final BSSWBundle TUFF_TILES = BSSWBundle.of("tuff_tiles", Blocks.TUFF_BRICKS).register();
    public static final Block CRACKED_TUFF_BRICKS = registerCopy("cracked_tuff_bricks", Blocks.TUFF_BRICKS);
    public static final Block CARVED_TUFF_BRICKS = registerCopy("carved_tuff_bricks", Blocks.TUFF_BRICKS);
    public static final Block HERRINGBONE_TUFF_BRICKS = registerCopy("herringbone_tuff_bricks", Blocks.TUFF_BRICKS);
    public static final Block TUFF_CIRCULAR_PAVING = registerCopy("tuff_circular_paving", OrientableBlockBase::new, Blocks.TUFF_BRICKS);
    public static final Block TUFF_PILLAR = pillar("tuff", Blocks.TUFF_BRICKS);

    // Deepslate
    public static final BSSWBundle MOSSY_COBBLED_DEEPSLATE = BSSWBundle.of("mossy_cobbled_deepslate", Blocks.COBBLED_DEEPSLATE).register();
    public static final BSSWBundle COBBLED_DEEPSLATE_BRICKS = BSSWBundle.of("cobbled_deepslate_bricks", Blocks.COBBLED_DEEPSLATE).register();
    public static final BSSWBundle MOSSY_COBBLED_DEEPSLATE_BRICKS = BSSWBundle.of("mossy_cobbled_deepslate_bricks", MOSSY_COBBLED_DEEPSLATE.block()).register();
    public static final BSSWBundle MOSSY_DEEPSLATE_BRICKS = BSSWBundle.of("mossy_deepslate_bricks", Blocks.DEEPSLATE_BRICKS).register();
    public static final Block DEEPSLATE_PILLAR = pillar("deepslate", Blocks.POLISHED_DEEPSLATE);
    public static final Block HERRINGBONE_DEEPSLATE_BRICKS = registerCopy("herringbone_deepslate_bricks", Blocks.DEEPSLATE_BRICKS);
    public static final Block DEEPSLATE_CIRCULAR_PAVING = registerCopy("deepslate_circular_paving", OrientableBlockBase::new, Blocks.DEEPSLATE_BRICKS);
    public static final Block STURDY_DEEPSLATE = pistonProof("sturdy_deepslate", Blocks.COBBLED_DEEPSLATE);

    // Sculk
    public static final BSSWBundle POLISHED_SCULK = BSSWBundle.of("polished_sculk", Blocks.POLISHED_DEEPSLATE, MapColor.COLOR_CYAN).register();
    public static final BSSWBundle SCULK_BRICKS = BSSWBundle.of("sculk_bricks", BlockusBlocks.POLISHED_SCULK.block()).register();
    public static final Block CHISELED_SCULK_BRICKS = registerCopy("chiseled_sculk_bricks", BlockusBlocks.SCULK_BRICKS.block());
    public static final Block SCULK_PILLAR = pillar("sculk", BlockusBlocks.SCULK_BRICKS.block());

    // Amethyst
    public static final BSSWBundle POLISHED_AMETHYST = BSSWBundle.of("polished_amethyst", Blocks.AMETHYST_BLOCK).register();
    public static final BSSWBundle AMETHYST_BRICKS = BSSWBundle.of("amethyst_bricks", POLISHED_AMETHYST.block()).register();
    public static final Block CHISELED_AMETHYST = registerCopy("chiseled_amethyst", AmethystBlock::new, AMETHYST_BRICKS.block());
    public static final Block AMETHYST_PILLAR = registerCopy("amethyst_pillar", AmethystPillarBlock::new, AMETHYST_BRICKS.block());

    // Blackstone
    public static final BSSWBundle POLISHED_BLACKSTONE_TILES = BSSWBundle.of("polished_blackstone_tiles", Blocks.POLISHED_BLACKSTONE_BRICKS).register();
    public static final BSSWBundle CRIMSON_WARTY_BLACKSTONE_BRICKS = BSSWBundle.of("crimson_warty_blackstone_bricks", Blocks.POLISHED_BLACKSTONE).register();
    public static final BSSWBundle WARPED_WARTY_BLACKSTONE_BRICKS = BSSWBundle.of("warped_warty_blackstone_bricks", Blocks.POLISHED_BLACKSTONE).register();
    public static final Block POLISHED_BLACKSTONE_PILLAR = pillar(Blocks.POLISHED_BLACKSTONE);
    public static final Block HERRINGBONE_POLISHED_BLACKSTONE_BRICKS = registerCopy("herringbone_polished_blackstone_bricks", Blocks.POLISHED_BLACKSTONE);
    public static final Block POLISHED_BLACKSTONE_CIRCULAR_PAVING = registerCopy("polished_blackstone_circular_paving", OrientableBlockBase::new, Blocks.POLISHED_BLACKSTONE);
    public static final Block GOLD_DECORATED_POLISHED_BLACKSTONE = registerCopy("gold_decorated_polished_blackstone", Blocks.POLISHED_BLACKSTONE);
    public static final Block BLACKSTONE_DOOR = stoneDoor("blackstone_door", 1.5f, 6.0f, BlockSoundSets.STONE, MapColor.COLOR_BLACK, BlockSetType.STONE);
    public static final Block BLACKSTONE_TRAPDOOR = stoneTrapdoor("blackstone_trapdoor", 1.5f, 6.0f, BlockSoundSets.STONE, MapColor.COLOR_BLACK, BlockSetType.STONE);
    public static final Block STURDY_BLACKSTONE = pistonProof("sturdy_blackstone", Blocks.BLACKSTONE);

    // Basalt
    public static final BSSWBundle ROUGH_BASALT = BSSWBundle.of("rough_basalt", Blocks.BASALT).includeWall(false).register();
    public static final BSSWBundle POLISHED_BASALT_BRICKS = BSSWBundle.of("polished_basalt_bricks", Blocks.POLISHED_BASALT).register();
    public static final Block CRACKED_POLISHED_BASALT_BRICKS = registerCopy("cracked_polished_basalt_bricks", BlockusBlocks.POLISHED_BASALT_BRICKS.block());
    public static final Block CHISELED_POLISHED_BASALT = registerCopy("chiseled_polished_basalt", BlockusBlocks.POLISHED_BASALT_BRICKS.block());
    public static final Block POLISHED_BASALT_PILLAR = pillar("polished_basalt", BlockusBlocks.POLISHED_BASALT_BRICKS.block());
    public static final Block HERRINGBONE_POLISHED_BASALT_BRICKS = registerCopy("herringbone_polished_basalt_bricks", BlockusBlocks.POLISHED_BASALT_BRICKS.block());
    public static final Block POLISHED_BASALT_CIRCULAR_PAVING = registerCopy("polished_basalt_circular_paving", OrientableBlockBase::new, BlockusBlocks.POLISHED_BASALT_BRICKS.block());

    // Wart Blocks
    public static final BSSWBundle CRIMSON_WART_BRICKS = BSSWBundle.of("crimson_wart_bricks", Blocks.NETHER_WART_BLOCK, BlockSoundSets.NETHER_BRICKS).register();
    public static final BSSWBundle WARPED_WART_BRICKS = BSSWBundle.of("warped_wart_bricks", Blocks.WARPED_WART_BLOCK, BlockSoundSets.NETHER_BRICKS).register();

    // Limestone
    public static final BSSWBundle LIMESTONE = BSSWBundle.of("limestone", Blocks.STONE, MapColor.WOOD).register();
    public static final BSSWBundle POLISHED_LIMESTONE = BSSWBundle.of("polished_limestone", BlockusBlocks.LIMESTONE.block()).register();
    public static final BSSWBundle LIMESTONE_BRICKS = BSSWBundle.of("limestone_bricks", LIMESTONE.block()).register();
    public static final BSSWBundle SMALL_LIMESTONE_BRICKS = BSSWBundle.of("small_limestone_bricks", LIMESTONE_BRICKS.block()).register();
    public static final BSSWBundle LIMESTONE_TILES = BSSWBundle.of("limestone_tiles", LIMESTONE_BRICKS.block()).register();
    public static final BSSWBundle LIMESTONE_SQUARES = BSSWBundle.of("limestone_squares", BlockusBlocks.LIMESTONE_BRICKS.block()).register();
    public static final Block CHISELED_LIMESTONE = registerCopy("chiseled_limestone", BlockusBlocks.LIMESTONE_BRICKS.block());
    public static final Block CHISELED_LIMESTONE_BRICKS = pillar2("chiseled_limestone_bricks", BlockusBlocks.LIMESTONE_BRICKS.block());
    public static final Block CHISELED_LIMESTONE_PILLAR = pillar(BlockusBlocks.CHISELED_LIMESTONE);
    public static final Block LIMESTONE_CIRCULAR_PAVING = registerCopy("limestone_circular_paving", OrientableBlockBase::new, BlockusBlocks.LIMESTONE_BRICKS.block());
    public static final Block LIMESTONE_LINES = pillar2("limestone_lines", BlockusBlocks.LIMESTONE_BRICKS.block());
    public static final Block LIMESTONE_PILLAR = pillar(BlockusBlocks.LIMESTONE.block());

    // Marble
    public static final BSSWBundle MARBLE = BSSWBundle.of("marble", Blocks.STONE, MapColor.QUARTZ).register();
    public static final BSSWBundle POLISHED_MARBLE = BSSWBundle.of("polished_marble", BlockusBlocks.MARBLE.block()).register();
    public static final BSSWBundle MARBLE_BRICKS = BSSWBundle.of("marble_bricks", MARBLE.block()).register();
    public static final BSSWBundle SMALL_MARBLE_BRICKS = BSSWBundle.of("small_marble_bricks", MARBLE_BRICKS.block()).register();
    public static final BSSWBundle MARBLE_TILES = BSSWBundle.of("marble_tiles", MARBLE_BRICKS.block()).register();
    public static final BSSWBundle MARBLE_SQUARES = BSSWBundle.of("marble_squares", BlockusBlocks.MARBLE_BRICKS.block()).register();
    public static final Block CHISELED_MARBLE = registerCopy("chiseled_marble", BlockusBlocks.MARBLE_BRICKS.block());
    public static final Block CHISELED_MARBLE_BRICKS = pillar2("chiseled_marble_bricks", BlockusBlocks.MARBLE_BRICKS.block());
    public static final Block CHISELED_MARBLE_PILLAR = pillar(BlockusBlocks.CHISELED_MARBLE);
    public static final Block MARBLE_CIRCULAR_PAVING = registerCopy("marble_circular_paving", OrientableBlockBase::new, BlockusBlocks.MARBLE_BRICKS.block());
    public static final Block MARBLE_LINES = pillar2("marble_lines", BlockusBlocks.MARBLE_BRICKS.block());
    public static final Block MARBLE_PILLAR = pillar(BlockusBlocks.MARBLE.block());

    // Bluestone
    public static final BSSWBundle BLUESTONE = BSSWBundle.of("bluestone", Blocks.STONE, MapColor.COLOR_CYAN).register();
    public static final BSSWBundle POLISHED_BLUESTONE = BSSWBundle.of("polished_bluestone", BlockusBlocks.BLUESTONE.block()).register();
    public static final BSSWBundle BLUESTONE_BRICKS = BSSWBundle.of("bluestone_bricks", BLUESTONE.block()).register();
    public static final BSSWBundle SMALL_BLUESTONE_BRICKS = BSSWBundle.of("small_bluestone_bricks", BLUESTONE_BRICKS.block()).register();
    public static final BSSWBundle BLUESTONE_TILES = BSSWBundle.of("bluestone_tiles", BLUESTONE_BRICKS.block()).register();
    public static final BSSWBundle BLUESTONE_SQUARES = BSSWBundle.of("bluestone_squares", BlockusBlocks.BLUESTONE_BRICKS.block()).register();
    public static final Block CHISELED_BLUESTONE = registerCopy("chiseled_bluestone", BlockusBlocks.BLUESTONE_BRICKS.block());
    public static final Block CHISELED_BLUESTONE_BRICKS = pillar2("chiseled_bluestone_bricks", BlockusBlocks.BLUESTONE_BRICKS.block());
    public static final Block CHISELED_BLUESTONE_PILLAR = pillar(BlockusBlocks.CHISELED_BLUESTONE);
    public static final Block BLUESTONE_CIRCULAR_PAVING = registerCopy("bluestone_circular_paving", OrientableBlockBase::new, BlockusBlocks.BLUESTONE_BRICKS.block());
    public static final Block BLUESTONE_LINES = pillar2("bluestone_lines", BlockusBlocks.BLUESTONE_BRICKS.block());
    public static final Block BLUESTONE_PILLAR = pillar(BlockusBlocks.BLUESTONE.block());

    // Viridite
    public static final BSSWBundle VIRIDITE = BSSWBundle.of("viridite", Blocks.DEEPSLATE, MapColor.PLANT).register();
    public static final BSSWBundle POLISHED_VIRIDITE = BSSWBundle.of("polished_viridite", BlockusBlocks.VIRIDITE.block()).register();
    public static final BSSWBundle VIRIDITE_BRICKS = BSSWBundle.of("viridite_bricks", VIRIDITE.block()).register();
    public static final BSSWBundle SMALL_VIRIDITE_BRICKS = BSSWBundle.of("small_viridite_bricks", VIRIDITE_BRICKS.block()).register();
    public static final BSSWBundle VIRIDITE_TILES = BSSWBundle.of("viridite_tiles", VIRIDITE_BRICKS.block()).register();
    public static final BSSWBundle VIRIDITE_SQUARES = BSSWBundle.of("viridite_squares", BlockusBlocks.VIRIDITE_BRICKS.block()).register();
    public static final Block CHISELED_VIRIDITE = registerCopy("chiseled_viridite", BlockusBlocks.VIRIDITE_BRICKS.block());
    public static final Block CHISELED_VIRIDITE_BRICKS = pillar2("chiseled_viridite_bricks", BlockusBlocks.VIRIDITE_BRICKS.block());
    public static final Block CHISELED_VIRIDITE_PILLAR = pillar(BlockusBlocks.CHISELED_VIRIDITE);
    public static final Block VIRIDITE_CIRCULAR_PAVING = registerCopy("viridite_circular_paving", OrientableBlockBase::new, BlockusBlocks.VIRIDITE_BRICKS.block());
    public static final Block VIRIDITE_LINES = pillar2("viridite_lines", BlockusBlocks.VIRIDITE_BRICKS.block());
    public static final Block VIRIDITE_PILLAR = pillar(BlockusBlocks.VIRIDITE.block());

    // Lava	Bricks
    public static final BSSWBundle LAVA_BRICKS = BSSWBundle.of("lava_bricks", Blocks.STONE_BRICKS, 15).register();
    public static final Block CHISELED_LAVA_BRICKS = registerCopy("chiseled_lava_bricks", BlockusBlocks.LAVA_BRICKS.block());

    // Lava Blackstone Bricks
    public static final BSSWBundle LAVA_POLISHED_BLACKSTONE_BRICKS = BSSWBundle.of("lava_polished_blackstone_bricks", Blocks.POLISHED_BLACKSTONE_BRICKS, 15).register();
    public static final Block CHISELED_LAVA_POLISHED_BLACKSTONE = registerCopy("chiseled_lava_polished_blackstone", BlockusBlocks.LAVA_POLISHED_BLACKSTONE_BRICKS.block());

    // Water Bricks
    public static final BSSWBundle WATER_BRICKS = BSSWBundle.of("water_bricks", Blocks.STONE_BRICKS).register();
    public static final Block CHISELED_WATER_BRICKS = registerCopy("chiseled_water_bricks", BlockusBlocks.WATER_BRICKS.block());

    // Snow/Ice
    public static final Block SNOW_PATH = registerCopy("snow_path", (p) -> new PathBlock(Blocks.SNOW_BLOCK, p), Blocks.SNOW_BLOCK, p -> p.isSuffocating(Blocks::always));
    public static final Block CHISELED_SNOW_BRICKS = registerCopy("chiseled_snow_bricks", Blocks.SNOW_BRICKS);
    public static final Block SNOW_PILLAR = pillar("snow", Blocks.SNOW_BRICKS);
    public static final Block PACKED_ICE_PILLAR = pillar("packed_ice", Blocks.PACKED_ICE_BRICKS);

    // Obsidian
    public static final BSSWBundle OBSIDIAN_BRICKS = BSSWBundle.of("obsidian_bricks", Blocks.OBSIDIAN).register();
    public static final BSSWBundle SMALL_OBSIDIAN_BRICKS = BSSWBundle.of("small_obsidian_bricks", OBSIDIAN_BRICKS.block()).register();
    public static final Block CRACKED_OBSIDIAN_BRICKS = registerCopy("cracked_obsidian_bricks", BlockusBlocks.OBSIDIAN_BRICKS.block());
    public static final Block OBSIDIAN_PILLAR = pillar("obsidian", BlockusBlocks.OBSIDIAN_BRICKS.block());
    public static final Block OBSIDIAN_CIRCULAR_PAVING = registerCopy("obsidian_circular_paving", OrientableBlockBase::new, BlockusBlocks.OBSIDIAN_BRICKS.block());
    public static final Block OBSIDIAN_DOOR = stoneDoor("obsidian_door", 50.0F, 1200.0F, BlockSoundSets.STONE, MapColor.COLOR_BLACK, BlockSetType.GOLD);
    public static final Block OBSIDIAN_TRAPDOOR = stoneTrapdoor("obsidian_trapdoor", 50.0F, 1200.0F, BlockSoundSets.STONE, MapColor.COLOR_BLACK, BlockSetType.GOLD);
    public static final Block GLOWING_OBSIDIAN = registerCopy("glowing_obsidian", Blocks.OBSIDIAN, p -> p.mapColor(MapColor.COLOR_RED).pushReaction(PushReaction.IMMOVEABLE).lightLevel((state) -> 15));

    // Crying Obsidian
    public static final BSSWBundle CRYING_OBSIDIAN_BRICKS = BSSWBundle.of("crying_obsidian_bricks", Blocks.CRYING_OBSIDIAN).register();
    public static final BSSWBundle SMALL_CRYING_OBSIDIAN_BRICKS = BSSWBundle.of("small_crying_obsidian_bricks", CRYING_OBSIDIAN_BRICKS.block()).register();
    public static final Block CRACKED_CRYING_OBSIDIAN_BRICKS = registerCopy("cracked_crying_obsidian_bricks", BlockusBlocks.CRYING_OBSIDIAN_BRICKS.block());
    public static final Block CRYING_OBSIDIAN_PILLAR = pillar("crying_obsidian", BlockusBlocks.CRYING_OBSIDIAN_BRICKS.block());
    public static final Block CRYING_OBSIDIAN_CIRCULAR_PAVING = registerCopy("crying_obsidian_circular_paving", OrientableBlockBase::new, BlockusBlocks.CRYING_OBSIDIAN_BRICKS.block());
    public static final Block CRYING_OBSIDIAN_DOOR = registerCopy("crying_obsidian_door", properties -> new DoorBlock(BlockSetType.GOLD, properties), BlockusBlocks.OBSIDIAN_DOOR, p -> p.lightLevel((state) -> 10));
    public static final Block CRYING_OBSIDIAN_TRAPDOOR = registerCopy("crying_obsidian_trapdoor", properties -> new TrapDoorBlock(BlockSetType.GOLD, properties), BlockusBlocks.OBSIDIAN_TRAPDOOR, p -> p.lightLevel((state) -> 10));

    // Netherrack
    public static final BSSWBundle POLISHED_NETHERRACK = BSSWBundle.of("polished_netherrack", Blocks.NETHERRACK).register();
    public static final BSSWBundle NETHERRACK_BRICKS = BSSWBundle.of("netherrack_bricks", Blocks.NETHERRACK).register();
    public static final Block NETHERRACK_CIRCULAR_PAVING = registerCopy("netherrack_circular_paving", OrientableBlockBase::new, BlockusBlocks.POLISHED_NETHERRACK.block());

    // Quartz Blocks
    public static final BSSWBundle QUARTZ_TILES = BSSWBundle.of("quartz_tiles", Blocks.QUARTZ_BLOCK).register();
    public static final Block QUARTZ_CIRCULAR_PAVING = registerCopy("quartz_circular_paving", OrientableBlockBase::new, BlockusBlocks.QUARTZ_TILES.block());

    // Magma
    public static final BSSWBundle MAGMA_BRICKS = BSSWBundle.of("magma_bricks", Blocks.MAGMA_BLOCK, 15).register();
    public static final BSSWBundle SMALL_MAGMA_BRICKS = BSSWBundle.of("small_magma_bricks", Blocks.MAGMA_BLOCK, 15).register();
    public static final Block CHISELED_MAGMA_BRICKS = registerCopy("chiseled_magma_bricks", BlockusBlocks.MAGMA_BRICKS.block());
    public static final Block FROZEN_MAGMA_BLOCK = registerOf("frozen_magma_block", FrozenMagmaBlock::new, create().mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F).isValidSpawn((state, blockGetter, blockPos, entityType) -> entityType == BuiltInRegistries.ENTITY_TYPE.getTagOrEmpty(EntityTypeTags.IMMUNE_TO_FREEZING)).postProcess((state, blockGetter, blockPos) -> blockPos.above()));

    // Blaze Bricks
    public static final BSSWBundle BLAZE_BRICKS = BSSWBundle.of("blaze_bricks", Blocks.NETHER_BRICKS, 15).register();
    public static final Block BLAZE_PILLAR = pillar("blaze", BlockusBlocks.BLAZE_BRICKS.block());
    public static final Block BLAZE_LANTERN = lampBlock("blaze_lantern", 0.3F, 0.3F, BlockSoundSets.GLASS, 15, MapColor.COLOR_ORANGE);

    // Nether Bricks
    public static final BSSWBundle POLISHED_NETHER_BRICKS = BSSWBundle.of("polished_nether_bricks", Blocks.NETHER_BRICKS).register();
    public static final BSSWBundle POLISHED_RED_NETHER_BRICKS = BSSWBundle.of("polished_red_nether_bricks", Blocks.RED_NETHER_BRICKS).register();
    public static final Block HERRINGBONE_NETHER_BRICKS = registerCopy("herringbone_nether_bricks", Blocks.NETHER_BRICKS);
    public static final Block HERRINGBONE_RED_NETHER_BRICKS = registerCopy("herringbone_red_nether_bricks", Blocks.RED_NETHER_BRICKS);
    public static final Block NETHER_BRICK_PILLAR = pillar(Blocks.NETHER_BRICKS);
    public static final Block RED_NETHER_BRICK_PILLAR = pillar(Blocks.RED_NETHER_BRICKS);
    public static final BSSWBundle NETHER_TILES = BSSWBundle.of("nether_tiles", Blocks.NETHER_BRICKS).register();

    // Charred Nether Bricks
    public static final BSSWBundle CHARRED_NETHER_BRICKS = BSSWBundle.of("charred_nether_bricks", Blocks.NETHER_BRICKS, MapColor.COLOR_BLACK).register();
    public static final BSSWBundle POLISHED_CHARRED_NETHER_BRICKS = BSSWBundle.of("polished_charred_nether_bricks", BlockusBlocks.CHARRED_NETHER_BRICKS.block()).register();
    public static final Block HERRINGBONE_CHARRED_NETHER_BRICKS = registerCopy("herringbone_charred_nether_bricks", BlockusBlocks.CHARRED_NETHER_BRICKS.block());
    public static final Block CHARRED_NETHER_BRICK_PILLAR = pillar(BlockusBlocks.CHARRED_NETHER_BRICKS.block());

    // Teal Nether Bricks
    public static final BSSWBundle TEAL_NETHER_BRICKS = BSSWBundle.of("teal_nether_bricks", Blocks.NETHER_BRICKS, MapColor.COLOR_CYAN).register();
    public static final BSSWBundle POLISHED_TEAL_NETHER_BRICKS = BSSWBundle.of("polished_teal_nether_bricks", BlockusBlocks.TEAL_NETHER_BRICKS.block()).register();
    public static final Block HERRINGBONE_TEAL_NETHER_BRICKS = registerCopy("herringbone_teal_nether_bricks", BlockusBlocks.TEAL_NETHER_BRICKS.block());
    public static final Block TEAL_NETHER_BRICK_PILLAR = pillar(BlockusBlocks.TEAL_NETHER_BRICKS.block());

    // Prismarine
    public static final Block CHISELED_PRISMARINE = registerCopy("chiseled_prismarine", Blocks.PRISMARINE_BRICKS);
    public static final Block PRISMARINE_PILLAR = pillar("prismarine", Blocks.PRISMARINE_BRICKS);
    public static final Block PRISMARINE_CIRCULAR_PAVING = registerCopy("prismarine_circular_paving", OrientableBlockBase::new, Blocks.PRISMARINE_BRICKS);
    public static final Block CHISELED_DARK_PRISMARINE = registerCopy("chiseled_dark_prismarine", OrientableBlockBase::new, Blocks.DARK_PRISMARINE);
    public static final Block DARK_PRISMARINE_PILLAR = pillar("dark_prismarine", Blocks.DARK_PRISMARINE);
    public static final BSSWBundle PRISMARINE_TILES = BSSWBundle.of("prismarine_tiles", Blocks.DARK_PRISMARINE).register();

    // Bricks
    public static final BSSWBundle LARGE_BRICKS = BSSWBundle.of("large_bricks", Blocks.BRICKS).register();
    public static final Block HERRINGBONE_BRICKS = registerCopy("herringbone_bricks", Blocks.BRICKS);

    // Soaked Bricks
    public static final BSSWBundle SOAKED_BRICKS = BSSWBundle.of("soaked_bricks", Blocks.BRICKS).register();
    public static final Block HERRINGBONE_SOAKED_BRICKS = registerCopy("herringbone_soaked_bricks", BlockusBlocks.SOAKED_BRICKS.block());

    // Charred Bricks
    public static final BSSWBundle CHARRED_BRICKS = BSSWBundle.of("charred_bricks", Blocks.BRICKS).register();
    public static final Block HERRINGBONE_CHARRED_BRICKS = registerCopy("herringbone_charred_bricks", BlockusBlocks.CHARRED_BRICKS.block());

    // Sandy Bricks
    public static final BSSWBundle SANDY_BRICKS = BSSWBundle.of("sandy_bricks", Blocks.BRICKS).register();
    public static final Block HERRINGBONE_SANDY_BRICKS = registerCopy("herringbone_sandy_bricks", BlockusBlocks.SANDY_BRICKS.block());

    // Resin Bricks
    public static final BSSWBundle LARGE_RESIN_BRICKS = BSSWBundle.of("large_resin_bricks", Blocks.RESIN_BRICKS).register();
    public static final Block HERRINGBONE_RESIN_BRICKS = registerCopy("herringbone_resin_bricks", Blocks.RESIN_BRICKS);
    public static final Block RESIN_BRICK_PILLAR = pillar(Blocks.RESIN_BRICKS);

    // Sandstone
    public static final BSSWBundle ROUGH_SANDSTONE = BSSWBundle.of("rough_sandstone", Blocks.SANDSTONE).includeWall(false).register();
    public static final BSSWBundle SANDSTONE_BRICKS = BSSWBundle.of("sandstone_bricks", Blocks.SANDSTONE).register();
    public static final BSSWBundle SMALL_SANDSTONE_BRICKS = BSSWBundle.of("small_sandstone_bricks", Blocks.SANDSTONE).register();
    public static final Block SANDSTONE_PILLAR = pillar("sandstone", Blocks.SANDSTONE);
    public static final Block GOLD_DECORATED_SANDSTONE = registerCopy("gold_decorated_sandstone", Blocks.SANDSTONE);
    public static final Block LAPIS_DECORATED_SANDSTONE = registerCopy("lapis_decorated_sandstone", Blocks.SANDSTONE);

    // Red Sandstone
    public static final BSSWBundle ROUGH_RED_SANDSTONE = BSSWBundle.of("rough_red_sandstone", Blocks.RED_SANDSTONE).includeWall(false).register();
    public static final BSSWBundle RED_SANDSTONE_BRICKS = BSSWBundle.of("red_sandstone_bricks", Blocks.RED_SANDSTONE).register();
    public static final BSSWBundle SMALL_RED_SANDSTONE_BRICKS = BSSWBundle.of("small_red_sandstone_bricks", Blocks.RED_SANDSTONE).register();
    public static final Block RED_SANDSTONE_PILLAR = pillar("red_sandstone", Blocks.RED_SANDSTONE);
    public static final Block GOLD_DECORATED_RED_SANDSTONE = registerCopy("gold_decorated_red_sandstone", Blocks.RED_SANDSTONE);
    public static final Block LAPIS_DECORATED_RED_SANDSTONE = registerCopy("lapis_decorated_red_sandstone", Blocks.RED_SANDSTONE);

    // Soul Sandstone
    public static final BSSWBundle SOUL_SANDSTONE = BSSWBundle.of("soul_sandstone", Blocks.SANDSTONE, MapColor.COLOR_BROWN).register();
    public static final BSSWBundle ROUGH_SOUL_SANDSTONE = BSSWBundle.of("rough_soul_sandstone", BlockusBlocks.SOUL_SANDSTONE.block()).includeWall(false).register();
    public static final BSSWBundle SOUL_SANDSTONE_BRICKS = BSSWBundle.of("soul_sandstone_bricks", SOUL_SANDSTONE.block()).register();
    public static final BSSWBundle SMALL_SOUL_SANDSTONE_BRICKS = BSSWBundle.of("small_soul_sandstone_bricks", SOUL_SANDSTONE.block()).register();
    public static final BSSWBundle SMOOTH_SOUL_SANDSTONE = BSSWBundle.of("smooth_soul_sandstone", BlockusBlocks.SOUL_SANDSTONE.block()).includeWall(false).register();
    public static final Block CUT_SOUL_SANDSTONE = registerCopy("cut_soul_sandstone", BlockusBlocks.SOUL_SANDSTONE.block());
    public static final Block CUT_SOUL_SANDSTONE_SLAB = slab(CUT_SOUL_SANDSTONE);
    public static final Block CHISELED_SOUL_SANDSTONE = registerCopy("chiseled_soul_sandstone", BlockusBlocks.SOUL_SANDSTONE.block());
    public static final Block SOUL_SANDSTONE_PILLAR = pillar("soul_sandstone", BlockusBlocks.SOUL_SANDSTONE.block());
    public static final Block GOLD_DECORATED_SOUL_SANDSTONE = registerCopy("gold_decorated_soul_sandstone", BlockusBlocks.SOUL_SANDSTONE.block());
    public static final Block LAPIS_DECORATED_SOUL_SANDSTONE = registerCopy("lapis_decorated_soul_sandstone", BlockusBlocks.SOUL_SANDSTONE.block());

    // Rainbow
    public static final Block RAINBOW_ROSE = registerOf("rainbow_rose", properties -> new FlowerBlock(MobEffects.GLOWING, 8, properties), create().mapColor(MapColor.PLANT).noCollision().instabreak().pushReaction(PushReaction.POPPED).sound(BlockSoundSets.GRASS).offsetType(BlockBehaviour.OffsetType.XZ), p -> p.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));
    public static final Block RAINBOW_PETALS = registerOf("rainbow_petals", (p) -> new FlowerBedBlock(p, 3), create().mapColor(MapColor.PLANT).noCollision().sound(BlockSoundSets.PINK_PETALS).pushReaction(PushReaction.POPPED), p -> p.compostable(ContextIntProviders.COMPOSTABLE_LOW));

    public static final Block POTTED_RAINBOW_ROSE = pottedPlant("potted_rainbow_rose", RAINBOW_ROSE);
    public static final Block RAINBOW_BLOCK = registerOf("rainbow_block", FullFacingBlock::new, create().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(5.0f, 6.0f).requiresCorrectToolForDrops());
    public static final BSSWBundle RAINBOW_BRICKS = BSSWBundle.of("rainbow_bricks", Blocks.BRICKS).register();
    public static final Block RAINBOW_GLOWSTONE = registerCopy("rainbow_glowstone", Blocks.GLOWSTONE);

    // Honeycomb Bricks
    public static final BSSWBundle HONEYCOMB_BRICKS = BSSWBundle.of("honeycomb_bricks", Blocks.BRICKS).register();

    // Purpur Blocks
    public static final BSSWBundle PURPUR_BRICKS = BSSWBundle.of("purpur_bricks", Blocks.PURPUR_BLOCK).register();
    public static final BSSWBundle SMALL_PURPUR_BRICKS = BSSWBundle.of("small_purpur_bricks", BlockusBlocks.PURPUR_BRICKS.block()).register();
    public static final BSSWBundle POLISHED_PURPUR = BSSWBundle.of("polished_purpur", Blocks.PURPUR_BLOCK).register();
    public static final BSSWBundle PURPUR_SQUARES = BSSWBundle.of("purpur_squares", BlockusBlocks.PURPUR_BRICKS.block()).register();
    public static final Block CHISELED_PURPUR = registerCopy("chiseled_purpur", BlockusBlocks.PURPUR_BRICKS.block());
    public static final Block PURPUR_LINES = pillar2("purpur_lines", BlockusBlocks.PURPUR_BRICKS.block());

    // Phantom Purpur Blocks
    public static final BSSWBundle PHANTOM_PURPUR_BRICKS = BSSWBundle.of("phantom_purpur_bricks", BlockusBlocks.PURPUR_BRICKS.block()).register();
    public static final BSSWBundle SMALL_PHANTOM_PURPUR_BRICKS = BSSWBundle.of("small_phantom_purpur_bricks", BlockusBlocks.PHANTOM_PURPUR_BRICKS.block()).register();
    public static final BSSWBundle PHANTOM_PURPUR_BLOCK = BSSWBundle.of("phantom_purpur_block", Blocks.PURPUR_BLOCK).includeWall(false).register();
    public static final BSSWBundle POLISHED_PHANTOM_PURPUR = BSSWBundle.of("polished_phantom_purpur", BlockusBlocks.PHANTOM_PURPUR_BLOCK.block()).register();
    public static final BSSWBundle PHANTOM_PURPUR_SQUARES = BSSWBundle.of("phantom_purpur_squares", BlockusBlocks.PHANTOM_PURPUR_BRICKS.block()).register();
    public static final Block PHANTOM_PURPUR_PILLAR = pillar("phantom_purpur", BlockusBlocks.PHANTOM_PURPUR_BLOCK.block());
    public static final Block CHISELED_PHANTOM_PURPUR = registerCopy("chiseled_phantom_purpur", BlockusBlocks.PHANTOM_PURPUR_BRICKS.block());
    public static final Block PHANTOM_PURPUR_LINES = pillar2("phantom_purpur_lines", BlockusBlocks.PHANTOM_PURPUR_BRICKS.block());

    // End Stone
    public static final BSSWBundle POLISHED_END_STONE = BSSWBundle.of("polished_end_stone", Blocks.END_STONE).register();
    public static final BSSWBundle SMALL_END_STONE_BRICKS = BSSWBundle.of("small_end_stone_bricks", Blocks.END_STONE).register();
    public static final Block CHISELED_END_STONE_BRICKS = registerCopy("chiseled_end_stone_bricks", Blocks.END_STONE_BRICKS);
    public static final Block HERRINGBONE_END_STONE_BRICKS = registerCopy("herringbone_end_stone_bricks", Blocks.END_STONE_BRICKS);
    public static final Block CRACKED_END_STONE_BRICKS = registerCopy("cracked_end_stone_bricks", Blocks.END_STONE_BRICKS);
    public static final Block END_STONE_PILLAR = pillar("end_stone", Blocks.END_STONE_BRICKS);
    public static final Block PURPUR_DECORATED_END_STONE = registerCopy("purpur_decorated_end_stone", Blocks.END_STONE_BRICKS);
    public static final Block PHANTOM_PURPUR_DECORATED_END_STONE = registerCopy("phantom_purpur_decorated_end_stone", Blocks.END_STONE_BRICKS);
    public static final BSSWBundle END_TILES = BSSWBundle.of("end_tiles", Blocks.END_STONE_BRICKS).register();

    // White Oak Wood
    public static final WoodType WHITE_OAK_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK).build(Blockus.id("white_oak"), BlockSetType.DEFAULT_WOOD);
    public static final Block WHITE_OAK_SAPLING = registerCopy("white_oak_sapling", properties -> new SaplingBlock(BlockusTreeGrower.WHITE_OAK, properties), Blocks.OAK_SAPLING, p -> p.pushReaction(PushReaction.POPPED), p -> p.compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final Block POTTED_WHITE_OAK_SAPLING = pottedPlant("potted_white_oak_sapling", WHITE_OAK_SAPLING);
    public static final Block WHITE_OAK_LOG = registerCopy("white_oak_log", RotatedPillarBlock::new, Blocks.OAK_LOG, p -> p.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Block STRIPPED_WHITE_OAK_LOG = pillar2("stripped_white_oak_log", WHITE_OAK_LOG);
    public static final Block WHITE_OAK_WOOD = pillar2("white_oak_wood", WHITE_OAK_LOG);
    public static final Block STRIPPED_WHITE_OAK_WOOD = pillar2("stripped_white_oak_wood", WHITE_OAK_LOG);
    public static final Block WHITE_OAK_LEAVES = registerOf("white_oak_leaves", (p) -> new UntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, 12224701), Optional.empty(), p), Blocks.leavesProperties(BlockSoundSets.GRASS), p -> p.compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final WoodBundle WHITE_OAK = WoodBundle.register("white_oak", Blocks.OAK_PLANKS, MapColor.QUARTZ, BlockSoundSets.WOOD, WHITE_OAK_WOOD_TYPE, BlockSetType.DEFAULT_WOOD, true);

    // Raw Bamboo
    public static final WoodType RAW_BAMBOO_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.BAMBOO).build(Blockus.id("raw_bamboo"), BlockSetType.BAMBOO);
    public static final WoodBundle RAW_BAMBOO = WoodBundle.register("raw_bamboo", Blocks.BAMBOO_PLANKS, MapColor.PLANT, BlockSoundSets.BAMBOO_WOOD, RAW_BAMBOO_WOOD_TYPE, BlockSetType.BAMBOO, true);

    // Charred
    public static final WoodType CHARRED_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK).build(Blockus.id("charred"), BlockSetType.DEFAULT_WOOD);
    public static final WoodBundle CHARRED = WoodBundle.register("charred", Blocks.OAK_PLANKS, MapColor.TERRACOTTA_GRAY, BlockSoundSets.WOOD, CHARRED_WOOD_TYPE, BlockSetType.DEFAULT_WOOD, false);

    // Extra Wood Blocks
    public static final ExtraWoodBundle<BSSWBundle> WOODEN_MOSAIC = ExtraWoodBundle.register(wood -> wood + "_mosaic", WoodMaps.PLANKS_MAP::get, ExtraWoodBundle.exclude(WoodMaps.BAMBOO));
    public static final ExtraWoodBundle<BSSWBundle> MOSSY_PLANKS = ExtraWoodBundle.register(wood -> "mossy_" + wood + "_planks", WoodMaps.PLANKS_MAP::get);
    public static final ExtraWoodBundle<Block> HERRINGBONE_PLANKS = ExtraWoodBundle.of(wood -> registerCopyWithItemProperties("herringbone_" + wood.getId() + "_planks", WoodMaps.PLANKS_MAP.get(wood.getId()), wood.data().isBurnable() ? p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS) : UnaryOperator.identity()));
    public static final ExtraWoodBundle<Block> SMALL_LOGS = ExtraWoodBundle.of(wood -> {
        Block log = WoodMaps.LOG_MAP.get(wood.getId());
        if (log == null) return null;
        return pillar2("small_" + wood.getId() + "_" + ((wood == WoodMaps.CRIMSON || wood == WoodMaps.WARPED) ? "stems" : "logs"), log, wood.data().isBurnable() ? p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS) : UnaryOperator.identity());
    });
    public static final WoodenPostBundle WOODEN_POST = WoodenPostBundle.register();
    public static final TimberFrameBundle TIMBER_FRAME = TimberFrameBundle.register();
    public static final Block WOODEN_FRAME = woodenPane("wooden_frame", ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    // Hedges
    public static final Block OAK_HEDGE = hedge("oak_hedge", Blocks.OAK_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block SPRUCE_HEDGE = hedge("spruce_hedge", Blocks.SPRUCE_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block BIRCH_HEDGE = hedge("birch_hedge", Blocks.BIRCH_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block JUNGLE_HEDGE = hedge("jungle_hedge", Blocks.JUNGLE_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block ACACIA_HEDGE = hedge("acacia_hedge", Blocks.ACACIA_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block DARK_OAK_HEDGE = hedge("dark_oak_hedge", Blocks.DARK_OAK_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block MANGROVE_HEDGE = hedge("mangrove_hedge", Blocks.MANGROVE_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block CHERRY_HEDGE = hedge("cherry_hedge", Blocks.CHERRY_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block PALE_OAK_HEDGE = hedge("pale_oak_hedge", Blocks.PALE_OAK_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block RED_POPLAR_HEDGE = hedge("red_poplar_hedge", Blocks.RED_POPLAR_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block ORANGE_POPLAR_HEDGE = hedge("orange_poplar_hedge", Blocks.ORANGE_POPLAR_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block YELLOW_POPLAR_HEDGE = hedge("yellow_poplar_hedge", Blocks.YELLOW_POPLAR_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block WHITE_OAK_HEDGE = hedge("white_oak_hedge", WHITE_OAK_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block AZALEA_HEDGE = hedge("azalea_hedge", Blocks.AZALEA_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
    public static final Block FLOWERING_AZALEA_HEDGE = hedge("flowering_azalea_hedge", Blocks.FLOWERING_AZALEA_LEAVES, ContextIntProviders.COMPOSTABLE_LOW_MEDIUM);
    public static final Block MOSS_HEDGE = hedge("moss_hedge", Blocks.MOSS_BLOCK, ContextIntProviders.COMPOSTABLE_MEDIUM);
    public static final Block PALE_MOSS_HEDGE = hedge("pale_moss_hedge", Blocks.PALE_MOSS_BLOCK, ContextIntProviders.COMPOSTABLE_MEDIUM);
    public static final Block CRIMSON_HEDGE = hedge("crimson_hedge", Blocks.NETHER_WART_BLOCK, ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH);
    public static final Block WARPED_HEDGE = hedge("warped_hedge", Blocks.WARPED_WART_BLOCK, ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH);

    // Large Flower Pots
    public static final Block LARGE_FLOWER_POT = largeFlowerPot("large_flower_pot");
    public static final PottedLargeBundle POTTED_ROSE_BUSH = PottedLargeBundle.register("potted_rose_bush", Blocks.ROSE_BUSH);
    public static final PottedLargeBundle POTTED_LILAC = PottedLargeBundle.register("potted_lilac", Blocks.LILAC);
    public static final PottedLargeBundle POTTED_PEONY = PottedLargeBundle.register("potted_peony", Blocks.PEONY);
    public static final PottedLargeBundle POTTED_LARGE_FERN = PottedLargeBundle.register("potted_large_fern", Blocks.LARGE_FERN);
    public static final PottedLargeBundle POTTED_OAK = PottedLargeBundle.register("potted_oak", Blocks.OAK_SAPLING);
    public static final PottedLargeBundle POTTED_SPRUCE = PottedLargeBundle.register("potted_spruce", Blocks.SPRUCE_SAPLING);
    public static final PottedLargeBundle POTTED_BIRCH = PottedLargeBundle.register("potted_birch", Blocks.BIRCH_SAPLING);
    public static final PottedLargeBundle POTTED_JUNGLE = PottedLargeBundle.register("potted_jungle", Blocks.JUNGLE_SAPLING);
    public static final PottedLargeBundle POTTED_ACACIA = PottedLargeBundle.register("potted_acacia", Blocks.ACACIA_SAPLING);
    public static final PottedLargeBundle POTTED_DARK_OAK = PottedLargeBundle.register("potted_dark_oak", Blocks.DARK_OAK_SAPLING);
    public static final PottedLargeBundle POTTED_MANGROVE = PottedLargeBundle.register("potted_mangrove", Blocks.MANGROVE_PROPAGULE);
    public static final PottedLargeBundle POTTED_CHERRY_BLOSSOM = PottedLargeBundle.register("potted_cherry_blossom", Blocks.CHERRY_SAPLING);
    public static final PottedLargeBundle POTTED_PALE_OAK = PottedLargeBundle.register("potted_pale_oak", Blocks.PALE_OAK_SAPLING);
    public static final PottedLargeBundle POTTED_POPLAR = PottedLargeBundle.register("potted_poplar", Blocks.POPLAR_SAPLING);
    public static final PottedLargeBundle POTTED_WHITE_OAK = PottedLargeBundle.register("potted_white_oak", WHITE_OAK_SAPLING);
    public static final PottedLargeBundle POTTED_HUGE_RED_MUSHROOM = PottedLargeBundle.register("potted_huge_red_mushroom", Blocks.RED_MUSHROOM);
    public static final PottedLargeBundle POTTED_HUGE_BROWN_MUSHROOM = PottedLargeBundle.register("potted_huge_brown_mushroom", Blocks.BROWN_MUSHROOM);
    public static final PottedLargeBundle POTTED_HUGE_CRIMSON_FUNGUS = PottedLargeBundle.register("potted_huge_crimson_fungus", Blocks.CRIMSON_FUNGUS);
    public static final PottedLargeBundle POTTED_HUGE_WARPED_FUNGUS = PottedLargeBundle.register("potted_huge_warped_fungus", Blocks.WARPED_FUNGUS);
    public static final PottedLargeBundle POTTED_CACTUS_LARGE = PottedLargeBundle.register("potted_cactus_large", Blocks.CACTUS);
    public static final PottedLargeBundle POTTED_BAMBOO_LARGE = PottedLargeBundle.register("potted_bamboo_large", Blocks.BAMBOO);
    public static final PottedLargeBundle POTTED_AZALEA_LARGE = PottedLargeBundle.register("potted_azalea_large", Blocks.AZALEA);
    public static final PottedLargeBundle POTTED_FLOWERING_AZALEA_LARGE = PottedLargeBundle.register("potted_flowering_azalea_large", Blocks.FLOWERING_AZALEA);
    public static final PottedLargeBundle POTTED_PITCHER_PLANT = PottedLargeBundle.register("potted_pitcher_plant", Blocks.PITCHER_PLANT);

    // Chocolate
    public static final BSSWBundle CHOCOLATE_BLOCK = BSSWBundle.of("chocolate_block", 1.0F, 1.0F, MapColor.COLOR_BROWN).includeWall(false).register();
    public static final BSSWBundle CHOCOLATE_BRICKS = BSSWBundle.of("chocolate_bricks", BlockusBlocks.CHOCOLATE_BLOCK.block()).register();
    public static final BSSWBundle CHOCOLATE_SQUARES = BSSWBundle.of("chocolate_squares", BlockusBlocks.CHOCOLATE_BRICKS.block()).register();
    public static final Block CHOCOLATE_TABLET = registerCopy("chocolate_tablet", ChocolateTabletBlock::new, BlockusBlocks.CHOCOLATE_BLOCK.block(), p -> p.strength(0.2F, 1.0F));

    // Ore Bricks
    public static final BSSWBundle IRON_BRICKS = BSSWBundle.of("iron_bricks", Blocks.IRON_BLOCK).register();
    public static final BSSWBundle GOLD_BRICKS = BSSWBundle.of("gold_bricks", Blocks.GOLD_BLOCK).register();
    public static final BSSWBundle LAPIS_BRICKS = BSSWBundle.of("lapis_bricks", Blocks.LAPIS_BLOCK).register();
    public static final BSSWBundle REDSTONE_BRICKS = BSSWBundle.of("redstone_bricks", Blocks.REDSTONE_BLOCK).register();
    public static final BSSWBundle EMERALD_BRICKS = BSSWBundle.of("emerald_bricks", Blocks.EMERALD_BLOCK).register();
    public static final BSSWBundle DIAMOND_BRICKS = BSSWBundle.of("diamond_bricks", Blocks.DIAMOND_BLOCK).register();
    public static final BSSWBundle NETHERITE_BRICKS = BSSWBundle.of("netherite_bricks", Blocks.NETHERITE_BLOCK).register();

    // Copper
    public static final CopperBSSWBundle COPPER_BRICKS = CopperBSSWBundle.register(BlockusIds.COPPER_BRICKS, BlockusIds.COPPER_BRICK_STAIRS, BlockusIds.COPPER_BRICK_SLAB, BlockusIds.COPPER_BRICK_WALL, BlockBuilder::registerBlock, state -> Blocks.COPPER_BLOCK.weathering().pick(state));
    public static final CopperBSSWBundle COPPER_TUFF_BRICKS = CopperBSSWBundle.register(BlockusIds.COPPER_TUFF_BRICKS, BlockusIds.COPPER_TUFF_BRICK_STAIRS, BlockusIds.COPPER_TUFF_BRICK_SLAB, BlockusIds.COPPER_TUFF_BRICK_WALL, BlockBuilder::registerBlock, state -> Blocks.TUFF_BRICKS);
    public static final CopperBlockItemCollection COPPER_LANTERN_BLOCK = registerCopperBlocks(BlockusIds.COPPER_LANTERN_BLOCK, BlockBuilder::registerBlock, (var0, p) -> new Block(p), WeatheringCopperFullBlock::new, (statex) -> createCopy(Blocks.COPPER_LANTERN.weathering().pick(statex)).pushReaction(PushReaction.PUSH_PULL));
    public static final CopperBlockItemCollection COPPER_GATE = registerCopperBlocks(BlockusIds.COPPER_GATE, BlockBuilder::registerBlock, (var0, p) -> new DoorBlock(BlockSetType.COPPER, p), (statex, p) -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, statex, p), (statex) -> createCopy(Blocks.COPPER_DOOR.weathering().pick(statex)));

    // Food Blocks
    public static final Block SWEET_BERRIES_CRATE = crate("sweet_berries_crate");
    public static final Block GLOW_BERRIES_CRATE = crate("glow_berries_crate", 14);
    public static final Block SALMON_CRATE = crate("salmon_crate");
    public static final Block PUFFERFISH_CRATE = crate("pufferfish_crate");
    public static final Block TROPICAL_FISH_CRATE = crate("tropical_fish_crate");
    public static final Block COD_CRATE = crate("cod_crate");
    public static final Block COOKIE_BLOCK = registerOf("cookie_block", CookieBlock::new, create().mapColor(MapColor.COLOR_ORANGE).strength(0.5F).sound(BlockSoundSets.GRASS), p -> p.compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE));
    public static final Block CHORUS_BLOCK = registerOf("chorus_block", RotatedPillarBlock::new, create().mapColor(MapColor.COLOR_PURPLE).strength(0.5f).sound(BlockSoundSets.GRASS));
    public static final Block POTATO_CRATE = crate("potato_crate");
    public static final Block APPLE_CRATE = crate("apple_crate");
    public static final Block GOLDEN_APPLE_CRATE = crate("golden_apple_crate");
    public static final Block BEETROOT_CRATE = crate("beetroot_crate");
    public static final Block CARROT_CRATE = crate("carrot_crate");
    public static final Block GOLDEN_CARROT_CRATE = crate("golden_carrot_crate");
    public static final Block BREAD_BOX = registerCopy("bread_box", OrientableBlockBase::new, Blocks.OAK_PLANKS, p -> p.strength(2.5f));

    // Stained Stone Bricks
    public static final DyedBSSWBundle DYED_STONE_BRICKS = DyedBSSWBundle.register(BlockusIds.DYED_STONE_BRICKS, BlockusIds.DYED_STONE_BRICK_STAIRS, BlockusIds.DYED_STONE_BRICK_SLAB, BlockusIds.DYED_STONE_BRICK_WALL, BlockBuilder::registerBlock, color -> createCopy(Blocks.STONE_BRICKS));

    // Concrete
    public static final ConcreteBundle CONCRETE_BRICKS = ConcreteBundle.register(BlockusIds.CONCRETE_BRICKS, BlockusIds.CONCRETE_BRICK_STAIRS, BlockusIds.CONCRETE_BRICK_SLAB, BlockusIds.CONCRETE_BRICK_WALL, BlockusIds.CHISELED_CONCRETE, BlockusIds.CONCRETE_PILLAR, BlockBuilder::registerBlock);

    // Redstone Lamps
    public static final Block LIT_REDSTONE_LAMP = lampBlock("redstone_lamp_lit", Blocks.REDSTONE_LAMP);
    public static final ColorBlockItemCollection DYED_REDSTONE_LAMP = registerDyedBlocks(BlockusIds.DYED_REDSTONE_LAMP, BlockBuilder::registerBlock, (var0, p) -> new RedstoneLampBlock(p), color -> createCopy(Blocks.REDSTONE_LAMP).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color)));
    public static final ColorBlockItemCollection DYED_LIT_REDSTONE_LAMP = registerDyedBlocks(BlockusIds.DYED_LIT_REDSTONE_LAMP, BlockBuilder::registerBlock, color -> createCopy(DYED_REDSTONE_LAMP.blocks().pick(color)).lightLevel(state -> 15));
    public static final Block RAINBOW_LAMP = dyedBlock("rainbow_lamp", DyeColor.ORANGE, (var0, p) -> new RedstoneLampBlock(p), Blocks.REDSTONE_LAMP);
    public static final Block LIT_RAINBOW_LAMP = lampBlock("rainbow_lamp_lit", RAINBOW_LAMP);

    // Neon Blocks
    public static final ColorBlockItemCollection NEON = registerDyedBlocks(BlockusIds.NEON, BlockBuilder::registerBlock, color -> neonProperties().mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color)));
    public static final Block RAINBOW_NEON = dyedBlock("rainbow_neon", MapColor.COLOR_LIGHT_BLUE, neonProperties());

    // Futurneo Blocks
    public static final ColorBlockItemCollection FUTURNEO_BLOCK = registerDyedBlocks(BlockusIds.FUTURNEO_BLOCK, BlockBuilder::registerBlock, color -> futurneoblockProperties().mapColor(MapColor.DYE_TO_DEFAULT_COLOR.black()));
    public static final Block GRAY_BRIGHT_FUTURNEO_BLOCK = dyedBlock("gray_bright_futurneo_block", MapColor.SNOW, futurneoblockProperties());
    public static final Block RAINBOW_FUTURNEO_BLOCK = dyedBlock("rainbow_futurneo_block", MapColor.COLOR_BLACK, futurneoblockProperties());

    // Asphalt
    public static final AsphaltBundle ASPHALT = AsphaltBundle.register(BlockusIds.ASPHALT, BlockusIds.ASPHALT_STAIRS, BlockusIds.ASPHALT_SLAB, BlockBuilder::registerBlock);
    public static final Block RAINBOW_ASPHALT = registerOf("rainbow_asphalt", RainbowAsphalt::new, create().mapColor(MapColor.COLOR_BLUE).instrument(NoteBlockInstrument.BASEDRUM).strength(1.5f, 6.0f).requiresCorrectToolForDrops());

    // Shingles
    public static final BSSWBundle SHINGLES = BSSWBundle.of("shingles", Blocks.TERRACOTTA, BlockSoundSets.NETHER_BRICKS).includeWall(false).register();
    public static final DyedBSSWBundle DYED_SHINGLES = DyedBSSWBundle.register(BlockusIds.DYED_SHINGLES, BlockusIds.DYED_SHINGLES_STAIRS, BlockusIds.DYED_SHINGLES_SLAB, null, BlockBuilder::registerBlock, color -> createCopy(Blocks.DYED_TERRACOTTA.pick(color)).sound(BlockSoundSets.NETHER_BRICKS), false);

    // Glass - Beveled Glass
    public static final Block RAINBOW_GLASS = dyedBlock("rainbow_glass", DyeColor.YELLOW, StainedGlassBlock::new, Blocks.GLASS);
    public static final Block RAINBOW_GLASS_PANE = dyedBlock("rainbow_glass_pane", DyeColor.YELLOW, StainedGlassPaneBlock::new, Blocks.GLASS_PANE);
    public static final Block BEVELED_GLASS = registerCopy("beveled_glass", TransparentBlock::new, Blocks.GLASS);
    public static final ColorBlockItemCollection STAINED_BEVELED_GLASS = registerDyedBlocks(BlockusIds.STAINED_BEVELED_GLASS, BlockBuilder::registerBlock, StainedGlassBlock::new, Blocks.STAINED_GLASS);
    public static final Block RAINBOW_BEVELED_GLASS = dyedBlock("rainbow_beveled_glass", DyeColor.YELLOW, StainedGlassBlock::new, RAINBOW_GLASS);
    public static final Block BEVELED_GLASS_PANE = registerCopy("beveled_glass_pane", IronBarsBlock::new, Blocks.GLASS_PANE);
    public static final ColorBlockItemCollection STAINED_BEVELED_GLASS_PANE = registerDyedBlocks(BlockusIds.STAINED_BEVELED_GLASS_PANE, BlockBuilder::registerBlock, StainedGlassPaneBlock::new, Blocks.STAINED_GLASS_PANE);
    public static final Block RAINBOW_BEVELED_GLASS_PANE = dyedBlock("rainbow_beveled_glass_pane", DyeColor.YELLOW, StainedGlassPaneBlock::new, RAINBOW_GLASS_PANE);
    public static final Block TINTED_BEVELED_GLASS = registerCopy("tinted_beveled_glass", TintedGlassBlock::new, Blocks.TINTED_GLASS);

    // Wools
    public static final BSSWBundle RAINBOW_WOOL = BSSWBundle.of("rainbow_wool", Blocks.WOOL.yellow()).includeWall(false).register(); // need to add cookingFuel
    public static final Block RAINBOW_CARPET = dyedBlock("rainbow_carpet", DyeColor.YELLOW, WoolCarpetBlock::new, Blocks.CARPET.white(), p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOL_CARPETS));
    public static final Block RAINBOW_BED = dyedBlock("rainbow_bed", DyeColor.YELLOW, BedBlock::new, Blocks.BED.white());
    public static final WoolBundle PATTERNED_WOOL = WoolBundle.register(BlockusIds.PATTERNED_WOOL, BlockusIds.PATTERNED_WOOL_STAIRS, BlockusIds.PATTERNED_WOOL_SLAB, BlockusIds.PATTERNED_CARPET, BlockBuilder::registerBlock);
    public static final WoolBundle GINGHAM_WOOL = WoolBundle.register(BlockusIds.GINGHAM_WOOL, BlockusIds.GINGHAM_WOOL_STAIRS, BlockusIds.GINGHAM_WOOL_SLAB, BlockusIds.GINGHAM_CARPET, BlockBuilder::registerBlock);

    // Glazed Terracotta Pillars
    public static final ColorBlockItemCollection GLAZED_TERRACOTTA_PILLAR = registerDyedBlocks(BlockusIds.GLAZED_TERRACOTTA_PILLAR, BlockBuilder::registerBlock, (var0, p) -> new RotatedPillarBlock(p), Blocks.GLAZED_TERRACOTTA);

    // Pressure Plates
    public static final Block POLISHED_ANDESITE_PRESSURE_PLATE = stonePressurePlate(Blocks.POLISHED_ANDESITE);
    public static final Block POLISHED_DIORITE_PRESSURE_PLATE = stonePressurePlate(Blocks.POLISHED_DIORITE);
    public static final Block POLISHED_GRANITE_PRESSURE_PLATE = stonePressurePlate(Blocks.POLISHED_GRANITE);
    public static final Block LIMESTONE_PRESSURE_PLATE = stonePressurePlate(BlockusBlocks.LIMESTONE.block());
    public static final Block MARBLE_PRESSURE_PLATE = stonePressurePlate(BlockusBlocks.MARBLE.block());
    public static final Block BLUESTONE_PRESSURE_PLATE = stonePressurePlate(BlockusBlocks.BLUESTONE.block());
    public static final Block VIRIDITE_PRESSURE_PLATE = stonePressurePlate(BlockusBlocks.VIRIDITE.block());
    public static final Block POLISHED_NETHERRACK_PRESSURE_PLATE = stonePressurePlate(BlockusBlocks.POLISHED_NETHERRACK.block());
    public static final Block POLISHED_END_STONE_PRESSURE_PLATE = stonePressurePlate(BlockusBlocks.POLISHED_END_STONE.block());
    public static final Block POLISHED_BASALT_PRESSURE_PLATE = stonePressurePlate(Blocks.POLISHED_BASALT);
    public static final Block POLISHED_DEEPSLATE_PRESSURE_PLATE = stonePressurePlate(Blocks.POLISHED_DEEPSLATE);
    public static final Block POLISHED_SULFUR_PRESSURE_PLATE = stonePressurePlate(Blocks.POLISHED_SULFUR);
    public static final Block POLISHED_CINNABAR_PRESSURE_PLATE = stonePressurePlate(Blocks.POLISHED_CINNABAR);
    public static final Block POLISHED_TUFF_PRESSURE_PLATE = stonePressurePlate(Blocks.POLISHED_TUFF);
    public static final Block POLISHED_SCULK_PRESSURE_PLATE = stonePressurePlate(BlockusBlocks.POLISHED_SCULK.block());
    public static final Block OBSIDIAN_PRESSURE_PLATE = registerOf("obsidian_pressure_plate", ObsidianPressurePlateBlock::new, pressurePlateButtonProperties(Blocks.OBSIDIAN).forceSolidOn());

    // Buttons
    public static final Block POLISHED_ANDESITE_BUTTON = stoneButton(Blocks.POLISHED_ANDESITE);
    public static final Block POLISHED_DIORITE_BUTTON = stoneButton(Blocks.POLISHED_DIORITE);
    public static final Block POLISHED_GRANITE_BUTTON = stoneButton(Blocks.POLISHED_GRANITE);
    public static final Block LIMESTONE_BUTTON = stoneButton(BlockusBlocks.LIMESTONE.block());
    public static final Block MARBLE_BUTTON = stoneButton(BlockusBlocks.MARBLE.block());
    public static final Block BLUESTONE_BUTTON = stoneButton(BlockusBlocks.BLUESTONE.block());
    public static final Block VIRIDITE_BUTTON = stoneButton(BlockusBlocks.VIRIDITE.block());
    public static final Block POLISHED_NETHERRACK_BUTTON = stoneButton(BlockusBlocks.POLISHED_NETHERRACK.block());
    public static final Block POLISHED_END_STONE_BUTTON = stoneButton(BlockusBlocks.POLISHED_END_STONE.block());
    public static final Block POLISHED_BASALT_BUTTON = stoneButton(Blocks.POLISHED_BASALT);
    public static final Block POLISHED_DEEPSLATE_BUTTON = stoneButton(Blocks.POLISHED_DEEPSLATE);
    public static final Block POLISHED_SULFUR_BUTTON = stoneButton(Blocks.POLISHED_SULFUR);
    public static final Block POLISHED_CINNABAR_BUTTON = stoneButton(Blocks.POLISHED_CINNABAR);
    public static final Block POLISHED_TUFF_BUTTON = stoneButton(Blocks.POLISHED_TUFF);
    public static final Block POLISHED_SCULK_BUTTON = stoneButton(BlockusBlocks.POLISHED_SCULK.block());

    // Thatch
    public static final BSSWBundle THATCH = BSSWBundle.of("thatch", Blocks.HAY_BLOCK).includeWall(false).register();

    // Paper
    public static final Block PAPER_BLOCK = registerOf("paper_block", create().mapColor(MapColor.QUARTZ).strength(0.1f, 0.8f).sound(BlockSoundSets.GRASS), p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));
    public static final Block BURNT_PAPER_BLOCK = registerOf("burnt_paper_block", create().mapColor(MapColor.STONE).strength(0.1f, 0.8f).sound(BlockSoundSets.GRASS));
    public static final Block FRAMED_PAPER_BLOCK = registerOf("framed_paper_block", create().mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASS).strength(0.1f, 0.8f).sound(BlockSoundSets.WOOD).ignitedByLava(), p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));
    public static final Block PAPER_WALL = woodenPane("paper_wall", ContextIntProviders.COOKING_TIME_WOOD_SLABS);
    public static final Block PAPER_DOOR = woodenDoor("paper_door", 0.1f, 0.8f, BlockSoundSets.WOOD, MapColor.QUARTZ, BlockSetType.DEFAULT_WOOD, ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL);
    public static final Block PAPER_TRAPDOOR = woodenTrapdoor("paper_trapdoor", 0.1f, 0.8f, BlockSoundSets.WOOD, MapColor.QUARTZ, BlockSetType.DEFAULT_WOOD, ContextIntProviders.COOKING_TIME_WOOD_SLABS);
    public static final Block PAPER_LAMP = registerOf("paper_lamp", PaperLampBlock::new, create().mapColor(MapColor.QUARTZ).strength(0.1f, 0.8f).sound(BlockSoundSets.GRASS).lightLevel((state) -> 15).instrument(NoteBlockInstrument.BASS), p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));

    // Plating
    public static final BSSWBundle IRON_PLATING = BSSWBundle.of("iron_plating", Blocks.IRON_BLOCK, MapColor.STONE).includeWall(false).register();
    public static final BSSWBundle GOLD_PLATING = BSSWBundle.of("gold_plating", Blocks.GOLD_BLOCK).includeWall(false).register();

    // Gates - chains - bars
    public static final Block IRON_GATE = registerCopy("iron_gate", properties -> new DoorBlock(BlockSetType.IRON, properties), Blocks.IRON_DOOR);
    public static final Block GOLDEN_GATE = registerCopy("golden_gate", properties -> new DoorBlock(BlockSetType.GOLD, properties), Blocks.IRON_DOOR);
    public static final Block GOLDEN_BARS = registerCopy("golden_bars", IronBarsBlock::new, Blocks.IRON_BARS, p -> p.sound(BlockSoundSets.METAL));
    public static final Block GOLDEN_CHAIN = registerCopy("golden_chain", ChainBlock::new, Blocks.IRON_CHAIN);

    // Lantern Blocks
    public static final Block LANTERN_BLOCK = registerCopy("lantern_block", Blocks.LANTERN, p -> p.pushReaction(PushReaction.PUSH_PULL));
    public static final Block SOUL_LANTERN_BLOCK = registerCopy("soul_lantern_block", Blocks.SOUL_LANTERN, p -> p.pushReaction(PushReaction.PUSH_PULL));
    public static final Block AMETHYST_LANTERN = registerCopy("amethyst_lantern", LanternBlock::new, Blocks.LANTERN);
    public static final Block AMETHYST_LANTERN_BLOCK = registerCopy("amethyst_lantern_block", Blocks.LANTERN, p -> p.pushReaction(PushReaction.PUSH_PULL));
    public static final Block REDSTONE_LANTERN = registerCopy("redstone_lantern", RedstoneLantern::new, Blocks.LANTERN, p -> p.lightLevel((state) -> 7));
    public static final Block REDSTONE_LANTERN_BLOCK = registerCopy("redstone_lantern_block", PoweredBlock::new, REDSTONE_LANTERN, p -> p.lightLevel((state) -> 7).pushReaction(PushReaction.PUSH_PULL));
    public static final Block SOUL_O_LANTERN = registerCopy("soul_o_lantern", CarvedPumpkinBlock::new, Blocks.JACK_O_LANTERN, p -> p.lightLevel((state) -> 10));
    public static final Block COPPER_JACK_O_LANTERN = registerCopy("copper_jack_o_lantern", CarvedPumpkinBlock::new, Blocks.JACK_O_LANTERN);
    public static final Block REDSTONE_O_LANTERN = registerCopy("redstone_o_lantern", RedstonePumpkinBlock::new, Blocks.JACK_O_LANTERN, p -> p.lightLevel((state) -> 7));
    public static final Block AMETHYST_LAMP = registerCopy("amethyst_lamp", AmethystLampBlock::new, Blocks.AMETHYST_BLOCK);

    // Barriers
    public static final Block CAUTION_BARRIER = registerOf("caution_barrier", Barrier::new, create().mapColor(MapColor.COLOR_YELLOW).strength(1.5F, 1200.0F).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops());
    public static final Block ROAD_BARRIER = registerOf("road_barrier", Barrier::new, create().mapColor(MapColor.STONE).strength(2.0F, 6.0F).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops());

    // Netherite Blocks
    public static final Block NETHERITE_STAIRS = stairs(Blocks.NETHERITE_BLOCK);
    public static final Block NETHERITE_SLAB = slab(Blocks.NETHERITE_BLOCK);

    // Other
    public static final Block PATH = registerCopy("path", (p) -> new PathBlock(Blocks.DIRT, p), Blocks.DIRT_PATH);
    public static final Block CHARCOAL_BLOCK = registerCopyWithItemProperties("charcoal_block", Blocks.COAL_BLOCK, p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_COAL_BLOCK));
    public static final Block SUGAR_BLOCK = registerOf("sugar_block", SimpleFallingBlock::new, create().mapColor(MapColor.QUARTZ).strength(0.5F).sound(BlockSoundSets.SAND));
    public static final Block ENDER_BLOCK = registerOf("ender_block", create().mapColor(MapColor.TERRACOTTA_GREEN).strength(5.0f, 6.0f));
    public static final Block ROTTEN_FLESH_BLOCK = registerOf("rotten_flesh_block", create().mapColor(MapColor.TERRACOTTA_RED).strength(0.5f).sound(BlockSoundSets.SLIME_BLOCK));
    public static final Block MEMBRANE_BLOCK = registerOf("membrane_block", create().mapColor(MapColor.TERRACOTTA_WHITE).strength(0.5f).sound(BlockSoundSets.SLIME_BLOCK));
    public static final Block NETHER_STAR_BLOCK = registerNetherStarBlock("nether_stars_block", NetherStarBlock::new, create().mapColor(MapColor.QUARTZ).strength(5.0f, 6.0f).requiresCorrectToolForDrops());
    public static final Block REDSTONE_SAND = registerCopy("redstone_sand", FallingRedstoneBlock::new, Blocks.SAND, p -> p.mapColor(MapColor.FIRE));
    public static final Block LOVE_BLOCK = registerOf("love_block", LoveBlock::new, create().mapColor(MapColor.COLOR_PINK).strength(2, 6.0f).requiresCorrectToolForDrops());
    public static final Block WEIGHT_STORAGE_CUBE = registerOf("weight_storage_cube", WeightStorageCubeBlock::new, create().mapColor(MapColor.METAL).strength(0.1f, 6.0f));
    public static final Block COMPANION_CUBE = registerOf("companion_cube", SimpleFallingBlock::new, create().mapColor(MapColor.METAL).strength(0.1F, 6.0F).sound(BlockSoundSets.STONE));
    public static final Block CAUTION_BLOCK = registerOf("caution_block", create().mapColor(MapColor.COLOR_ORANGE).strength(1.5f, 1200.0f).requiresCorrectToolForDrops());
    public static final Block STARS_BLOCK = registerOf("stars_block", create().mapColor(MapColor.COLOR_BLACK).strength(5.0f, 6.0f));

    // Legacy
    public static final Block LEGACY_SAPLING = registerLegacy("legacy_sapling", properties -> new SaplingBlock(BlockusTreeGrower.LEGACY_OAK, properties), createCopy(Blocks.OAK_SAPLING), p -> p.compostable(ContextIntProviders.COMPOSTABLE_LOW), "Indev");
    public static final PottedLargeBundle POTTED_LEGACY_TREE = PottedLargeBundle.register("potted_legacy_tree", BlockusBlocks.LEGACY_SAPLING);
    public static final Block POTTED_LEGACY_SAPLING = pottedPlant("potted_legacy_sapling", LEGACY_SAPLING);
    public static final Block LEGACY_FIRST_GRASS_BLOCK = registerLegacy("legacy_first_grass_block", createCopy(Blocks.GRASS_BLOCK), "Cave game");
    public static final Block LEGACY_GRASS_BLOCK = registerLegacy("legacy_grass_block", createCopy(Blocks.GRASS_BLOCK), "Pre-Classic");
    public static final Block LEGACY_LEAVES = registerLegacy("legacy_leaves", properties -> new TintedParticleLeavesBlock(0, properties), createCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_LIGHT_GREEN), "Classic 0.0.15a");
    public static final Block LEGACY_LOG = registerLegacy("legacy_log", RotatedPillarBlock::new, createCopy(Blocks.OAK_LOG), "Classic 0.0.14a");
    public static final Block LEGACY_BRICKS = registerLegacy("legacy_bricks", createCopy(Blocks.BRICKS), "Classic 0.26");
    public static final Block LEGACY_PLANKS = registerLegacy("legacy_planks", createCopy(Blocks.OAK_PLANKS), "Pre-Classic");
    public static final Block LEGACY_FIRST_COBBLESTONE = registerLegacy("legacy_first_cobblestone", createCopy(Blocks.COBBLESTONE), "Pre-Classic");
    public static final Block LEGACY_COBBLESTONE = registerLegacy("legacy_cobblestone", createCopy(Blocks.COBBLESTONE), "Classic 0.0.14a");
    public static final Block LEGACY_MOSSY_COBBLESTONE = registerLegacy("legacy_mossy_cobblestone", createCopy(Blocks.MOSSY_COBBLESTONE), "Classic 0.26");
    public static final Block LEGACY_GRAVEL = registerLegacy("legacy_gravel", properties -> new ColoredFallingBlock(new ColorRGBA(-8356741), properties), createCopy(Blocks.GRAVEL), "Classic 0.0.15a");
    public static final Block LEGACY_IRON_BLOCK = registerLegacy("legacy_iron_block", createCopy(Blocks.IRON_BLOCK), "Classic 0.26");
    public static final Block LEGACY_GOLD_BLOCK = registerLegacy("legacy_gold_block", createCopy(Blocks.GOLD_BLOCK), "Classic 0.26");
    public static final Block LEGACY_EXPLOSION_PROOF_GOLD_BLOCK = registerLegacy("legacy_explosion_proof_gold_block", createCopy(Blocks.GOLD_BLOCK).strength(5.0f, 6000.0f), "Classic 0.0.20a");
    public static final Block LEGACY_COAL_BLOCK = registerLegacy("legacy_coal_block", createCopy(Blocks.COAL_BLOCK), p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_COAL_BLOCK), "2.0 April Fool");
    public static final Block LEGACY_DIAMOND_BLOCK = registerLegacy("legacy_diamond_block", createCopy(Blocks.DIAMOND_BLOCK), "Indev");
    public static final Block LEGACY_LAPIS_BLOCK = registerLegacy("legacy_lapis_block", createCopy(Blocks.LAPIS_BLOCK), "Beta 1.2");
    public static final Block LEGACY_SPONGE = registerLegacy("legacy_sponge", SpongeBlock::new, createCopy(Blocks.SPONGE), "Classic 0.0.19a");
    public static final Block LEGACY_CRYING_OBSIDIAN = registerLegacy("legacy_crying_obsidian", createCopy(Blocks.CRYING_OBSIDIAN), "Beta 1.3 (texture)");
    public static final Block LEGACY_GLOWSTONE = registerLegacy("legacy_glowstone", createCopy(Blocks.GLOWSTONE), "Alpha 1.2.0");
    public static final Block LEGACY_STONECUTTER = registerLegacy("legacy_stonecutter", LegacyStonecutterBlock::new, createCopy(Blocks.COBBLESTONE).strength(1.5f, 17.5f), "PE Alpha");
    public static final Block LEGACY_GLOWING_OBSIDIAN = registerLegacy("legacy_glowing_obsidian", createCopy(BlockusBlocks.GLOWING_OBSIDIAN), "PE Alpha");
    public static final Block LEGACY_NETHER_REACTOR_CORE = registerLegacy("legacy_nether_reactor_core", create().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.5f, 6.0f).requiresCorrectToolForDrops(), "PE Alpha");
    public static final Block LEGACY_ROSE = registerLegacy("legacy_rose", properties -> new FlowerBlock(MobEffects.NIGHT_VISION, 5.0F, properties), createCopy(Blocks.POPPY), "Beta 1.8");
    public static final Block POTTED_LEGACY_ROSE = pottedPlant("potted_legacy_rose", LEGACY_ROSE);
    public static final Block LEGACY_BLUE_ROSE = registerLegacy("legacy_blue_rose", properties -> new FlowerBlock(MobEffects.NIGHT_VISION, 5.0F, properties), createCopy(Blocks.POPPY), "PE Alpha");
    public static final Block POTTED_LEGACY_BLUE_ROSE = pottedPlant("potted_legacy_blue_rose", LEGACY_BLUE_ROSE);


    // Colored Tiles
    /**
     * <p>Bicolor variants in {@link ColoredTilesBundle}.
     */
    public static final ColorBlockItemCollection COLORED_TILES = registerDyedBlocks(BlockusIds.COLORED_TILES, BlockBuilder::registerBlock, Blocks.CONCRETE);
    public static final Block RAINBOW_COLORED_TILES = registerCopy("rainbow_colored_tiles", HorizontalAxisBlock::new, Blocks.CONCRETE.lightBlue());

    public static void init() {

    }
}
