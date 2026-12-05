package com.mars.wishfulrecipes;

import com.google.common.collect.Lists;
import com.mars.deimos.config.DeimosConfig;

import java.util.List;

public class WishfulRecipesConfig extends DeimosConfig {

    @Entry public static boolean use_default_lists_for_dynamic_recipes = true;
    @Entry public static boolean only_use_default_lists_for_dynamic_recipes = false;
    @Entry public static List<String> stairs_blocks_default_list = Lists.newArrayList(
            "minecraft:nether_brick_stairs, minecraft:nether_bricks",
            "minecraft:waxed_exposed_cut_copper_stairs, minecraft:waxed_exposed_cut_copper",
            "minecraft:cobblestone_stairs, minecraft:cobblestone",
            "minecraft:prismarine_stairs, minecraft:prismarine",
            "minecraft:oak_stairs, minecraft:oak_planks",
            "minecraft:polished_blackstone_brick_stairs, minecraft:polished_blackstone_bricks",
            "minecraft:stone_stairs, minecraft:stone",
            "minecraft:end_stone_brick_stairs, minecraft:end_stone_bricks",
            "minecraft:granite_stairs, minecraft:granite",
            "minecraft:tuff_stairs, minecraft:tuff",
            "minecraft:birch_stairs, minecraft:birch_planks",
            "minecraft:crimson_stairs, minecraft:crimson_planks",
            "minecraft:stone_brick_stairs, minecraft:stone_bricks",
            "minecraft:mangrove_stairs, minecraft:mangrove_planks",
            "minecraft:cut_copper_stairs, minecraft:cut_copper",
            "minecraft:mud_brick_stairs, minecraft:mud_bricks",
            "minecraft:warped_stairs, minecraft:warped_planks",
            "minecraft:deepslate_tile_stairs, minecraft:deepslate_tiles",
            "minecraft:bamboo_stairs, minecraft:bamboo_planks",
            "minecraft:smooth_sandstone_stairs, minecraft:smooth_sandstone",
            "minecraft:prismarine_brick_stairs, minecraft:prismarine_bricks",
            "minecraft:spruce_stairs, minecraft:spruce_planks",
            "minecraft:purpur_stairs, minecraft:purpur_block",
            "minecraft:purpur_stairs, minecraft:purpur_pillar",
            "minecraft:waxed_oxidized_cut_copper_stairs, minecraft:waxed_oxidized_cut_copper",
            "minecraft:mossy_cobblestone_stairs, minecraft:mossy_cobblestone",
            "minecraft:smooth_red_sandstone_stairs, minecraft:smooth_red_sandstone",
            "minecraft:quartz_stairs, minecraft:chiseled_quartz_block",
            "minecraft:quartz_stairs, minecraft:quartz_block",
            "minecraft:quartz_stairs, minecraft:quartz_pillar",
            "minecraft:jungle_stairs, minecraft:jungle_planks",
            "minecraft:polished_andesite_stairs, minecraft:polished_andesite",
            "minecraft:cobbled_deepslate_stairs, minecraft:cobbled_deepslate",
            "minecraft:polished_blackstone_stairs, minecraft:polished_blackstone",
            "minecraft:deepslate_brick_stairs, minecraft:deepslate_bricks",
            "minecraft:bamboo_mosaic_stairs, minecraft:bamboo_mosaic",
            "minecraft:weathered_cut_copper_stairs, minecraft:weathered_cut_copper",
            "minecraft:polished_granite_stairs, minecraft:polished_granite",
            "minecraft:polished_tuff_stairs, minecraft:polished_tuff",
            "minecraft:acacia_stairs, minecraft:acacia_planks",
            "minecraft:waxed_weathered_cut_copper_stairs, minecraft:waxed_weathered_cut_copper",
            "minecraft:mossy_stone_brick_stairs, minecraft:mossy_stone_bricks",
            "minecraft:andesite_stairs, minecraft:andesite",
            "minecraft:red_sandstone_stairs, minecraft:red_sandstone",
            "minecraft:red_sandstone_stairs, minecraft:chiseled_red_sandstone",
            "minecraft:red_sandstone_stairs, minecraft:cut_red_sandstone",
            "minecraft:oxidized_cut_copper_stairs, minecraft:oxidized_cut_copper",
            "minecraft:polished_deepslate_stairs, minecraft:polished_deepslate",
            "minecraft:red_nether_brick_stairs, minecraft:red_nether_bricks",
            "minecraft:dark_oak_stairs, minecraft:dark_oak_planks",
            "minecraft:blackstone_stairs, minecraft:blackstone",
            "minecraft:dark_prismarine_stairs, minecraft:dark_prismarine",
            "minecraft:sandstone_stairs, minecraft:sandstone",
            "minecraft:sandstone_stairs, minecraft:chiseled_sandstone",
            "minecraft:sandstone_stairs, minecraft:cut_sandstone",
            "minecraft:waxed_cut_copper_stairs, minecraft:waxed_cut_copper",
            "minecraft:exposed_cut_copper_stairs, minecraft:exposed_cut_copper",
            "minecraft:tuff_brick_stairs, minecraft:tuff_bricks",
            "minecraft:smooth_quartz_stairs, minecraft:smooth_quartz",
            "minecraft:diorite_stairs, minecraft:diorite",
            "minecraft:cherry_stairs, minecraft:cherry_planks",
            "minecraft:polished_diorite_stairs, minecraft:polished_diorite",
            "minecraft:brick_stairs, minecraft:bricks",
            "minecraft:pale_oak_stairs, minecraft:pale_oak_planks",
            "minecraft:resin_brick_stairs, minecraft:resin_bricks",
            "minecraft:cinnabar_stairs, minecraft:cinnabar",
            "minecraft:polished_cinnabar_stairs, minecraft:polished_cinnabar",
            "minecraft:cinnabar_brick_stairs, minecraft:cinnabar_bricks",
            "minecraft:sulfur_stairs, minecraft:sulfur",
            "minecraft:polished_sulfur_stairs, minecraft:polished_sulfur",
            "minecraft:sulfur_brick_stairs, minecraft:sulfur_bricks",
            "minecraft:poplar_stairs, minecraft:poplar_planks",
            "minecraft:white_wool_stairs, minecraft:white_wool",
            "minecraft:light_gray_wool_stairs, minecraft:light_gray_wool",
            "minecraft:gray_wool_stairs, minecraft:gray_wool",
            "minecraft:black_wool_stairs, minecraft:black_wool",
            "minecraft:brown_wool_stairs, minecraft:brown_wool",
            "minecraft:red_wool_stairs, minecraft:red_wool",
            "minecraft:orange_wool_stairs, minecraft:orange_wool",
            "minecraft:yellow_wool_stairs, minecraft:yellow_wool",
            "minecraft:lime_wool_stairs, minecraft:lime_wool",
            "minecraft:green_wool_stairs, minecraft:green_wool",
            "minecraft:cyan_wool_stairs, minecraft:cyan_wool",
            "minecraft:light_blue_wool_stairs, minecraft:light_blue_wool",
            "minecraft:blue_wool_stairs, minecraft:blue_wool",
            "minecraft:purple_wool_stairs, minecraft:purple_wool",
            "minecraft:magenta_wool_stairs, minecraft:magenta_wool",
            "minecraft:pink_wool_stairs, minecraft:pink_wool",
            "minecraft:white_concrete_stairs, minecraft:white_concrete",
            "minecraft:light_gray_concrete_stairs, minecraft:light_gray_concrete",
            "minecraft:gray_concrete_stairs, minecraft:gray_concrete",
            "minecraft:black_concrete_stairs, minecraft:black_concrete",
            "minecraft:brown_concrete_stairs, minecraft:brown_concrete",
            "minecraft:red_concrete_stairs, minecraft:red_concrete",
            "minecraft:orange_concrete_stairs, minecraft:orange_concrete",
            "minecraft:yellow_concrete_stairs, minecraft:yellow_concrete",
            "minecraft:lime_concrete_stairs, minecraft:lime_concrete",
            "minecraft:green_concrete_stairs, minecraft:green_concrete",
            "minecraft:cyan_concrete_stairs, minecraft:cyan_concrete",
            "minecraft:light_blue_concrete_stairs, minecraft:light_blue_concrete",
            "minecraft:blue_concrete_stairs, minecraft:blue_concrete",
            "minecraft:purple_concrete_stairs, minecraft:purple_concrete",
            "minecraft:magenta_concrete_stairs, minecraft:magenta_concrete",
            "minecraft:pink_concrete_stairs, minecraft:pink_concrete"
    );
    @Entry public static List<String> slabs_blocks_default_list = Lists.newArrayList(
            "minecraft:polished_blackstone_brick_slab, minecraft:polished_blackstone_bricks",
            "minecraft:red_nether_brick_slab, minecraft:red_nether_bricks",
            "minecraft:waxed_cut_copper_slab, minecraft:waxed_cut_copper",
            "minecraft:polished_tuff_slab, minecraft:polished_tuff",
            "minecraft:mossy_stone_brick_slab, minecraft:mossy_stone_bricks",
            "minecraft:andesite_slab, minecraft:andesite",
            "minecraft:dark_prismarine_slab, minecraft:dark_prismarine",
            "minecraft:exposed_cut_copper_slab, minecraft:exposed_cut_copper",
            "minecraft:cut_sandstone_slab, minecraft:cut_sandstone",
            "minecraft:smooth_red_sandstone_slab, minecraft:smooth_red_sandstone",
            "minecraft:weathered_cut_copper_slab, minecraft:weathered_cut_copper",
            "minecraft:polished_granite_slab, minecraft:polished_granite",
            "minecraft:polished_andesite_slab, minecraft:polished_andesite",
            "minecraft:polished_blackstone_slab, minecraft:polished_blackstone",
            "minecraft:prismarine_brick_slab, minecraft:prismarine_bricks",
            "minecraft:oxidized_cut_copper_slab, minecraft:oxidized_cut_copper",
            "minecraft:oak_slab, minecraft:oak_planks",
            "minecraft:warped_slab, minecraft:warped_planks",
            "minecraft:smooth_stone_slab, minecraft:smooth_stone",
            "minecraft:mossy_cobblestone_slab, minecraft:mossy_cobblestone",
            "minecraft:granite_slab, minecraft:granite",
            "minecraft:mangrove_slab, minecraft:mangrove_planks",
            "minecraft:end_stone_brick_slab, minecraft:end_stone_bricks",
            "minecraft:sandstone_slab, minecraft:sandstone",
            "minecraft:sandstone_slab, minecraft:chiseled_sandstone",
            "minecraft:tuff_slab, minecraft:tuff",
            "minecraft:cobblestone_slab, minecraft:cobblestone",
            "minecraft:smooth_sandstone_slab, minecraft:smooth_sandstone",
            "minecraft:waxed_exposed_cut_copper_slab, minecraft:waxed_exposed_cut_copper",
            "minecraft:waxed_weathered_cut_copper_slab, minecraft:waxed_weathered_cut_copper",
            "minecraft:polished_diorite_slab, minecraft:polished_diorite",
            "minecraft:crimson_slab, minecraft:crimson_planks",
            "minecraft:purpur_slab, minecraft:purpur_block",
            "minecraft:purpur_slab, minecraft:purpur_pillar",
            "minecraft:stone_slab, minecraft:stone",
            "minecraft:acacia_slab, minecraft:acacia_planks",
            "minecraft:deepslate_tile_slab, minecraft:deepslate_tiles",
            "minecraft:waxed_oxidized_cut_copper_slab, minecraft:waxed_oxidized_cut_copper",
            "minecraft:blackstone_slab, minecraft:blackstone",
            "minecraft:bamboo_slab, minecraft:bamboo_planks",
            "minecraft:stone_brick_slab, minecraft:stone_bricks",
            "minecraft:polished_deepslate_slab, minecraft:polished_deepslate",
            "minecraft:cut_copper_slab, minecraft:cut_copper",
            "minecraft:cherry_slab, minecraft:cherry_planks",
            "minecraft:smooth_quartz_slab, minecraft:smooth_quartz",
            "minecraft:jungle_slab, minecraft:jungle_planks",
            "minecraft:brick_slab, minecraft:bricks",
            "minecraft:red_sandstone_slab, minecraft:red_sandstone",
            "minecraft:red_sandstone_slab, minecraft:chiseled_red_sandstone",
            "minecraft:bamboo_mosaic_slab, minecraft:bamboo_mosaic",
            "minecraft:diorite_slab, minecraft:diorite",
            "minecraft:deepslate_brick_slab, minecraft:deepslate_bricks",
            "minecraft:birch_slab, minecraft:birch_planks",
            "minecraft:spruce_slab, minecraft:spruce_planks",
            "minecraft:prismarine_slab, minecraft:prismarine",
            "minecraft:cobbled_deepslate_slab, minecraft:cobbled_deepslate",
            "minecraft:mud_brick_slab, minecraft:mud_bricks",
            "minecraft:tuff_brick_slab, minecraft:tuff_bricks",
            "minecraft:quartz_slab, minecraft:chiseled_quartz_block",
            "minecraft:quartz_slab, minecraft:quartz_block",
            "minecraft:quartz_slab, minecraft:quartz_pillar",
            "minecraft:nether_brick_slab, minecraft:nether_bricks",
            "minecraft:dark_oak_slab, minecraft:dark_oak_planks",
            "minecraft:cut_red_sandstone_slab, minecraft:cut_red_sandstone",
            "minecraft:pale_oak_slab, minecraft:pale_oak_planks",
            "minecraft:resin_brick_slab, minecraft:resin_bricks",
            "minecraft:cinnabar_slab, minecraft:cinnabar",
            "minecraft:polished_cinnabar_slab, minecraft:polished_cinnabar",
            "minecraft:cinnabar_brick_slab, minecraft:cinnabar_bricks",
            "minecraft:sulfur_slab, minecraft:sulfur",
            "minecraft:polished_sulfur_slab, minecraft:polished_sulfur",
            "minecraft:sulfur_brick_slab, minecraft:sulfur_bricks",
            "minecraft:poplar_slab, minecraft:poplar_planks",
            "minecraft:white_wool_slab, minecraft:white_wool",
            "minecraft:light_gray_wool_slab, minecraft:light_gray_wool",
            "minecraft:gray_wool_slab, minecraft:gray_wool",
            "minecraft:black_wool_slab, minecraft:black_wool",
            "minecraft:brown_wool_slab, minecraft:brown_wool",
            "minecraft:red_wool_slab, minecraft:red_wool",
            "minecraft:orange_wool_slab, minecraft:orange_wool",
            "minecraft:yellow_wool_slab, minecraft:yellow_wool",
            "minecraft:lime_wool_slab, minecraft:lime_wool",
            "minecraft:green_wool_slab, minecraft:green_wool",
            "minecraft:cyan_wool_slab, minecraft:cyan_wool",
            "minecraft:light_blue_wool_slab, minecraft:light_blue_wool",
            "minecraft:blue_wool_slab, minecraft:blue_wool",
            "minecraft:purple_wool_slab, minecraft:purple_wool",
            "minecraft:magenta_wool_slab, minecraft:magenta_wool",
            "minecraft:pink_wool_slab, minecraft:pink_wool",
            "minecraft:white_concrete_slab, minecraft:white_concrete",
            "minecraft:light_gray_concrete_slab, minecraft:light_gray_concrete",
            "minecraft:gray_concrete_slab, minecraft:gray_concrete",
            "minecraft:black_concrete_slab, minecraft:black_concrete",
            "minecraft:brown_concrete_slab, minecraft:brown_concrete",
            "minecraft:red_concrete_slab, minecraft:red_concrete",
            "minecraft:orange_concrete_slab, minecraft:orange_concrete",
            "minecraft:yellow_concrete_slab, minecraft:yellow_concrete",
            "minecraft:lime_concrete_slab, minecraft:lime_concrete",
            "minecraft:green_concrete_slab, minecraft:green_concrete",
            "minecraft:cyan_concrete_slab, minecraft:cyan_concrete",
            "minecraft:light_blue_concrete_slab, minecraft:light_blue_concrete",
            "minecraft:blue_concrete_slab, minecraft:blue_concrete",
            "minecraft:purple_concrete_slab, minecraft:purple_concrete",
            "minecraft:magenta_concrete_slab, minecraft:magenta_concrete",
            "minecraft:pink_concrete_slab, minecraft:pink_concrete"
    );
    @Entry public static List<String> walls_blocks_default_list = Lists.newArrayList(
            "minecraft:cobblestone_wall, minecraft:cobblestone",
            "minecraft:polished_blackstone_wall, minecraft:polished_blackstone",
            "minecraft:nether_brick_wall, minecraft:nether_bricks",
            "minecraft:polished_tuff_wall, minecraft:polished_tuff",
            "minecraft:andesite_wall, minecraft:andesite",
            "minecraft:end_stone_brick_wall, minecraft:end_stone_bricks",
            "minecraft:tuff_brick_wall, minecraft:tuff_bricks",
            "minecraft:diorite_wall, minecraft:diorite",
            "minecraft:tuff_wall, minecraft:tuff",
            "minecraft:deepslate_brick_wall, minecraft:deepslate_bricks",
            "minecraft:mossy_cobblestone_wall, minecraft:mossy_cobblestone",
            "minecraft:sandstone_wall, minecraft:sandstone",
            "minecraft:red_sandstone_wall, minecraft:red_sandstone",
            "minecraft:brick_wall, minecraft:bricks",
            "minecraft:mud_brick_wall, minecraft:mud_bricks",
            "minecraft:granite_wall, minecraft:granite",
            "minecraft:mossy_stone_brick_wall, minecraft:mossy_stone_bricks",
            "minecraft:deepslate_tile_wall, minecraft:deepslate_tiles",
            "minecraft:polished_blackstone_brick_wall, minecraft:polished_blackstone_bricks",
            "minecraft:prismarine_wall, minecraft:prismarine",
            "minecraft:cobbled_deepslate_wall, minecraft:cobbled_deepslate",
            "minecraft:red_nether_brick_wall, minecraft:red_nether_bricks",
            "minecraft:blackstone_wall, minecraft:blackstone",
            "minecraft:stone_brick_wall, minecraft:stone_bricks",
            "minecraft:polished_deepslate_wall, minecraft:polished_deepslate",
            "minecraft:resin_brick_wall, minecraft:resin_bricks",
            "minecraft:cinnabar_wall, minecraft:cinnabar",
            "minecraft:polished_cinnabar_wall, minecraft:polished_cinnabar",
            "minecraft:cinnabar_brick_wall, minecraft:cinnabar_bricks",
            "minecraft:sulfur_wall, minecraft:sulfur",
            "minecraft:polished_sulfur_wall, minecraft:polished_sulfur",
            "minecraft:sulfur_brick_wall, minecraft:sulfur_bricks"
    );
    @Entry public static List<String> stone_blasting_default_list = Lists.newArrayList(
            "minecraft:deepslate_tiles, minecraft:cracked_deepslate_tiles, 0.1",
            "minecraft:deepslate_bricks, minecraft:cracked_deepslate_bricks, 0.1",
            "minecraft:polished_blackstone_bricks, minecraft:cracked_polished_blackstone_bricks, 0.1",
            "minecraft:basalt, minecraft:smooth_basalt, 0.1",
            "minecraft:red_sandstone, minecraft:smooth_red_sandstone, 0.1",
            "minecraft:cobbled_deepslate, minecraft:deepslate, 0.1",
            "minecraft:quartz_block, minecraft:smooth_quartz, 0.1",
            "minecraft:sandstone, minecraft:smooth_sandstone, 0.1",
            "minecraft:stone_bricks, minecraft:cracked_stone_bricks, 0.1",
            "minecraft:cobblestone, minecraft:stone, 0.1",
            "minecraft:stone, minecraft:smooth_stone, 0.1",
            "minecraft:nether_bricks, minecraft:cracked_nether_bricks, 0.1"
    );
    @Entry public static List<String> raw_blasting_default_list = Lists.newArrayList(
            "minecraft:raw_copper, minecraft:raw_copper_block, minecraft:copper_block, 0.7",
            "minecraft:raw_gold, minecraft:raw_gold_block, minecraft:gold_block, 1",
            "minecraft:raw_iron, minecraft:raw_iron_block, minecraft:iron_block, 0.7"
    );

