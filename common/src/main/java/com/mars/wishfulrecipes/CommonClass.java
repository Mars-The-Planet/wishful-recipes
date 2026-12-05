package com.mars.wishfulrecipes;

import com.google.common.collect.Lists;
import com.mars.deimos.config.DeimosConfig;
import com.mars.deimos.datagen.DeimosRecipeGenerator;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.mars.wishfulrecipes.WishfulRecipesConfig.*;
import static com.mars.wishfulrecipes.WishfulRecipesConfig.only_use_default_lists_for_dynamic_recipes;
import static com.mars.wishfulrecipes.WishfulRecipesConfig.raw_blasting_default_list;
import static com.mars.wishfulrecipes.WishfulRecipesConfig.slabs_blocks_default_list;
import static com.mars.wishfulrecipes.WishfulRecipesConfig.stairs_blocks_default_list;
import static com.mars.wishfulrecipes.WishfulRecipesConfig.stone_blasting_default_list;
import static com.mars.wishfulrecipes.WishfulRecipesConfig.walls_blocks_default_list;

public class CommonClass {
    public static Map<String, List<String>> itemsInTags = new HashMap<>();
    public static Boolean alreadyGeneratedRecipes = false;

    public static void init() {
        DeimosConfig.init(Constants.MOD_ID, WishfulRecipesConfig.class);

        if (blast_to_glass_enable) {
            // #minecraft:smelts_to_glass - works down to 1.19.4
            DeimosRecipeGenerator.createBlastingJson("#minecraft:smelts_to_glass", "glass", 100, 0.1F);
        }

        if (extra_blasting_enable) {
            for(String blastingRecipe : extra_blasting_list){
                String[] rawMetalSet =  (blastingRecipe.replaceAll("\\s","")).split(",");
                DeimosRecipeGenerator.createBlastingJson(rawMetalSet[0], rawMetalSet[1], 100, Float.parseFloat(rawMetalSet[2]));
            }
        }

        if (extra_smoking_enable) {
            for(String blastingRecipe : extra_smoking_list){
                String[] rawMetalSet =  (blastingRecipe.replaceAll("\\s","")).split(",");
                DeimosRecipeGenerator.createSmokingJson(rawMetalSet[0], rawMetalSet[1], 100, Float.parseFloat(rawMetalSet[2]));
            }
        }

        if (extra_smelting_enable) {
            for(String blastingRecipe : extra_smelting_list){
                String[] rawMetalSet =  (blastingRecipe.replaceAll("\\s","")).split(",");
                DeimosRecipeGenerator.createSmeltingJson(rawMetalSet[0], rawMetalSet[1], 200, Float.parseFloat(rawMetalSet[2]));
            }
        }

        if (unpacking_enable) {
            for (String unpackingRecipe : unpacking_list) {
                String[] unpackingSet =  (unpackingRecipe.replaceAll("\\s","")).split(",");
                DeimosRecipeGenerator.createItemConvertorJson(unpackingSet[0], unpackingSet[1], Integer.parseInt(unpackingSet[2]));
            }
        }

//         Backported Recipes
//         26.1 becomes official
//        if (backport_name_tag_enable)
//            DeimosRecipeGenerator.createShapelessRecipeJson(Lists.newArrayList("paper", "#c:nuggets"), "name_tag", 1);
//
//         1.21.9 becomes official
//         added in 1.20.3, officially in 1.21
//        if (backport_copper_trapdoor_enable)
//            DeimosRecipeGenerator.createShapedRecipeJson(Lists.newArrayList("copper_ingot"), Lists.newArrayList("AA", "AA"), "copper_trapdoor", 2);
//
//         1.21.6 becomes official
//        if (backport_saddle_enable)
//            DeimosRecipeGenerator.createShapedRecipeJson(Lists.newArrayList("leather", "iron_ingot"), Lists.newArrayList(" A ", "ABA"), "saddle", 1);
//        if (backport_lead_enable)
//            DeimosRecipeGenerator.createShapedRecipeJson(Lists.newArrayList("string"), Lists.newArrayList("AA ", "AA ", "  A"), "lead", 2);
//
//         1.21.5 becomes official
//        if (backport_lodestone_enable)
//            DeimosRecipeGenerator.createShapedRecipeJson(Lists.newArrayList("chiseled_stone_bricks", "iron_ingot"), Lists.newArrayList("AAA", "ABA", "AAA"), "lodestone", 1);
//
//         1.21.2 becomes official
//         added in 1.17, made accessible using datapack in 1.19.3, officially in 1.21.2
//        if (backport_bundle_enable)
//            DeimosRecipeGenerator.createShapedRecipeJson(Lists.newArrayList("string", "leather"), Lists.newArrayList("A", "B"), "bundle", 1);


        // generating recipes from lists instead of generating them dynamically
        if (only_use_default_lists_for_dynamic_recipes) {
            // Stairs recipes
            if (better_stairs_crafting_enable || stairs_to_blocks_enable || alternative_stairs_to_blocks_enable) {
                for (String entry : stairs_blocks_default_list) {
                    String[] parts = entry.replaceAll("\\s", "").split(",");
                    if (parts.length < 2 || parts[0].isEmpty() || parts[1].isEmpty()) continue;

                    String stair = parts[0];
                    String block = parts[1];

                    if (better_stairs_crafting_enable) {
                        DeimosRecipeGenerator.createShapedRecipeJson(
                                Lists.newArrayList(block),
                                Lists.newArrayList("# ", "##"),
                                stair,
                                better_stairs_crafting_amount
                        );
                    }

                    if (stairs_to_blocks_enable) {
                        DeimosRecipeGenerator.createItemConvertorJson(stair, block, stairs_to_blocks_amount);
                    }

                    if (alternative_stairs_to_blocks_enable) {
                        DeimosRecipeGenerator.createShapedRecipeJson(
                                Lists.newArrayList(stair),
                                Lists.newArrayList("##", "##"),
                                block,
                                alternative_stairs_to_blocks_amount
                        );
                    }
                }
            }

            // Slabs recipes
            if (slabs_to_blocks_enable) {
                for (String entry : slabs_blocks_default_list) {
                    String[] parts = entry.replaceAll("\\s", "").split(",");
                    if (parts.length < 2 || parts[0].isEmpty() || parts[1].isEmpty()) continue;

                    String slab = parts[0];
                    String block = parts[1];

                    DeimosRecipeGenerator.createShapelessRecipeJson(
                            Lists.newArrayList(slab, slab),
                            block,
                            slabs_to_blocks_amount
                    );
                }
            }

            // Walls recipes
            if (walls_to_blocks_enable) {
                for (String entry : walls_blocks_default_list) {
                    String[] parts = entry.replaceAll("\\s", "").split(",");
                    if (parts.length < 2 || parts[0].isEmpty() || parts[1].isEmpty()) continue;

                    String wall = parts[0];
                    String block = parts[1];

                    DeimosRecipeGenerator.createItemConvertorJson(wall, block, walls_to_blocks_amount);
                }
            }

            // Raw metal block blasting & smelting recipes
            if (blasting_raw_metal_blocks_enable || smelting_raw_metal_blocks_enable) {
                for (String entry : raw_blasting_default_list) {
                    String[] parts = entry.replaceAll("\\s", "").split(",");
                    if (parts.length < 4 || Arrays.asList(parts).contains("")) continue;

                    String input = parts[1];
                    String output = parts[2];
                    float xp = 9 * Float.parseFloat(parts[3]);

                    if (blasting_raw_metal_blocks_enable) {
                        DeimosRecipeGenerator.createBlastingJson(input, output, blasting_raw_metal_blocks_cookingtime, xp);
                    }

                    if (smelting_raw_metal_blocks_enable) {
                        DeimosRecipeGenerator.createSmeltingJson(input, output, 2 * blasting_raw_metal_blocks_cookingtime, xp);
                    }
                }
            }

            // Stone blasting recipes
            if (blasting_stone_enable) {
                for (String entry : stone_blasting_default_list) {
                    String[] parts = entry.replaceAll("\\s", "").split(",");
                    if (parts.length < 3 || Arrays.asList(parts).contains("")) continue;

                    String ingredient = parts[0];
                    String output = parts[1];
                    float xp = Float.parseFloat(parts[2]);

                    DeimosRecipeGenerator.createBlastingJson(ingredient, output, 100, xp);
                }
            }

            if (use_stone_crafting_materials_enable) {
                // Dispenser
                DeimosRecipeGenerator.createShapedRecipeJson(
                        Lists.newArrayList("#minecraft:stone_crafting_materials", "minecraft:bow", "minecraft:redstone"),
                        Lists.newArrayList("###", "#B#", "#R#"),
                        "minecraft:dispenser",
                        1
                );

                // Dropper
                DeimosRecipeGenerator.createShapedRecipeJson(
                        Lists.newArrayList("#minecraft:stone_crafting_materials", "minecraft:redstone"),
                        Lists.newArrayList("###", "# #", "#R#"),
                        "minecraft:dropper",
                        1
                );

                // Lever
                DeimosRecipeGenerator.createShapedRecipeJson(
                        Lists.newArrayList("minecraft:stick", "#minecraft:stone_crafting_materials"),
                        Lists.newArrayList("X", "#"),
                        "minecraft:lever",
                        1
                );

                // Observer
                DeimosRecipeGenerator.createShapedRecipeJson(
                        Lists.newArrayList("#minecraft:stone_crafting_materials", "minecraft:redstone", "minecraft:quartz"),
                        Lists.newArrayList("###", "RRQ", "###"),
                        "minecraft:observer",
                        1
                );

                // Piston
                DeimosRecipeGenerator.createShapedRecipeJson(
                        Lists.newArrayList("#minecraft:planks", "#minecraft:stone_crafting_materials", "minecraft:iron_ingot", "minecraft:redstone"),
                        Lists.newArrayList("PPP", "#I#", "#R#"),
                        "minecraft:piston",
                        1
                );
            }
        }
    }
}
