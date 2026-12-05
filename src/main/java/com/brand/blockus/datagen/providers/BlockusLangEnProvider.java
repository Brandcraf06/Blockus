package com.brand.blockus.datagen.providers;

import com.brand.blockus.itemgroups.BlockusItemGroups;
import com.brand.blockus.registry.content.BlockusBlocks;
import com.brand.blockus.registry.content.BlockusEntities;
import com.brand.blockus.registry.content.BlockusItems;
import com.brand.blockus.registry.content.bundles.*;
import com.brand.blockus.registry.effect.BlockusEffects;
import com.brand.blockus.registry.gamerule.BlockusGamerules;
import com.brand.blockus.utils.helper.WoodMaps;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WeatheringCopperCollection;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class BlockusLangEnProvider extends FabricLanguageProvider {
    public BlockusLangEnProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registriesFuture, TranslationBuilder translationBuilder) {

        translationBuilder.add(BlockusEffects.ASPHALT_SPRINT.value(), "Asphalt Sprint");
        translationBuilder.add(BlockusItemGroups.BLOCKUS_BUILDING_BLOCKS, "Building Blocks");
        translationBuilder.add(BlockusItemGroups.BLOCKUS_COLORED_BLOCKS, "Colored Blocks");
        translationBuilder.add(BlockusItemGroups.BLOCKUS_COLORED_TILES, "Colored Tiles");
        translationBuilder.add(BlockusItemGroups.BLOCKUS_NATURAL, "Natural");
        translationBuilder.add(BlockusItemGroups.BLOCKUS_FUNCTIONAL_BLOCKS, "Functional Blocks");
        translationBuilder.add(BlockusItemGroups.BLOCKUS_LEGACY_BLOCKS, "Legacy Blocks");
        translationBuilder.add("blockitem.blockus.when_stepped_on", "When stepped on:");
        translationBuilder.add("blockitem.blockus.legacy", "Legacy");
        translationBuilder.add(BlockusGamerules.BLOCKUS_CATEGORY.getDescriptionId().toLanguageKey("gamerule.category"), "Blockus");
        translationBuilder.add(BlockusGamerules.ENABLE_ASPHALT_SPRINT.getDescriptionId(), "Enable Asphalt Sprint");

        // Blaze
        addBssw(translationBuilder, BlockusBlocks.BLAZE_BRICKS, "Blaze Bricks");
        translationBuilder.add(BlockusBlocks.BLAZE_PILLAR, "Blaze Brick Pillar");
        translationBuilder.add(BlockusBlocks.BLAZE_LANTERN, "Blaze Lantern");

        // Sandstone
        addBssw(translationBuilder, BlockusBlocks.ROUGH_SANDSTONE, "Rough Sandstone");
        addBssw(translationBuilder, BlockusBlocks.SANDSTONE_BRICKS, "Sandstone Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_SANDSTONE_BRICKS, "Small Sandstone Bricks");
        translationBuilder.add(BlockusBlocks.SANDSTONE_PILLAR, "Sandstone Pillar");
        addBssw(translationBuilder, BlockusBlocks.ROUGH_RED_SANDSTONE, "Rough Red Sandstone");
        addBssw(translationBuilder, BlockusBlocks.RED_SANDSTONE_BRICKS, "Red Sandstone Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_RED_SANDSTONE_BRICKS, "Small Red Sandstone Bricks");
        translationBuilder.add(BlockusBlocks.RED_SANDSTONE_PILLAR, "Red Sandstone Pillar");
        addBssw(translationBuilder, BlockusBlocks.SOUL_SANDSTONE, "Soul Sandstone");
        addBssw(translationBuilder, BlockusBlocks.SMOOTH_SOUL_SANDSTONE, "Smooth Soul Sandstone");
        addBssw(translationBuilder, BlockusBlocks.ROUGH_SOUL_SANDSTONE, "Rough Soul Sandstone");
        addBssw(translationBuilder, BlockusBlocks.SOUL_SANDSTONE_BRICKS, "Soul Sandstone Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_SOUL_SANDSTONE_BRICKS, "Small Soul Sandstone Bricks");
        translationBuilder.add(BlockusBlocks.CUT_SOUL_SANDSTONE, "Cut Soul Sandstone");
        translationBuilder.add(BlockusBlocks.CUT_SOUL_SANDSTONE_SLAB, "Cut Soul Sandstone Slab");
        translationBuilder.add(BlockusBlocks.CHISELED_SOUL_SANDSTONE, "Chiseled Soul Sandstone");
        translationBuilder.add(BlockusBlocks.SOUL_SANDSTONE_PILLAR, "Soul Sandstone Pillar");
        translationBuilder.add(BlockusBlocks.LAPIS_DECORATED_SANDSTONE, "Lapis-Decorated Sandstone");
        translationBuilder.add(BlockusBlocks.LAPIS_DECORATED_RED_SANDSTONE, "Lapis-Decorated Red Sandstone");
        translationBuilder.add(BlockusBlocks.LAPIS_DECORATED_SOUL_SANDSTONE, "Lapis-Decorated Soul Sandstone");
        translationBuilder.add(BlockusBlocks.GOLD_DECORATED_SANDSTONE, "Gold-Decorated Sandstone");
        translationBuilder.add(BlockusBlocks.GOLD_DECORATED_RED_SANDSTONE, "Gold-Decorated Red Sandstone");
        translationBuilder.add(BlockusBlocks.GOLD_DECORATED_SOUL_SANDSTONE, "Gold-Decorated Soul Sandstone");

        // Paper Blocks
        translationBuilder.add(BlockusBlocks.PAPER_BLOCK, "Paper Block");
        translationBuilder.add(BlockusBlocks.BURNT_PAPER_BLOCK, "Burnt Paper Block");
        translationBuilder.add(BlockusBlocks.FRAMED_PAPER_BLOCK, "Framed Paper Block");
        translationBuilder.add(BlockusBlocks.PAPER_WALL, "Paper Wall");
        translationBuilder.add(BlockusBlocks.PAPER_DOOR, "Paper Door");
        translationBuilder.add(BlockusBlocks.PAPER_TRAPDOOR, "Paper Trapdoor");
        translationBuilder.add(BlockusBlocks.PAPER_LAMP, "Paper Lamp");

        // Dyed blocks
        addBssw(translationBuilder, BlockusBlocks.SHINGLES, "Shingles");
        translationBuilder.add(BlockusBlocks.RAINBOW_ASPHALT, "Rainbow Asphalt");
        for (DyeColor color : DyeColor.values()) {
            translationBuilder.add(BlockusBlocks.GLAZED_TERRACOTTA_PILLAR.blocks().pick(color), name(color.getName()) + " Glazed Terracotta Pillar");
            addDyedBlockStairsSlabWall(translationBuilder, BlockusBlocks.DYED_STONE_BRICKS, color, " Stone Bricks");
            addDyedBlockStairsSlab(translationBuilder, BlockusBlocks.DYED_SHINGLES, color, name(color.getName()) + " Shingles");
            addConcreteBricks(translationBuilder, BlockusBlocks.CONCRETE_BRICKS, color, name(color.getName()) + " Concrete Bricks");
            addAsphalt(translationBuilder, BlockusBlocks.ASPHALT, color, color == DyeColor.BLACK ? "Asphalt" : name(color.getName()) + " Asphalt");
            addWool(translationBuilder, BlockusBlocks.PATTERNED_WOOL, color, name(color.getName()) + " Patterned Wool");
            addWool(translationBuilder, BlockusBlocks.GINGHAM_WOOL, color, name(color.getName()) + " Gingham Wool");
        }
        addBssw(translationBuilder, BlockusBlocks.RAINBOW_WOOL, "Rainbow Wool");
        translationBuilder.add(BlockusBlocks.RAINBOW_CARPET, "Rainbow Carpet");
        translationBuilder.add(BlockusBlocks.RAINBOW_BED, "Rainbow Bed");

        // Basalt
        addBssw(translationBuilder, BlockusBlocks.ROUGH_BASALT, "Rough Basalt");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_BASALT_BRICKS, "Polished Basalt Bricks");
        translationBuilder.add(BlockusBlocks.CRACKED_POLISHED_BASALT_BRICKS, "Cracked Polished Basalt Bricks");
        translationBuilder.add(BlockusBlocks.POLISHED_BASALT_PILLAR, "Polished Basalt Pillar");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_POLISHED_BASALT_BRICKS, "Herringbone Polished Basalt Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_POLISHED_BASALT, "Chiseled Polished Basalt");
        translationBuilder.add(BlockusBlocks.POLISHED_BASALT_PRESSURE_PLATE, "Polished Basalt Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_BASALT_BUTTON, "Polished Basalt Button");

        // Prismarine
        translationBuilder.add(BlockusBlocks.DARK_PRISMARINE_PILLAR, "Dark Prismarine Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_DARK_PRISMARINE, "Chiseled Dark Prismarine");
        translationBuilder.add(BlockusBlocks.PRISMARINE_PILLAR, "Prismarine Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_PRISMARINE, "Chiseled Prismarine");
        addBssw(translationBuilder, BlockusBlocks.PRISMARINE_TILES, "Prismarine Tiles");

        // Blackstone
        addBssw(translationBuilder, BlockusBlocks.POLISHED_BLACKSTONE_TILES, "Polished Blackstone Tiles");
        addBssw(translationBuilder, BlockusBlocks.CRIMSON_WARTY_BLACKSTONE_BRICKS, "Crimson Warty Blackstone Bricks");
        addBssw(translationBuilder, BlockusBlocks.WARPED_WARTY_BLACKSTONE_BRICKS, "Warped Warty Blackstone Bricks");
        addBssw(translationBuilder, BlockusBlocks.LAVA_POLISHED_BLACKSTONE_BRICKS, "Lava Polished Blackstone Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_POLISHED_BLACKSTONE_BRICKS, "Herringbone Polished Blackstone Bricks");
        translationBuilder.add(BlockusBlocks.POLISHED_BLACKSTONE_PILLAR, "Polished Blackstone Pillar");
        translationBuilder.add(BlockusBlocks.POLISHED_BLACKSTONE_CIRCULAR_PAVING, "Polished Blackstone Circular Paving");
        translationBuilder.add(BlockusBlocks.CHISELED_LAVA_POLISHED_BLACKSTONE, "Chiseled Lava Polished Blackstone");
        translationBuilder.add(BlockusBlocks.STURDY_BLACKSTONE, "Sturdy Blackstone");
        translationBuilder.add(BlockusBlocks.BLACKSTONE_DOOR, "Blackstone Door");
        translationBuilder.add(BlockusBlocks.BLACKSTONE_TRAPDOOR, "Blackstone Trapdoor");
        translationBuilder.add(BlockusBlocks.GOLD_DECORATED_POLISHED_BLACKSTONE, "Gold-Decorated Polished Blackstone");

        // Colored Tiles
        translationBuilder.add("block.blockus.colored_tiles", "Colored Tiles");
        for (DyeColor color : DyeColor.values()) {
            translationBuilder.add(BlockusBlocks.COLORED_TILES.blocks().pick(color), name(color.getName()) + " Colored Tiles");
        }
        translationBuilder.add(BlockusBlocks.RAINBOW_COLORED_TILES, "Rainbow Colored Tiles");

        // Woods
        translationBuilder.add(BlockusBlocks.WHITE_OAK_SAPLING, "White Oak Sapling");
        translationBuilder.add(BlockusBlocks.POTTED_WHITE_OAK_SAPLING, "Potted White Oak Sapling");
        translationBuilder.add(BlockusBlocks.WHITE_OAK_LOG, "White Oak Log");
        translationBuilder.add(BlockusBlocks.STRIPPED_WHITE_OAK_LOG, "Stripped White Oak Log");
        translationBuilder.add(BlockusBlocks.WHITE_OAK_WOOD, "White Oak Wood");
        translationBuilder.add(BlockusBlocks.STRIPPED_WHITE_OAK_WOOD, "Stripped White Oak Wood");
        translationBuilder.add(BlockusBlocks.WHITE_OAK_LEAVES, "White Oak Leaves");
        addWoodBundle(translationBuilder, BlockusBlocks.WHITE_OAK, "White Oak Planks");
        addBoats(translationBuilder, BlockusEntities.WHITE_OAK_BOAT, BlockusItems.WHITE_OAK_BOAT, "White Oak Boat");
        addBoats(translationBuilder, BlockusEntities.WHITE_OAK_CHEST_BOAT, BlockusItems.WHITE_OAK_CHEST_BOAT, "White Oak Boat with Chest");
        addWoodBundle(translationBuilder, BlockusBlocks.RAW_BAMBOO, "Raw Bamboo Planks");
        addBoats(translationBuilder, BlockusEntities.RAW_BAMBOO_RAFT, BlockusItems.RAW_BAMBOO_RAFT, "Raw Bamboo Raft");
        addBoats(translationBuilder, BlockusEntities.RAW_BAMBOO_CHEST_RAFT, BlockusItems.RAW_BAMBOO_CHEST_RAFT, "Raw Bamboo Raft with Chest");
        addWoodBundle(translationBuilder, BlockusBlocks.CHARRED, "Charred Planks");
        addBoats(translationBuilder, BlockusEntities.CHARRED_BOAT, BlockusItems.CHARRED_BOAT, "Charred Boat");
        addBoats(translationBuilder, BlockusEntities.CHARRED_CHEST_BOAT, BlockusItems.CHARRED_CHEST_BOAT, "Charred Boat with Chest");

        // Small log
        for (var entry : BlockusBlocks.SMALL_LOGS.bundle().entrySet()) {
            String suffix = (entry.getKey().equals(WoodMaps.CRIMSON.getId()) || entry.getKey().equals(WoodMaps.WARPED.getId())) ? " Stems" : " Logs";
            translationBuilder.add(entry.getValue(), "Small " + name(entry.getKey()) + suffix);
        }

        // Wooden Posts
        for (var entry : BlockusBlocks.WOODEN_POST.woodMap().entrySet()) {
            addWoodenPost(translationBuilder, entry.getValue(), name(entry.getKey().getId()) + " Post");
        }

        // Mosaics
        for (var entry : BlockusBlocks.WOODEN_MOSAIC.bundle().entrySet()) {
            addBssw(translationBuilder, entry.getValue(), name(entry.getKey()) + " Mosaic");
        }

        // Mossy Planks
        for (var entry : BlockusBlocks.MOSSY_PLANKS.bundle().entrySet()) {
            if (entry.getKey().equals(WoodMaps.CHARRED.getId())) {
                addWoodenBss(translationBuilder, entry.getValue(), "Mossy " + name(entry.getKey()) + " Planks");
            } else {
                addBssw(translationBuilder, entry.getValue(), "Mossy " + name(entry.getKey()) + " Planks");
            }
        }

        // Herringbone Planks
        for (var entry : BlockusBlocks.HERRINGBONE_PLANKS.bundle().entrySet()) {
            translationBuilder.add(entry.getValue(), "Herringbone " + name(entry.getKey()) + " Planks");
        }

        // Timber Frames, Lattices & Wooden Grates
        for (var entry : BlockusBlocks.TIMBER_FRAME.woodMap().entrySet()) {
            addTimberFrame(translationBuilder, entry.getValue(), name(entry.getKey().getId()));
        }
        translationBuilder.add(BlockusBlocks.WOODEN_FRAME, "Wooden Frame");

        // Netherrack
        addBssw(translationBuilder, BlockusBlocks.POLISHED_NETHERRACK, "Polished Netherrack");
        addBssw(translationBuilder, BlockusBlocks.NETHERRACK_BRICKS, "Netherrack Bricks");

        // Stone
        addBssw(translationBuilder, BlockusBlocks.COBBLESTONE_BRICKS, "Cobblestone Bricks");
        addBssw(translationBuilder, BlockusBlocks.MOSSY_COBBLESTONE_BRICKS, "Mossy Cobblestone Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_STONE, "Chiseled Stone");
        addBssw(translationBuilder, BlockusBlocks.STONE_TILES, "Stone Tiles");
        translationBuilder.add(BlockusBlocks.STONE_BRICK_PILLAR, "Stone Brick Pillar");
        translationBuilder.add(BlockusBlocks.SMOOTH_STONE_STAIRS, "Smooth Stone Stairs");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_STONE_BRICKS, "Herringbone Stone Bricks");
        translationBuilder.add(BlockusBlocks.STURDY_STONE, "Sturdy Stone");
        translationBuilder.add(BlockusBlocks.STONE_DOOR, "Stone Door");
        translationBuilder.add(BlockusBlocks.STONE_TRAPDOOR, "Stone Trapdoor");

        // Purpur
        addBssw(translationBuilder, BlockusBlocks.PURPUR_BRICKS, "Purpur Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_PURPUR_BRICKS, "Small Purpur Bricks");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_PURPUR, "Polished Purpur");
        addBssw(translationBuilder, BlockusBlocks.PURPUR_SQUARES, "Purpur Squares");
        translationBuilder.add(BlockusBlocks.PURPUR_LINES, "Purpur Lines");
        translationBuilder.add(BlockusBlocks.CHISELED_PURPUR, "Chiseled Purpur");

        addBssw(translationBuilder, BlockusBlocks.PHANTOM_PURPUR_BLOCK, "Phantom Purpur Block");
        addBssw(translationBuilder, BlockusBlocks.PHANTOM_PURPUR_BRICKS, "Phantom Purpur Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_PHANTOM_PURPUR_BRICKS, "Small Phantom Purpur Bricks");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_PHANTOM_PURPUR, "Polished Phantom Purpur");
        addBssw(translationBuilder, BlockusBlocks.PHANTOM_PURPUR_SQUARES, "Phantom Purpur Squares");
        translationBuilder.add(BlockusBlocks.CHISELED_PHANTOM_PURPUR, "Chiseled Phantom Purpur");
        translationBuilder.add(BlockusBlocks.PHANTOM_PURPUR_PILLAR, "Phantom Purpur Pillar");
        translationBuilder.add(BlockusBlocks.PHANTOM_PURPUR_LINES, "Phantom Purpur Lines");
        translationBuilder.add(BlockusBlocks.PURPUR_DECORATED_END_STONE, "Purpur-Decorated End Stone");
        translationBuilder.add(BlockusBlocks.PHANTOM_PURPUR_DECORATED_END_STONE, "Phantom Purpur-Decorated End Stone");
        addBssw(translationBuilder, BlockusBlocks.END_TILES, "End Tiles");

        // Nether Brick
        addBssw(translationBuilder, BlockusBlocks.NETHER_TILES, "Nether Tiles");
        translationBuilder.add(BlockusBlocks.NETHER_BRICK_PILLAR, "Nether Brick Pillar");
        translationBuilder.add(BlockusBlocks.RED_NETHER_BRICK_PILLAR, "Red Nether Brick Pillar");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_NETHER_BRICKS, "Polished Nether Bricks");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_RED_NETHER_BRICKS, "Polished Red Nether Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_NETHER_BRICKS, "Herringbone Nether Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_RED_NETHER_BRICKS, "Herringbone Red Nether Bricks");

        addBssw(translationBuilder, BlockusBlocks.CHARRED_NETHER_BRICKS, "Charred Nether Bricks");
        translationBuilder.add(BlockusBlocks.CHARRED_NETHER_BRICK_PILLAR, "Charred Nether Brick Pillar");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_CHARRED_NETHER_BRICKS, "Polished Charred Nether Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_CHARRED_NETHER_BRICKS, "Herringbone Charred Nether Bricks");

        addBssw(translationBuilder, BlockusBlocks.TEAL_NETHER_BRICKS, "Teal Nether Bricks");
        translationBuilder.add(BlockusBlocks.TEAL_NETHER_BRICK_PILLAR, "Teal Nether Brick Pillar");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_TEAL_NETHER_BRICKS, "Polished Teal Nether Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_TEAL_NETHER_BRICKS, "Herringbone Teal Nether Bricks");

        // Quartz
        addBssw(translationBuilder, BlockusBlocks.QUARTZ_TILES, "Quartz Tiles");

        // Andesite, Diorite & Granite
        addBssw(translationBuilder, BlockusBlocks.ANDESITE_BRICKS, "Andesite Bricks");
        addBssw(translationBuilder, BlockusBlocks.DIORITE_BRICKS, "Diorite Bricks");
        addBssw(translationBuilder, BlockusBlocks.GRANITE_BRICKS, "Granite Bricks");
        translationBuilder.add(BlockusBlocks.CRACKED_ANDESITE_BRICKS, "Cracked Andesite Bricks");
        translationBuilder.add(BlockusBlocks.CRACKED_DIORITE_BRICKS, "Cracked Diorite Bricks");
        translationBuilder.add(BlockusBlocks.CRACKED_GRANITE_BRICKS, "Cracked Granite Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_ANDESITE_BRICKS, "Chiseled Andesite Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_DIORITE_BRICKS, "Chiseled Diorite Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_GRANITE_BRICKS, "Chiseled Granite Bricks");
        translationBuilder.add(BlockusBlocks.POLISHED_ANDESITE_PILLAR, "Polished Andesite Pillar");
        translationBuilder.add(BlockusBlocks.POLISHED_DIORITE_PILLAR, "Polished Diorite Pillar");
        translationBuilder.add(BlockusBlocks.POLISHED_GRANITE_PILLAR, "Polished Granite Pillar");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_ANDESITE_BRICKS, "Herringbone Andesite Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_DIORITE_BRICKS, "Herringbone Diorite Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_GRANITE_BRICKS, "Herringbone Granite Bricks");

        // Caution & Road Barriers
        translationBuilder.add(BlockusBlocks.CAUTION_BLOCK, "Caution Block");
        translationBuilder.add(BlockusBlocks.CAUTION_BARRIER, "Caution Barrier");
        translationBuilder.add(BlockusBlocks.ROAD_BARRIER, "Road Barrier");

        // Bricks
        addBssw(translationBuilder, BlockusBlocks.LAVA_BRICKS, "Lava Bricks");
        addBssw(translationBuilder, BlockusBlocks.WATER_BRICKS, "Water Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_LAVA_BRICKS, "Chiseled Lava Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_WATER_BRICKS, "Chiseled Water Bricks");
        addBssw(translationBuilder, BlockusBlocks.SOAKED_BRICKS, "Soaked Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_SOAKED_BRICKS, "Herringbone Soaked Bricks");
        addBssw(translationBuilder, BlockusBlocks.SANDY_BRICKS, "Sandy Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_SANDY_BRICKS, "Herringbone Sandy Bricks");
        addBssw(translationBuilder, BlockusBlocks.CHARRED_BRICKS, "Charred Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_CHARRED_BRICKS, "Herringbone Charred Bricks");
        addBssw(translationBuilder, BlockusBlocks.LARGE_BRICKS, "Large Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_BRICKS, "Herringbone Bricks");
        addBssw(translationBuilder, BlockusBlocks.HONEYCOMB_BRICKS, "Honeycomb Bricks");

        // Resin Bricks
        addBssw(translationBuilder, BlockusBlocks.LARGE_RESIN_BRICKS, "Large Resin Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_RESIN_BRICKS, "Herringbone Resin Bricks");
        translationBuilder.add(BlockusBlocks.RESIN_BRICK_PILLAR, "Resin Brick Pillar");


        // Glass
        translationBuilder.add(BlockusBlocks.RAINBOW_GLASS, "Rainbow Glass");
        translationBuilder.add(BlockusBlocks.RAINBOW_GLASS_PANE, "Rainbow Glass Pane");
        translationBuilder.add(BlockusBlocks.BEVELED_GLASS, "Beveled Glass");
        for (DyeColor color : DyeColor.values()) {
            translationBuilder.add(BlockusBlocks.STAINED_BEVELED_GLASS.blocks().pick(color), name(color.getName()) + " Beveled Glass");
            translationBuilder.add(BlockusBlocks.STAINED_BEVELED_GLASS_PANE.blocks().pick(color), name(color.getName()) + " Beveled Glass Pane");
        }
        translationBuilder.add(BlockusBlocks.RAINBOW_BEVELED_GLASS, "Rainbow Beveled Glass");
        translationBuilder.add(BlockusBlocks.BEVELED_GLASS_PANE, "Beveled Glass Pane");
        translationBuilder.add(BlockusBlocks.RAINBOW_BEVELED_GLASS_PANE, "Rainbow Beveled Glass Pane");
        translationBuilder.add(BlockusBlocks.TINTED_BEVELED_GLASS, "Tinted Beveled Glass");

        // Magma
        addBssw(translationBuilder, BlockusBlocks.MAGMA_BRICKS, "Magma Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_MAGMA_BRICKS, "Small Magma Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_MAGMA_BRICKS, "Chiseled Magma Bricks");
        translationBuilder.add(BlockusBlocks.FROZEN_MAGMA_BLOCK, "Frozen Magma Block");

        // End Stone
        addBssw(translationBuilder, BlockusBlocks.POLISHED_END_STONE, "Polished End Stone");
        addBssw(translationBuilder, BlockusBlocks.SMALL_END_STONE_BRICKS, "Small End Stone Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_END_STONE_BRICKS, "Chiseled End Stone Bricks");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_END_STONE_BRICKS, "Herringbone End Stone Bricks");
        translationBuilder.add(BlockusBlocks.CRACKED_END_STONE_BRICKS, "Cracked End Stone Bricks");
        translationBuilder.add(BlockusBlocks.END_STONE_PILLAR, "End Stone Pillar");

        // Obsidian
        addBssw(translationBuilder, BlockusBlocks.OBSIDIAN_BRICKS, "Obsidian Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_OBSIDIAN_BRICKS, "Small Obsidian Bricks");
        translationBuilder.add(BlockusBlocks.CRACKED_OBSIDIAN_BRICKS, "Cracked Obsidian Bricks");
        translationBuilder.add(BlockusBlocks.OBSIDIAN_PILLAR, "Obsidian Pillar");
        translationBuilder.add(BlockusBlocks.OBSIDIAN_CIRCULAR_PAVING, "Obsidian Circular Paving");
        translationBuilder.add(BlockusBlocks.OBSIDIAN_DOOR, "Obsidian Door");
        translationBuilder.add(BlockusBlocks.OBSIDIAN_TRAPDOOR, "Obsidian Trapdoor");
        translationBuilder.add(BlockusBlocks.OBSIDIAN_PRESSURE_PLATE, "Obsidian Pressure Plate");
        translationBuilder.add(BlockusBlocks.GLOWING_OBSIDIAN, "Glowing Obsidian");
        // Crying Obsidian
        addBssw(translationBuilder, BlockusBlocks.CRYING_OBSIDIAN_BRICKS, "Crying Obsidian Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_CRYING_OBSIDIAN_BRICKS, "Small Crying Obsidian Bricks");
        translationBuilder.add(BlockusBlocks.CRACKED_CRYING_OBSIDIAN_BRICKS, "Cracked Crying Obsidian Bricks");
        translationBuilder.add(BlockusBlocks.CRYING_OBSIDIAN_PILLAR, "Crying Obsidian Pillar");
        translationBuilder.add(BlockusBlocks.CRYING_OBSIDIAN_CIRCULAR_PAVING, "Crying Obsidian Circular Paving");
        translationBuilder.add(BlockusBlocks.CRYING_OBSIDIAN_DOOR, "Crying Obsidian Door");
        translationBuilder.add(BlockusBlocks.CRYING_OBSIDIAN_TRAPDOOR, "Crying Obsidian Trapdoor");

        // Limestone
        addBssw(translationBuilder, BlockusBlocks.LIMESTONE, "Limestone");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_LIMESTONE, "Polished Limestone");
        addBssw(translationBuilder, BlockusBlocks.LIMESTONE_BRICKS, "Limestone Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_LIMESTONE_BRICKS, "Small Limestone Bricks");
        addBssw(translationBuilder, BlockusBlocks.LIMESTONE_TILES, "Limestone Tiles");
        addBssw(translationBuilder, BlockusBlocks.LIMESTONE_SQUARES, "Limestone Squares");
        translationBuilder.add(BlockusBlocks.LIMESTONE_PILLAR, "Limestone Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_LIMESTONE, "Chiseled Limestone");
        translationBuilder.add(BlockusBlocks.CHISELED_LIMESTONE_PILLAR, "Chiseled Limestone Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_LIMESTONE_BRICKS, "Chiseled Limestone Bricks");
        translationBuilder.add(BlockusBlocks.LIMESTONE_LINES, "Limestone Lines");

        // Marble
        addBssw(translationBuilder, BlockusBlocks.MARBLE, "Marble");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_MARBLE, "Polished Marble");
        addBssw(translationBuilder, BlockusBlocks.MARBLE_BRICKS, "Marble Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_MARBLE_BRICKS, "Small Marble Bricks");
        addBssw(translationBuilder, BlockusBlocks.MARBLE_TILES, "Marble Tiles");
        addBssw(translationBuilder, BlockusBlocks.MARBLE_SQUARES, "Marble Squares");
        translationBuilder.add(BlockusBlocks.MARBLE_PILLAR, "Marble Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_MARBLE, "Chiseled Marble");
        translationBuilder.add(BlockusBlocks.CHISELED_MARBLE_PILLAR, "Chiseled Marble Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_MARBLE_BRICKS, "Chiseled Marble Bricks");
        translationBuilder.add(BlockusBlocks.MARBLE_LINES, "Marble Lines");

        // Bluestone
        addBssw(translationBuilder, BlockusBlocks.BLUESTONE, "Bluestone");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_BLUESTONE, "Polished Bluestone");
        addBssw(translationBuilder, BlockusBlocks.BLUESTONE_BRICKS, "Bluestone Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_BLUESTONE_BRICKS, "Small Bluestone Bricks");
        addBssw(translationBuilder, BlockusBlocks.BLUESTONE_TILES, "Bluestone Tiles");
        addBssw(translationBuilder, BlockusBlocks.BLUESTONE_SQUARES, "Bluestone Squares");
        translationBuilder.add(BlockusBlocks.BLUESTONE_PILLAR, "Bluestone Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_BLUESTONE, "Chiseled Bluestone");
        translationBuilder.add(BlockusBlocks.CHISELED_BLUESTONE_PILLAR, "Chiseled Bluestone Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_BLUESTONE_BRICKS, "Chiseled Bluestone Bricks");
        translationBuilder.add(BlockusBlocks.BLUESTONE_LINES, "Bluestone Lines");

        // Viridite
        addBssw(translationBuilder, BlockusBlocks.VIRIDITE, "Viridite");
        addBssw(translationBuilder, BlockusBlocks.POLISHED_VIRIDITE, "Polished Viridite");
        addBssw(translationBuilder, BlockusBlocks.VIRIDITE_BRICKS, "Viridite Bricks");
        addBssw(translationBuilder, BlockusBlocks.SMALL_VIRIDITE_BRICKS, "Small Viridite Bricks");
        addBssw(translationBuilder, BlockusBlocks.VIRIDITE_TILES, "Viridite Tiles");
        addBssw(translationBuilder, BlockusBlocks.VIRIDITE_SQUARES, "Viridite Squares");
        translationBuilder.add(BlockusBlocks.VIRIDITE_PILLAR, "Viridite Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_VIRIDITE, "Chiseled Viridite");
        translationBuilder.add(BlockusBlocks.CHISELED_VIRIDITE_PILLAR, "Chiseled Viridite Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_VIRIDITE_BRICKS, "Chiseled Viridite Bricks");
        translationBuilder.add(BlockusBlocks.VIRIDITE_LINES, "Viridite Lines");

        // Circular Pavings
        translationBuilder.add(BlockusBlocks.STONE_CIRCULAR_PAVING, "Stone Circular Paving");
        translationBuilder.add(BlockusBlocks.ANDESITE_CIRCULAR_PAVING, "Andesite Circular Paving");
        translationBuilder.add(BlockusBlocks.DIORITE_CIRCULAR_PAVING, "Diorite Circular Paving");
        translationBuilder.add(BlockusBlocks.GRANITE_CIRCULAR_PAVING, "Granite Circular Paving");
        translationBuilder.add(BlockusBlocks.MARBLE_CIRCULAR_PAVING, "Marble Circular Paving");
        translationBuilder.add(BlockusBlocks.LIMESTONE_CIRCULAR_PAVING, "Limestone Circular Paving");
        translationBuilder.add(BlockusBlocks.BLUESTONE_CIRCULAR_PAVING, "Bluestone Circular Paving");
        translationBuilder.add(BlockusBlocks.VIRIDITE_CIRCULAR_PAVING, "Viridite Circular Paving");
        translationBuilder.add(BlockusBlocks.QUARTZ_CIRCULAR_PAVING, "Quartz Circular Paving");
        translationBuilder.add(BlockusBlocks.NETHERRACK_CIRCULAR_PAVING, "Netherrack Circular Paving");
        translationBuilder.add(BlockusBlocks.POLISHED_BASALT_CIRCULAR_PAVING, "Polished Basalt Circular Paving");
        translationBuilder.add(BlockusBlocks.PRISMARINE_CIRCULAR_PAVING, "Prismarine Circular Paving");

        // Rainbow
        translationBuilder.add(BlockusBlocks.RAINBOW_ROSE, "Rainbow Rose");
        translationBuilder.add(BlockusBlocks.POTTED_RAINBOW_ROSE, "Potted Rainbow Rose");
        addBssw(translationBuilder, BlockusBlocks.RAINBOW_BRICKS, "Rainbow Bricks");
        translationBuilder.add(BlockusBlocks.RAINBOW_PETALS, "Rainbow Petals");
        translationBuilder.add(BlockusBlocks.RAINBOW_BLOCK, "Rainbow Block");
        translationBuilder.add(BlockusBlocks.RAINBOW_GLOWSTONE, "Rainbow Glowstone");

        // Redstone Lamps
        translationBuilder.add(BlockusBlocks.RAINBOW_LAMP, "Rainbow Lamp");
        translationBuilder.add(BlockusBlocks.LIT_RAINBOW_LAMP, "Lit Rainbow Lamp");
        translationBuilder.add(BlockusBlocks.LIT_REDSTONE_LAMP, "Lit Redstone Lamp");

        for (DyeColor color : DyeColor.values()) {
            translationBuilder.add(BlockusBlocks.DYED_REDSTONE_LAMP.blocks().pick(color), name(color.getName()) + " Redstone Lamp");
            translationBuilder.add(BlockusBlocks.DYED_LIT_REDSTONE_LAMP.blocks().pick(color), "Lit " + name(color.getName()) + " Redstone Lamp");
        }

        // Food Crates
        translationBuilder.add(BlockusBlocks.COD_CRATE, "Cod Crate");
        translationBuilder.add(BlockusBlocks.SALMON_CRATE, "Salmon Crate");
        translationBuilder.add(BlockusBlocks.PUFFERFISH_CRATE, "Pufferfish Crate");
        translationBuilder.add(BlockusBlocks.TROPICAL_FISH_CRATE, "Tropical Fish Crate");
        translationBuilder.add(BlockusBlocks.APPLE_CRATE, "Apple Crate");
        translationBuilder.add(BlockusBlocks.GOLDEN_APPLE_CRATE, "Golden Apple Crate");
        translationBuilder.add(BlockusBlocks.POTATO_CRATE, "Potato Crate");
        translationBuilder.add(BlockusBlocks.CARROT_CRATE, "Carrot Crate");
        translationBuilder.add(BlockusBlocks.GOLDEN_CARROT_CRATE, "Golden Carrot Crate");
        translationBuilder.add(BlockusBlocks.BEETROOT_CRATE, "Beetroot Crate");
        translationBuilder.add(BlockusBlocks.SWEET_BERRIES_CRATE, "Sweet Berries Crate");
        translationBuilder.add(BlockusBlocks.GLOW_BERRIES_CRATE, "Glow Berries Crate");
        translationBuilder.add(BlockusBlocks.BREAD_BOX, "Bread Box");

        // Hedges
        translationBuilder.add(BlockusBlocks.OAK_HEDGE, "Oak Hedge");
        translationBuilder.add(BlockusBlocks.SPRUCE_HEDGE, "Spruce Hedge");
        translationBuilder.add(BlockusBlocks.BIRCH_HEDGE, "Birch Hedge");
        translationBuilder.add(BlockusBlocks.JUNGLE_HEDGE, "Jungle Hedge");
        translationBuilder.add(BlockusBlocks.ACACIA_HEDGE, "Acacia Hedge");
        translationBuilder.add(BlockusBlocks.DARK_OAK_HEDGE, "Dark Oak Hedge");
        translationBuilder.add(BlockusBlocks.MANGROVE_HEDGE, "Mangrove Hedge");
        translationBuilder.add(BlockusBlocks.CHERRY_HEDGE, "Cherry Hedge");
        translationBuilder.add(BlockusBlocks.PALE_OAK_HEDGE, "Pale Oak Hedge");
        translationBuilder.add(BlockusBlocks.RED_POPLAR_HEDGE, "Red Poplar Hedge");
        translationBuilder.add(BlockusBlocks.ORANGE_POPLAR_HEDGE, "Orange Poplar Hedge");
        translationBuilder.add(BlockusBlocks.YELLOW_POPLAR_HEDGE, "Yellow Poplar Hedge");
        translationBuilder.add(BlockusBlocks.WHITE_OAK_HEDGE, "White Oak Hedge");
        translationBuilder.add(BlockusBlocks.AZALEA_HEDGE, "Azalea Hedge");
        translationBuilder.add(BlockusBlocks.FLOWERING_AZALEA_HEDGE, "Flowering Azalea Hedge");
        translationBuilder.add(BlockusBlocks.MOSS_HEDGE, "Moss Hedge");
        translationBuilder.add(BlockusBlocks.PALE_MOSS_HEDGE, "Pale Moss Hedge");
        translationBuilder.add(BlockusBlocks.WARPED_HEDGE, "Warped Hedge");
        translationBuilder.add(BlockusBlocks.CRIMSON_HEDGE, "Crimson Hedge");

        // Neons
        for (DyeColor color : DyeColor.values()) {
            translationBuilder.add(BlockusBlocks.NEON.blocks().pick(color), name(color.getName()) + " Neon");
        }
        translationBuilder.add(BlockusBlocks.RAINBOW_NEON, "Rainbow Neon");

        // Futurneo Blocks
        for (DyeColor color : DyeColor.values()) {
            translationBuilder.add(BlockusBlocks.FUTURNEO_BLOCK.blocks().pick(color), name(color.getName()) + " Futurneo Block");
        }
        translationBuilder.add(BlockusBlocks.GRAY_BRIGHT_FUTURNEO_BLOCK, "Gray Bright Futurneo Block");
        translationBuilder.add(BlockusBlocks.RAINBOW_FUTURNEO_BLOCK, "Rainbow Futurneo Block");

        // Large flower pot
        translationBuilder.add(BlockusBlocks.LARGE_FLOWER_POT, "Large Flower Pot");
        translationBuilder.add(BlockusBlocks.POTTED_ROSE_BUSH.block(), "Potted Rose Bush");
        translationBuilder.add(BlockusBlocks.POTTED_LILAC.block(), "Potted Lilac");
        translationBuilder.add(BlockusBlocks.POTTED_PEONY.block(), "Potted Peony");
        translationBuilder.add(BlockusBlocks.POTTED_LARGE_FERN.block(), "Potted Large Fern");
        translationBuilder.add(BlockusBlocks.POTTED_OAK.block(), "Potted Oak");
        translationBuilder.add(BlockusBlocks.POTTED_SPRUCE.block(), "Potted Spruce");
        translationBuilder.add(BlockusBlocks.POTTED_BIRCH.block(), "Potted Birch");
        translationBuilder.add(BlockusBlocks.POTTED_JUNGLE.block(), "Potted Jungle");
        translationBuilder.add(BlockusBlocks.POTTED_ACACIA.block(), "Potted Acacia");
        translationBuilder.add(BlockusBlocks.POTTED_DARK_OAK.block(), "Potted Dark Oak");
        translationBuilder.add(BlockusBlocks.POTTED_MANGROVE.block(), "Potted Mangrove");
        translationBuilder.add(BlockusBlocks.POTTED_CHERRY_BLOSSOM.block(), "Potted Cherry Blossom");
        translationBuilder.add(BlockusBlocks.POTTED_PALE_OAK.block(), "Potted Pale Oak");
        translationBuilder.add(BlockusBlocks.POTTED_POPLAR.block(), "Potted Poplar");
        translationBuilder.add(BlockusBlocks.POTTED_WHITE_OAK.block(), "Potted White Oak");
        translationBuilder.add(BlockusBlocks.POTTED_HUGE_RED_MUSHROOM.block(), "Potted Huge Red Mushroom");
        translationBuilder.add(BlockusBlocks.POTTED_HUGE_BROWN_MUSHROOM.block(), "Potted Huge Brown Mushroom");
        translationBuilder.add(BlockusBlocks.POTTED_HUGE_CRIMSON_FUNGUS.block(), "Potted Huge Crimson Fungus");
        translationBuilder.add(BlockusBlocks.POTTED_HUGE_WARPED_FUNGUS.block(), "Potted Huge Warped Fungus");
        translationBuilder.add(BlockusBlocks.POTTED_CACTUS_LARGE.block(), "Large Potted Cactus");
        translationBuilder.add(BlockusBlocks.POTTED_BAMBOO_LARGE.block(), "Large Potted Bamboo");
        translationBuilder.add(BlockusBlocks.POTTED_AZALEA_LARGE.block(), "Large Potted Azalea");
        translationBuilder.add(BlockusBlocks.POTTED_FLOWERING_AZALEA_LARGE.block(), "Large Potted Flowering Azalea");
        translationBuilder.add(BlockusBlocks.POTTED_PITCHER_PLANT.block(), "Potted Pitcher Plant");

        // Thatch
        addBssw(translationBuilder, BlockusBlocks.THATCH, "Thatch");

        // PLatings
        addBssw(translationBuilder, BlockusBlocks.IRON_PLATING, "Iron Plating");
        addBssw(translationBuilder, BlockusBlocks.GOLD_PLATING, "Gold Plating");

        // Gates, Chains, Bars
        translationBuilder.add(BlockusBlocks.IRON_GATE, "Iron Gate");
        translationBuilder.add(BlockusBlocks.GOLDEN_GATE, "Golden Gate");
        translationBuilder.add(BlockusBlocks.GOLDEN_CHAIN, "Golden Chain");
        translationBuilder.add(BlockusBlocks.GOLDEN_BARS, "Golden Bars");

        // Lanterns
        translationBuilder.add(BlockusBlocks.LANTERN_BLOCK, "Lantern Block");
        translationBuilder.add(BlockusBlocks.SOUL_LANTERN_BLOCK, "Soul Lantern Block");
        translationBuilder.add(BlockusBlocks.SOUL_O_LANTERN, "Soul o'Lantern");
        translationBuilder.add(BlockusBlocks.COPPER_JACK_O_LANTERN, "Copper Jack o'Lantern");
        translationBuilder.add(BlockusBlocks.AMETHYST_LANTERN, "Amethyst Lantern");
        translationBuilder.add(BlockusBlocks.AMETHYST_LANTERN_BLOCK, "Amethyst Lantern Block");
        translationBuilder.add(BlockusBlocks.REDSTONE_LANTERN, "Redstone Lantern");
        translationBuilder.add(BlockusBlocks.REDSTONE_LANTERN_BLOCK, "Redstone Lantern Block");
        translationBuilder.add(BlockusBlocks.REDSTONE_O_LANTERN, "Redstone o'Lantern");

        // Pressure plates & Buttons
        translationBuilder.add(BlockusBlocks.POLISHED_ANDESITE_PRESSURE_PLATE, "Polished Andesite Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_ANDESITE_BUTTON, "Polished Andesite Button");
        translationBuilder.add(BlockusBlocks.POLISHED_GRANITE_PRESSURE_PLATE, "Polished Granite Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_GRANITE_BUTTON, "Polished Granite Button");
        translationBuilder.add(BlockusBlocks.POLISHED_DIORITE_PRESSURE_PLATE, "Polished Diorite Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_DIORITE_BUTTON, "Polished Diorite Button");
        translationBuilder.add(BlockusBlocks.LIMESTONE_PRESSURE_PLATE, "Limestone Pressure Plate");
        translationBuilder.add(BlockusBlocks.LIMESTONE_BUTTON, "Limestone Button");
        translationBuilder.add(BlockusBlocks.MARBLE_PRESSURE_PLATE, "Marble Pressure Plate");
        translationBuilder.add(BlockusBlocks.MARBLE_BUTTON, "Marble Button");
        translationBuilder.add(BlockusBlocks.BLUESTONE_PRESSURE_PLATE, "Bluestone Pressure Plate");
        translationBuilder.add(BlockusBlocks.BLUESTONE_BUTTON, "Bluestone Button");
        translationBuilder.add(BlockusBlocks.VIRIDITE_PRESSURE_PLATE, "Viridite Pressure Plate");
        translationBuilder.add(BlockusBlocks.VIRIDITE_BUTTON, "Viridite Button");
        translationBuilder.add(BlockusBlocks.POLISHED_NETHERRACK_PRESSURE_PLATE, "Polished Netherrack Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_NETHERRACK_BUTTON, "Polished Netherrack Button");
        translationBuilder.add(BlockusBlocks.POLISHED_END_STONE_PRESSURE_PLATE, "Polished End Stone Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_END_STONE_BUTTON, "Polished End Stone Button");

        // Snow & Ice
        translationBuilder.add(BlockusBlocks.CHISELED_SNOW_BRICKS, "Chiseled Snow Bricks");
        translationBuilder.add(BlockusBlocks.SNOW_PILLAR, "Snow Pillar");
        translationBuilder.add(BlockusBlocks.PACKED_ICE_PILLAR, "Packed Ice Pillar");

        // Netherite
        translationBuilder.add(BlockusBlocks.NETHERITE_STAIRS, "Swaggiest Stairs Ever");
        translationBuilder.add(BlockusBlocks.NETHERITE_SLAB, "Swaggiest Slab Ever");

        // Wart Blocks
        translationBuilder.add(Blocks.NETHER_WART_BLOCK, "Crimson Wart Block");
        addBssw(translationBuilder, BlockusBlocks.CRIMSON_WART_BRICKS, "Crimson Wart Bricks");
        addBssw(translationBuilder, BlockusBlocks.WARPED_WART_BRICKS, "Warped Wart Bricks");

        // Amethyst
        addBssw(translationBuilder, BlockusBlocks.POLISHED_AMETHYST, "Polished Amethyst");
        addBssw(translationBuilder, BlockusBlocks.AMETHYST_BRICKS, "Amethyst Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_AMETHYST, "Chiseled Amethyst");
        translationBuilder.add(BlockusBlocks.AMETHYST_PILLAR, "Amethyst Pillar");
        translationBuilder.add(BlockusBlocks.AMETHYST_LAMP, "Amethyst Lamp");

        // Dripstone
        addBssw(translationBuilder, BlockusBlocks.POLISHED_DRIPSTONE, "Polished Dripstone");
        addBssw(translationBuilder, BlockusBlocks.DRIPSTONE_BRICKS, "Dripstone Bricks");
        addBssw(translationBuilder, BlockusBlocks.MOSSY_DRIPSTONE_BRICKS, "Mossy Dripstone Bricks");
        translationBuilder.add(BlockusBlocks.CRACKED_DRIPSTONE_BRICKS, "Cracked Dripstone Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_DRIPSTONE, "Chiseled Dripstone");
        translationBuilder.add(BlockusBlocks.DRIPSTONE_PILLAR, "Dripstone Pillar");

        // Sulfur
        addBssw(translationBuilder, BlockusBlocks.SULFUR_TILES, "Sulfur Tiles");
        translationBuilder.add(BlockusBlocks.SULFUR_PILLAR, "Sulfur Pillar");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_SULFUR_BRICKS, "Herringbone Sulfur Bricks");
        translationBuilder.add(BlockusBlocks.SULFUR_CIRCULAR_PAVING, "Sulfur Circular Paving");
        translationBuilder.add(BlockusBlocks.POLISHED_SULFUR_PRESSURE_PLATE, "Polished Sulfur Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_SULFUR_BUTTON, "Polished Sulfur Button");

        // Cinnabar
        addBssw(translationBuilder, BlockusBlocks.CINNABAR_TILES, "Cinnabar Tiles");
        translationBuilder.add(BlockusBlocks.CINNABAR_PILLAR, "Cinnabar Pillar");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_CINNABAR_BRICKS, "Herringbone Cinnabar Bricks");
        translationBuilder.add(BlockusBlocks.CINNABAR_CIRCULAR_PAVING, "Cinnabar Circular Paving");
        translationBuilder.add(BlockusBlocks.POLISHED_CINNABAR_PRESSURE_PLATE, "Polished Cinnabar Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_CINNABAR_BUTTON, "Polished Cinnabar Button");


        // Calcite
        addBssw(translationBuilder, BlockusBlocks.POLISHED_CALCITE_TILES, "Polished Calcite Tiles");
        translationBuilder.add(BlockusBlocks.CHISELED_POLISHED_CALCITE, "Chiseled Polished Calcite");
        translationBuilder.add(BlockusBlocks.POLISHED_CALCITE_PILLAR, "Polished Calcite Pillar");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_POLISHED_CALCITE_BRICKS, "Herringbone Polished Calcite Bricks");
        translationBuilder.add(BlockusBlocks.POLISHED_CALCITE_CIRCULAR_PAVING, "Polished Calcite Circular Paving");

        // Tuff
        addBssw(translationBuilder, BlockusBlocks.TUFF_TILES, "Tuff Tiles");
        translationBuilder.add(BlockusBlocks.CRACKED_TUFF_BRICKS, "Cracked Tuff Bricks");
        translationBuilder.add(BlockusBlocks.CARVED_TUFF_BRICKS, "Carved Tuff Bricks");
        translationBuilder.add(BlockusBlocks.TUFF_PILLAR, "Tuff Pillar");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_TUFF_BRICKS, "Herringbone Tuff Bricks");
        translationBuilder.add(BlockusBlocks.TUFF_CIRCULAR_PAVING, "Tuff Circular Paving");
        translationBuilder.add(BlockusBlocks.POLISHED_TUFF_PRESSURE_PLATE, "Polished Tuff Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_TUFF_BUTTON, "Polished Tuff Button");
        addBssw(translationBuilder, BlockusBlocks.MOSSY_TUFF_BRICKS, "Mossy Tuff Bricks");

        // Deepslate
        translationBuilder.add(BlockusBlocks.DEEPSLATE_PILLAR, "Deepslate Pillar");
        translationBuilder.add(BlockusBlocks.HERRINGBONE_DEEPSLATE_BRICKS, "Herringbone Deepslate Bricks");
        translationBuilder.add(BlockusBlocks.DEEPSLATE_CIRCULAR_PAVING, "Deepslate Circular Paving");
        translationBuilder.add(BlockusBlocks.STURDY_DEEPSLATE, "Sturdy Deepslate");
        translationBuilder.add(BlockusBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE, "Polished Deepslate Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_DEEPSLATE_BUTTON, "Polished Deepslate Button");
        addBssw(translationBuilder, BlockusBlocks.MOSSY_DEEPSLATE_BRICKS, "Mossy Deepslate Bricks");
        addBssw(translationBuilder, BlockusBlocks.MOSSY_COBBLED_DEEPSLATE, "Mossy Cobbled Deepslate");
        addBssw(translationBuilder, BlockusBlocks.COBBLED_DEEPSLATE_BRICKS, "Cobbled Deepslate Bricks");
        addBssw(translationBuilder, BlockusBlocks.MOSSY_COBBLED_DEEPSLATE_BRICKS, "Mossy Cobbled Deepslate Bricks");

        // Sculk
        addBssw(translationBuilder, BlockusBlocks.POLISHED_SCULK, "Polished Sculk");
        addBssw(translationBuilder, BlockusBlocks.SCULK_BRICKS, "Sculk Bricks");
        translationBuilder.add(BlockusBlocks.CHISELED_SCULK_BRICKS, "Chiseled Sculk Bricks");
        translationBuilder.add(BlockusBlocks.SCULK_PILLAR, "Sculk Pillar");
        translationBuilder.add(BlockusBlocks.POLISHED_SCULK_PRESSURE_PLATE, "Polished Sculk Pressure Plate");
        translationBuilder.add(BlockusBlocks.POLISHED_SCULK_BUTTON, "Polished Sculk Button");

        // Mud
        translationBuilder.add(BlockusBlocks.MUD_BRICK_PILLAR, "Mud Brick Pillar");
        translationBuilder.add(BlockusBlocks.CHISELED_MUD_BRICKS, "Chiseled Mud Bricks");

        // Chocolate
        addBssw(translationBuilder, BlockusBlocks.CHOCOLATE_BLOCK, "Chocolate Block");
        addBssw(translationBuilder, BlockusBlocks.CHOCOLATE_BRICKS, "Chocolate Bricks");
        addBssw(translationBuilder, BlockusBlocks.CHOCOLATE_SQUARES, "Chocolate Squares");
        translationBuilder.add(BlockusBlocks.CHOCOLATE_TABLET, "Chocolate Tablet");

        // Ore Bricks
        addBssw(translationBuilder, BlockusBlocks.IRON_BRICKS, "Iron Bricks");
        addBssw(translationBuilder, BlockusBlocks.GOLD_BRICKS, "Gold Bricks");
        addBssw(translationBuilder, BlockusBlocks.REDSTONE_BRICKS, "Redstone Bricks");
        addBssw(translationBuilder, BlockusBlocks.EMERALD_BRICKS, "Emerald Bricks");
        addBssw(translationBuilder, BlockusBlocks.LAPIS_BRICKS, "Lapis Bricks");
        addBssw(translationBuilder, BlockusBlocks.DIAMOND_BRICKS, "Diamond Bricks");
        addBssw(translationBuilder, BlockusBlocks.NETHERITE_BRICKS, "Netherite Bricks");

        // Copper
        addCopperBlockStairsSlabWall(translationBuilder, BlockusBlocks.COPPER_BRICKS, "Copper Bricks");
        addCopperBlockStairsSlabWall(translationBuilder, BlockusBlocks.COPPER_TUFF_BRICKS, "Copper Tuff Bricks");
        addCopper(translationBuilder, BlockusBlocks.COPPER_LANTERN_BLOCK.blocks(), "Copper Lantern Block");
        addCopper(translationBuilder, BlockusBlocks.COPPER_GATE.blocks(), "Copper Gate");

        // Legacy Blocks
        translationBuilder.add(BlockusBlocks.LEGACY_BRICKS, "Bricks");
        translationBuilder.add(BlockusBlocks.LEGACY_STONECUTTER, "Stonecutter");
        translationBuilder.add(BlockusBlocks.LEGACY_GRASS_BLOCK, "Grass Block");
        translationBuilder.add(BlockusBlocks.LEGACY_FIRST_GRASS_BLOCK, "Grass Block");
        translationBuilder.add(BlockusBlocks.LEGACY_LEAVES, "Leaves");
        translationBuilder.add(BlockusBlocks.LEGACY_LOG, "Wood");
        translationBuilder.add(BlockusBlocks.LEGACY_SAPLING, "Sapling");
        translationBuilder.add(BlockusBlocks.LEGACY_GRAVEL, "Gravel");
        translationBuilder.add(BlockusBlocks.LEGACY_COBBLESTONE, "Cobblestone");
        translationBuilder.add(BlockusBlocks.LEGACY_FIRST_COBBLESTONE, "Cobblestone");
        translationBuilder.add(BlockusBlocks.LEGACY_MOSSY_COBBLESTONE, "Mossy Cobblestone");
        translationBuilder.add(BlockusBlocks.LEGACY_IRON_BLOCK, "Block of Iron");
        translationBuilder.add(BlockusBlocks.LEGACY_GOLD_BLOCK, "Block of Gold");
        translationBuilder.add(BlockusBlocks.LEGACY_EXPLOSION_PROOF_GOLD_BLOCK, "Block of Gold");
        translationBuilder.add(BlockusBlocks.LEGACY_DIAMOND_BLOCK, "Block of Diamond");
        translationBuilder.add(BlockusBlocks.LEGACY_COAL_BLOCK, "Block of Coal");
        translationBuilder.add(BlockusBlocks.LEGACY_LAPIS_BLOCK, "Block of Lapis Lazuli");
        translationBuilder.add(BlockusBlocks.LEGACY_SPONGE, "Sponge");
        translationBuilder.add(BlockusBlocks.LEGACY_CRYING_OBSIDIAN, "Crying Obsidian");
        translationBuilder.add(BlockusBlocks.LEGACY_GLOWING_OBSIDIAN, "Glowing Obsidian");
        translationBuilder.add(BlockusBlocks.LEGACY_GLOWSTONE, "Glowstone");
        translationBuilder.add(BlockusBlocks.LEGACY_NETHER_REACTOR_CORE, "Nether Reactor Core");
        translationBuilder.add(BlockusBlocks.LEGACY_PLANKS, "Planks");
        translationBuilder.add(BlockusBlocks.POTTED_LEGACY_TREE.block(), "Potted Legacy Tree");
        translationBuilder.add(BlockusBlocks.POTTED_LEGACY_SAPLING, "Potted Legacy Sapling");
        translationBuilder.add(BlockusBlocks.LEGACY_ROSE, "Rose");
        translationBuilder.add(BlockusBlocks.POTTED_LEGACY_ROSE, "Potted Rose");
        translationBuilder.add(BlockusBlocks.LEGACY_BLUE_ROSE, "Rose");
        translationBuilder.add(BlockusBlocks.POTTED_LEGACY_BLUE_ROSE, "Potted Rose");

        // Other
        translationBuilder.add(BlockusBlocks.PATH, "Path");
        translationBuilder.add(BlockusBlocks.SNOW_PATH, "Snow Path");
        translationBuilder.add(BlockusBlocks.STARS_BLOCK, "Stars Block");
        translationBuilder.add(BlockusBlocks.ENDER_BLOCK, "Ender Block");
        translationBuilder.add(BlockusBlocks.CHARCOAL_BLOCK, "Block of Charcoal");
        translationBuilder.add(BlockusBlocks.ROTTEN_FLESH_BLOCK, "Block of Rotten Flesh");
        translationBuilder.add(BlockusBlocks.SUGAR_BLOCK, "Sugar Block");
        translationBuilder.add(BlockusBlocks.LOVE_BLOCK, "Love Block §4<3");
        translationBuilder.add(BlockusBlocks.MEMBRANE_BLOCK, "Membrane Block");
        translationBuilder.add(BlockusBlocks.REDSTONE_SAND, "Redstone Sand");
        translationBuilder.add(BlockusBlocks.NETHER_STAR_BLOCK, "Block of Nether Star");
        translationBuilder.add(BlockusBlocks.CHORUS_BLOCK, "Chorus Block");
        translationBuilder.add(BlockusBlocks.COOKIE_BLOCK, "Block of Cookie");
        translationBuilder.add(BlockusBlocks.WEIGHT_STORAGE_CUBE, "Weight Storage Cube");
        translationBuilder.add(BlockusBlocks.COMPANION_CUBE, "Companion Cube");
    }

    public static String editedString(String string) {
        return string.replace("Bricks", "Brick").replace("Tiles", "Tile").replace(" Block", "").replace(" Planks", "");
    }

    // Stairs & slab
    public static void addStairsSlab(TranslationBuilder translationBuilder, Block stairs, Block slab, String string) {
        translationBuilder.add(stairs, editedString(string) + " Stairs");
        translationBuilder.add(slab, editedString(string) + " Slab");
    }

    // Block, stairs & slab
    public static void addBlockStairsSlab(TranslationBuilder translationBuilder, Block block, Block stairs, Block slab, String string) {
        translationBuilder.add(block, string);
        addStairsSlab(translationBuilder, stairs, slab, string);
    }

    // Block, stairs & slab & wall
    public static void addBlockStairsSlabWall(TranslationBuilder translationBuilder, Block block, Block stairs, Block slab, Block wall, String string) {
        addBlockStairsSlab(translationBuilder, block, stairs, slab, string);
        translationBuilder.add(wall, editedString(string) + " Wall");
    }

    // Block, stairs & slab & wall (if exist)
    public static void addBssw(TranslationBuilder translationBuilder, BSSWBundle bundle, String string) {
        addBlockStairsSlab(translationBuilder, bundle.block(), bundle.stairs(), bundle.slab(), string);
        if (bundle.wall() != null) {
            translationBuilder.add(bundle.wall(), editedString(string) + " Wall");
        }
    }

    public static void addWoodenBss(TranslationBuilder translationBuilder, BSSWBundle bundle, String string) {
        // Stairs & Slab with "Wooden" specified - Used for Mossy Charred Planks
        translationBuilder.add(bundle.block(), string);
        translationBuilder.add(bundle.stairs(), editedString(string) + " Wooden Stairs");
        translationBuilder.add(bundle.slab(), editedString(string) + " Wooden Slab");
    }

    // Wood
    public static void addWoodBundle(TranslationBuilder translationBuilder, WoodBundle bundle, String string) {
        String charredException = editedString(string).replace("Charred", "Charred Wooden");
        translationBuilder.add(bundle.planks(), string);
        translationBuilder.add(bundle.stairs(), charredException + " Stairs");
        translationBuilder.add(bundle.slab(), charredException + " Slab");
        translationBuilder.add(bundle.fence(), editedString(string) + " Fence");
        translationBuilder.add(bundle.fenceGate(), editedString(string) + " Fence Gate");
        translationBuilder.add(bundle.door(), charredException + " Door");
        translationBuilder.add(bundle.trapdoor(), charredException + " Trapdoor");
        translationBuilder.add(bundle.pressurePlate(), charredException + " Pressure Plate");
        translationBuilder.add(bundle.button(), charredException + " Button");
        translationBuilder.add(bundle.shelf(), editedString(string) + " Shelf");
        translationBuilder.add(bundle.sign(), editedString(string) + " Sign");
        translationBuilder.add(bundle.sign().getDescriptionId().replace("sign", "wall_sign"), editedString(string) + " Wall Sign");
        translationBuilder.add(bundle.hangingSign(), editedString(string) + " Hanging Sign");
        translationBuilder.add(bundle.hangingSign().getDescriptionId().replace("hanging_sign", "wall_hanging_sign"), editedString(string) + " Wall Hanging Sign");
    }

    // Boats
    public static <T extends Entity> void addBoats(TranslationBuilder translationBuilder, EntityType<T> entity, Item item, String string) {
        translationBuilder.add(entity, string);
        translationBuilder.add(item, string);
    }

    // Wooden Posts
    public static void addWoodenPost(TranslationBuilder translationBuilder, WoodenPostBundle.WoodenPostVariants bundle, String string) {
        translationBuilder.add(bundle.block(), string);
        translationBuilder.add(bundle.stripped(), "Stripped " + string);
    }

    // Timber Frames, Lattice & Grate
    public static void addTimberFrame(TranslationBuilder translationBuilder, TimberFrameBundle.TimberFrameVariants bundle, String wood) {
        translationBuilder.add(bundle.block(), wood + " Timber Frame");
        translationBuilder.add(bundle.diagonal(), wood + " Diagonal Timber Frame");
        translationBuilder.add(bundle.cross(), wood + " Cross Timber Frame");
        translationBuilder.add(bundle.lattice(), wood + " Lattice");
        translationBuilder.add(bundle.grate(), wood + " Grate");
    }

    // Dyed blocks
    public static void addDyedBlockStairsSlab(TranslationBuilder translationBuilder, DyedBSSWBundle block, DyeColor color, String string) {
        addBlockStairsSlab(translationBuilder, block.block().blocks().pick(color), block.stairs().blocks().pick(color), block.slab().blocks().pick(color), string);
    }

    public static void addDyedBlockStairsSlabWall(TranslationBuilder translationBuilder, DyedBSSWBundle block, DyeColor color, String string) {
        addDyedBlockStairsSlab(translationBuilder, block, color, name(color.getName()) + string);
        if (block.wall() != null) {
            translationBuilder.add(block.wall().blocks().pick(color), name(color.getName()) + editedString(string) + " Wall"
            );
        }
    }

    public static void addConcreteBricks(TranslationBuilder translationBuilder, ConcreteBundle block, DyeColor color, String string) {
        String removeBricks = string.replace(" Bricks", "");
        addBlockStairsSlabWall(translationBuilder, block.block().blocks().pick(color), block.stairs().blocks().pick(color), block.slab().blocks().pick(color), block.wall().blocks().pick(color), string);
        translationBuilder.add(block.chiseled().blocks().pick(color), "Chiseled " + removeBricks);
        translationBuilder.add(block.pillar().blocks().pick(color), removeBricks + " Pillar");
    }

    // Patterned Wools
    public static void addWool(TranslationBuilder translationBuilder, WoolBundle block, DyeColor color, String string) {
        addBlockStairsSlab(translationBuilder, block.block().blocks().pick(color), block.stairs().blocks().pick(color), block.slab().blocks().pick(color), string);
        translationBuilder.add(block.carpet().blocks().pick(color), string.replace("Wool", "Carpet"));
    }

    // Asphalt
    public static void addAsphalt(TranslationBuilder translationBuilder, AsphaltBundle block, DyeColor color, String string) {
        addBlockStairsSlab(translationBuilder, block.block().blocks().pick(color), block.stairs().blocks().pick(color), block.slab().blocks().pick(color), string);
    }

    // Copper
    public static void addCopper(TranslationBuilder translationBuilder, WeatheringCopperCollection<Block> block, String string) {
        translationBuilder.add(block.weathering().unaffected(), string);
        translationBuilder.add(block.weathering().exposed(), "Exposed " + string);
        translationBuilder.add(block.weathering().weathered(), "Weathered " + string);
        translationBuilder.add(block.weathering().oxidized(), "Oxidized " + string);
        translationBuilder.add(block.waxed().unaffected(), "Waxed " + string);
        translationBuilder.add(block.waxed().exposed(), "Waxed Exposed " + string);
        translationBuilder.add(block.waxed().weathered(), "Waxed Weathered " + string);
        translationBuilder.add(block.waxed().oxidized(), "Waxed Oxidized " + string);
    }

    public static void addCopperBlockStairsSlabWall(TranslationBuilder translationBuilder, CopperBSSWBundle bundle, String string) {
        addCopper(translationBuilder, bundle.block().blocks(), string);
        addCopper(translationBuilder, bundle.stairs().blocks(), editedString(string) + " Stairs");
        addCopper(translationBuilder, bundle.slab().blocks(), editedString(string) + " Slab");
        addCopper(translationBuilder, bundle.wall().blocks(), editedString(string) + " Wall");
    }

    public static String name(String id) {
        return Arrays.stream(id.split("_"))
            .map(part -> Character.toUpperCase(part.charAt(0)) + part.substring(1))
            .collect(Collectors.joining(" "));
    }
}