    @Entry public static boolean stairs_to_blocks_enable = true;
    @Entry public static int stairs_to_blocks_amount = 1;

    @Entry public static boolean alternative_stairs_to_blocks_enable = false;
    @Entry public static int alternative_stairs_to_blocks_amount = 4;

    @Entry public static boolean better_stairs_crafting_enable = true;
    @Entry public static int better_stairs_crafting_amount = 3;

    @Entry public static boolean slabs_to_blocks_enable = true;
    @Entry public static int slabs_to_blocks_amount = 1;

    @Entry public static boolean walls_to_blocks_enable = true;
    @Entry public static int walls_to_blocks_amount = 1;

    @Entry public static boolean blasting_raw_metal_blocks_enable = true;
    @Entry public static int blasting_raw_metal_blocks_cookingtime = 100;
    @Entry public static boolean smelting_raw_metal_blocks_enable = true;

    @Entry public static boolean blast_to_glass_enable = true;

    @Entry public static boolean blasting_stone_enable = true;

    @Entry public static boolean extra_blasting_enable = true;
    @Entry public static List<String> extra_blasting_list = Lists.newArrayList(
            "minecraft:netherrack, minecraft:nether_brick, 0.1",
            "minecraft:clay_ball, minecraft:brick, 0.3",
            "minecraft:clay, minecraft:terracotta, 0.35",
            "minecraft:white_terracotta, minecraft:white_glazed_terracotta, 0.1",
            "minecraft:orange_terracotta, minecraft:orange_glazed_terracotta, 0.1",
            "minecraft:magenta_terracotta, minecraft:magenta_glazed_terracotta, 0.1",
            "minecraft:light_blue_terracotta, minecraft:light_blue_glazed_terracotta, 0.1",
            "minecraft:yellow_terracotta, minecraft:yellow_glazed_terracotta, 0.1",
            "minecraft:lime_terracotta, minecraft:lime_glazed_terracotta, 0.1",
            "minecraft:pink_terracotta, minecraft:pink_glazed_terracotta, 0.1",
            "minecraft:gray_terracotta, minecraft:gray_glazed_terracotta, 0.1",
            "minecraft:light_gray_terracotta, minecraft:light_gray_glazed_terracotta, 0.1",
            "minecraft:cyan_terracotta, minecraft:cyan_glazed_terracotta, 0.1",
            "minecraft:purple_terracotta, minecraft:purple_glazed_terracotta, 0.1",
            "minecraft:blue_terracotta, minecraft:blue_glazed_terracotta, 0.1",
            "minecraft:brown_terracotta, minecraft:brown_glazed_terracotta, 0.1",
            "minecraft:green_terracotta, minecraft:green_glazed_terracotta, 0.1",
            "minecraft:red_terracotta, minecraft:red_glazed_terracotta, 0.1",
            "minecraft:black_terracotta, minecraft:black_glazed_terracotta, 0.1"
    );

    @Entry public static boolean extra_smelting_enable = true;
    @Entry public static List<String> extra_smelting_list = Lists.newArrayList(
    );

    @Entry public static boolean extra_smoking_enable = true;
    @Entry public static List<String> extra_smoking_list = Lists.newArrayList(
    );

    @Entry public static boolean unpacking_enable = true;
    @Entry public static List<String> unpacking_list = Lists.newArrayList(
            "packed_ice, ice, 9",
            "blue_ice, packed_ice, 9",
            "white_wool, string, 4",
            "bamboo_block, bamboo, 9",
            "nether_wart_block, nether_wart, 9",
            "honeycomb_block, honeycomb, 4",
            "amethyst_block, amethyst_shard, 4"
    );

//    @Entry public static boolean backport_name_tag_enable = true;
//    @Entry public static boolean backport_copper_trapdoor_enable = true;
//    @Entry public static boolean backport_saddle_enable = true;
//    @Entry public static boolean backport_lead_enable = true;
//    @Entry public static boolean backport_lodestone_enable = true;
    // @Entry public static boolean backport_bundle_enable = true;

    @Entry public static boolean use_stone_crafting_materials_enable = true;
    @Entry public static List<String> use_stone_crafting_materials_list = Lists.newArrayList(
            "minecraft:dispenser",
            "minecraft:dropper",
            "minecraft:lever",
            "minecraft:observer",
            "minecraft:piston"
    );

    @Entry public static boolean unlock_all_recipes = false;
}
