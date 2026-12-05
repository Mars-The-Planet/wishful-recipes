package com.mars.wishfulrecipes;

import com.google.common.collect.Lists;
import com.google.gson.*;
import com.mars.deimos.datagen.DeimosRecipeGenerator;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Unique;

import java.util.*;

import static com.mars.wishfulrecipes.CommonClass.itemsInTags;
import static com.mars.wishfulrecipes.WishfulRecipesConfig.*;

public final class WishfulRecipeGeneration {
    private static final Logger LOGGER = LogUtils.getLogger();

    private static final Set<String> COBBLESTONE_TAGS = Set.of(
            "c:cobblestones/normal",
            "c:cobblestones",
            "forge:cobblestone/normal",
            "forge:cobblestone"
    );

    private WishfulRecipeGeneration() {}

    public static void generate(List<JsonElement> loadedRecipes) {
        if (only_use_default_lists_for_dynamic_recipes) return;

        // Key - Raw Metal Item
        // 0 - Raw Metal Item
        // 1 - Metal Item
        // 2 - Raw Metal Block
        // 3 - Metal Block
        // 4 - exp
        // "" - missing
        Map<String, String[]> isRawMetal = new HashMap<>();
        Set<String> isStone = new HashSet<>();

        Map<String, String> stairsBlocks = new HashMap<>();
        Map<String, String> slabsBlocks = new HashMap<>();
        Map<String, String> wallsBlocks = new HashMap<>();
        // ingredient -> [result, exp]
        Map<String, String[]> blastingStone = new HashMap<>();

        // first recipe loop
        for (JsonElement recipeElement : loadedRecipes) {
            try {
                JsonObject recipe = recipeElement.getAsJsonObject();
                String result = getResult(recipe);
                if (result == null) continue;

                if (getIngredients(recipe).length > 0 && blasting_stone_enable
                        && Objects.equals(getType(recipe), "minecraft:stonecutting")) {
                    isStone.addAll(Arrays.asList(getIngredients(recipe)));
                }

                if (blasting_raw_metal_blocks_enable && Objects.equals(getType(recipe), "minecraft:blasting")) {
                    for (String ingredient : getIngredients(recipe)) {
                        if (!isRawMetal.containsKey(ingredient)) {
                            isRawMetal.put(ingredient,
                                    new String[]{ingredient, result, "", "", String.valueOf(getExp(recipe))});
                        }
                    }
                }

                if (hasSlabPattern(recipe) && slabs_to_blocks_enable) {
                    for (String key : getKeys(recipe)) {
                        if (key == null) continue;
                        slabsBlocks.put(result, key);
                    }
                }

                if (hasStairsPattern(recipe)) {
                    for (String key : getKeys(recipe)) {
                        if (key == null) continue;
                        stairsBlocks.put(result, key);
                    }
                }

                if (hasWallPattern(recipe) && walls_to_blocks_enable) {
                    for (String key : getKeys(recipe)) {
                        if (key == null) continue;
                        wallsBlocks.put(result, key);
                    }
                }

                if (use_stone_crafting_materials_enable && use_stone_crafting_materials_list.contains(result)) {
                    JsonObject recipeCopy = recipe.deepCopy();
                    boolean modified = false;

                    if (recipeCopy.has("key") && recipeCopy.get("key").isJsonObject()) {
                        JsonObject keyObject = recipeCopy.getAsJsonObject("key");
                        for (Map.Entry<String, JsonElement> entry : keyObject.entrySet()) {
                            if (isCobblestoneIngredient(entry.getValue())) {
                                entry.setValue(new JsonPrimitive("#minecraft:stone_crafting_materials"));
                                modified = true;
                            }
                        }
                    }

                    if (recipeCopy.has("ingredients") && recipeCopy.get("ingredients").isJsonArray()) {
                        JsonArray ingredientsArray = recipeCopy.getAsJsonArray("ingredients");
                        for (int i = 0; i < ingredientsArray.size(); i++) {
                            if (isCobblestoneIngredient(ingredientsArray.get(i))) {
                                ingredientsArray.set(i, new JsonPrimitive("#minecraft:stone_crafting_materials"));
                                modified = true;
                            }
                        }
                    }

                    if (modified) {
                        DeimosRecipeGenerator.RECIPES.add(recipeCopy);
                    }
                }
            } catch (Exception e) {
                LOGGER.error("[WishfulRecipes] Error processing recipe in first loop", e);
            }
        }

        // second recipe loop
        for (JsonElement recipeElement : loadedRecipes) {
            try {
                JsonObject recipe = recipeElement.getAsJsonObject();
                String result = getResult(recipe);
                if (result == null) continue;

                if (blasting_raw_metal_blocks_enable
                        && (hasFullBlockPattern(recipe) || isMekanismRawBlockPattern(recipe))) {
                    for (String key : getKeys(recipe)) {
                        if (key == null) continue;

                        if (isRawMetal.containsKey(key)) {
                            String[] items = isRawMetal.get(key);
                            items[2] = result;
                            isRawMetal.put(key, items);
                        }

                        for (Map.Entry<String, String[]> entry : isRawMetal.entrySet()) {
                            String[] items = entry.getValue();
                            if (items[1].equals(key)) {
                                items[3] = result;
                                entry.setValue(items);
                            }
                        }
                    }
                }

                if (blasting_stone_enable && Objects.equals(getType(recipe), "minecraft:smelting")) {
                    for (String ingredient : getIngredients(recipe)) {
                        if (isStone.contains(ingredient) || isStone.contains(result)) {
                            blastingStone.put(ingredient, new String[]{result, String.valueOf(getExp(recipe))});
                        }
                    }
                }
            } catch (Exception ignored) {}
        }

        // fill and replace dynamic recipes with default values
        if (use_default_lists_for_dynamic_recipes) {
            for (String stairsEntry : stairs_blocks_default_list) {
                String[] stairsSet = (stairsEntry.replaceAll("\\s", "")).split(",");
                stairsBlocks.put(stairsSet[0], stairsSet[1]);
            }

            for (String slabsEntry : slabs_blocks_default_list) {
                String[] slabsSet = (slabsEntry.replaceAll("\\s", "")).split(",");
                slabsBlocks.put(slabsSet[0], slabsSet[1]);
            }

            for (String wallsEntry : walls_blocks_default_list) {
                String[] wallsSet = (wallsEntry.replaceAll("\\s", "")).split(",");
                wallsBlocks.put(wallsSet[0], wallsSet[1]);
            }

            for (String rawBlastingEntry : raw_blasting_default_list) {
                String[] rawMetalSet = (rawBlastingEntry.replaceAll("\\s", "")).split(",");
                isRawMetal.put(rawMetalSet[0], new String[]{rawMetalSet[0], "Not an empty string", rawMetalSet[1], rawMetalSet[2], rawMetalSet[3]});
            }

            for (String stoneBlastingEntry : stone_blasting_default_list) {
                String[] stoneSet = (stoneBlastingEntry.replaceAll("\\s", "")).split(",");
                blastingStone.put(stoneSet[0], new String[]{stoneSet[1], stoneSet[2]});
            }
        }

        // generate dynamic recipes
        if (better_stairs_crafting_enable || stairs_to_blocks_enable || alternative_stairs_to_blocks_enable) {
            for (String stair : stairsBlocks.keySet()) {
                if (better_stairs_crafting_enable) {
                    DeimosRecipeGenerator.createShapedRecipeJson(
                            Lists.newArrayList(stairsBlocks.get(stair)),
                            Lists.newArrayList("# ", "##"),
                            stair,
                            better_stairs_crafting_amount
                    );
                }

                if (stairs_to_blocks_enable) {
                    DeimosRecipeGenerator.createItemConvertorJson(stair, stairsBlocks.get(stair), stairs_to_blocks_amount);
                }

                if (alternative_stairs_to_blocks_enable) {
                    DeimosRecipeGenerator.createShapedRecipeJson(
                            Lists.newArrayList(stair),
                            Lists.newArrayList("##", "##"),
                            stairsBlocks.get(stair),
                            alternative_stairs_to_blocks_amount
                    );
                }
            }
        }
        if (slabs_to_blocks_enable) {
            for (String slab : slabsBlocks.keySet()) {
                DeimosRecipeGenerator.createShapelessRecipeJson(
                        Lists.newArrayList(slab, slab), slabsBlocks.get(slab), slabs_to_blocks_amount);
            }
        }
        if (walls_to_blocks_enable) {
            for (String wall : wallsBlocks.keySet()) {
                DeimosRecipeGenerator.createItemConvertorJson(wall, wallsBlocks.get(wall), walls_to_blocks_amount);
            }
        }
        if (blasting_raw_metal_blocks_enable || smelting_raw_metal_blocks_enable) {
            for (String key : isRawMetal.keySet()) {
                String[] items = isRawMetal.get(key);
                if (Arrays.asList(items).contains("")) continue;

                if (blasting_raw_metal_blocks_enable) {
                    DeimosRecipeGenerator.createBlastingJson(items[2], items[3],
                            blasting_raw_metal_blocks_cookingtime, 9 * Float.parseFloat(items[4]));
                }
                if (smelting_raw_metal_blocks_enable) {
                    DeimosRecipeGenerator.createSmeltingJson(items[2], items[3],
                            2 * blasting_raw_metal_blocks_cookingtime, 9 * Float.parseFloat(items[4]));
                }
            }
        }
        if (blasting_stone_enable) {
            for (String ingredient : blastingStone.keySet()) {
                String[] output = blastingStone.get(ingredient);
                DeimosRecipeGenerator.createBlastingJson(ingredient, output[0], 100, Float.parseFloat(output[1]));
            }
        }
    }

    // === Helper methods ===

    private static boolean isCobblestoneIngredient(JsonElement element) {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            String value = element.getAsString();
            return value.equals("minecraft:cobblestone")
                    || (value.startsWith("#") && COBBLESTONE_TAGS.contains(value.substring(1)));
        }

        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("item")
                    && obj.get("item").isJsonPrimitive()
                    && obj.get("item").getAsString().equals("minecraft:cobblestone")) {
                return true;
            }
            if (obj.has("tag") && obj.get("tag").isJsonPrimitive()) {
                String tag = obj.get("tag").getAsString();
                if (tag.startsWith("#")) tag = tag.substring(1);
                return COBBLESTONE_TAGS.contains(tag);
            }
            return false;
        }

        if (element.isJsonArray()) {
            for (JsonElement arrayItem : element.getAsJsonArray()) {
                if (isCobblestoneIngredient(arrayItem)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean itemExists(String id) {
        Identifier identifier = id == null ? null : Identifier.tryParse(id);
        return identifier != null && BuiltInRegistries.ITEM.containsKey(identifier);
    }

    private static String getSafeString(JsonElement element) {
        if (element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            return element.getAsString();
        }
        return null;
    }

    private static String getType(JsonObject recipe) {
        if (!recipe.has("type")) return null;
        return getSafeString(recipe.get("type"));
    }

    private static float getExp(JsonObject recipe) {
        if (!recipe.has("experience")) return 0;
        JsonElement expElement = recipe.get("experience");
        if (!expElement.isJsonPrimitive() || !expElement.getAsJsonPrimitive().isNumber()) return 0;
        return expElement.getAsFloat();
    }

    private static String getResult(JsonObject recipe) {
        if (!recipe.has("result")) return null;
        JsonElement resultElement = recipe.get("result");

        // Primitive string format (e.g. "minecraft:iron_block")
        String safeStr = getSafeString(resultElement);
        if (safeStr != null && itemExists(safeStr)) return safeStr;

        // Object format (e.g. {"id": "minecraft:iron_block", "count": 1})
        if (resultElement.isJsonObject()) {
            JsonObject resultObject = resultElement.getAsJsonObject();
            if (resultObject.has("id")) {
                String item = getSafeString(resultObject.get("id"));
                if (itemExists(item)) return item;
            } else if (resultObject.has("item")) {
                String item = getSafeString(resultObject.get("item"));
                if (itemExists(item)) return item;
            }
        }
        return null;
    }

    private static int getCount(JsonObject recipe) {
        if (!recipe.has("result")) return 0;
        JsonElement resultElement = recipe.get("result");

        if (getSafeString(resultElement) != null) {
            return 1; // Implicit default for string results
        }

        if (resultElement.isJsonObject()) {
            JsonObject resultObject = resultElement.getAsJsonObject();
            if (resultObject.has("count")) {
                JsonElement countElement = resultObject.get("count");
                if (countElement.isJsonPrimitive() && countElement.getAsJsonPrimitive().isNumber()) {
                    return countElement.getAsInt();
                }
            }
            return 1; // Explicit object without a count also defaults to 1
        }
        return 0;
    }

    private static String[] getIngredients(JsonObject recipe) {
        List<String> ingredientsList = new ArrayList<>();

        if (recipe != null && recipe.isJsonObject()) {
            JsonElement ingredientElement = null;

            // 26.3 changed SingleItemRecipe (Smelting/Blasting) to use "input" instead of "ingredient"
            if (recipe.has("input")) {
                ingredientElement = recipe.get("input");
            } else if (recipe.has("ingredient")) {
                ingredientElement = recipe.get("ingredient");
            } else if (recipe.has("ingredients")) {
                ingredientElement = recipe.get("ingredients");
            }

            if (ingredientElement != null) {
                if (ingredientElement.isJsonArray()) {
                    for (JsonElement ingItem : ingredientElement.getAsJsonArray()) {
                        extractItemString(ingItem, ingredientsList);
                    }
                } else {
                    extractItemString(ingredientElement, ingredientsList);
                }
            }
        }
        return ingredientsList.toArray(new String[0]);
    }

    private static String[] getKeys(JsonObject recipe) {
        List<String> items = new ArrayList<>();

        if (recipe == null || !recipe.isJsonObject()) {
            return new String[0];
        }

        if (recipe.has("key")) {
            JsonObject keyObject = recipe.getAsJsonObject("key");

            for (Map.Entry<String, JsonElement> entry : keyObject.entrySet()) {
                JsonElement ingredient = entry.getValue();

                if (ingredient.isJsonArray()) {
                    for (JsonElement alt : ingredient.getAsJsonArray()) {
                        extractItemString(alt, items);
                    }
                } else {
                    extractItemString(ingredient, items);
                }
            }
        }
        return items.toArray(new String[0]);
    }

    private static void extractItemString(JsonElement element, List<String> list) {
        String safeStr = getSafeString(element);

        if (safeStr != null) {
            if (safeStr.startsWith("#")) {
                String tag = safeStr.substring(1);
                if (itemsInTags != null && itemsInTags.containsKey(tag)) {
                    List<String> items = itemsInTags.get(tag);
                    for (String item : items) {
                        if (itemExists(item)) {
                            list.add(item);
                        }
                    }
                }
            } else {
                list.add(safeStr);
            }
        } else if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();

            // Extract safely using the new helper
            if (obj.has("item")) {
                String item = getSafeString(obj.get("item"));
                if (item != null && itemExists(item)) list.add(item);
            } else if (obj.has("id")) {
                String id = getSafeString(obj.get("id"));
                if (id != null && itemExists(id)) list.add(id);
            } else if (obj.has("tag")) {
                String tag = getSafeString(obj.get("tag"));
                if (tag != null && itemsInTags != null && itemsInTags.containsKey(tag)) {
                    List<String> items = itemsInTags.get(tag);
                    for (String item : items) {
                        if (itemExists(item)) {
                            list.add(item);
                        }
                    }
                }
            }
        }
    }

    private static boolean isIsCobblestone(JsonElement entry) {
        if (entry == null) return false;

        String safeStr = getSafeString(entry);
        if (safeStr != null) {
            return safeStr.equals("minecraft:cobblestone") || safeStr.equals("#c:cobblestones/normal");
        }

        if (entry.isJsonObject()) {
            JsonObject obj = entry.getAsJsonObject();

            if (obj.has("item")) {
                String item = getSafeString(obj.get("item"));
                if (item != null && (item.equals("minecraft:cobblestone") || item.equals("#c:cobblestones/normal"))) return true;
            }
            if (obj.has("id")) {
                String id = getSafeString(obj.get("id"));
                if (id != null && (id.equals("minecraft:cobblestone") || id.equals("#c:cobblestones/normal"))) return true;
            }
        }
        return false;
    }

    // if rightAmount set to 0 it doesnt check for it
    private static String[] basePatternCheck(JsonObject recipe, int rightAmount, int rightPatternArraySize) {
        if (!"minecraft:crafting_shaped".equals(getType(recipe))) return null;

        if (rightAmount != 0 && getCount(recipe) != rightAmount) return null;

        if (!recipe.has("pattern")) return null;

        JsonElement patternElem = recipe.get("pattern");
        if (!patternElem.isJsonArray()) return null;

        JsonArray patternArray = patternElem.getAsJsonArray();
        if (patternArray.size() != rightPatternArraySize) return null;

        String[] rows = new String[rightPatternArraySize];
        for (int i = 0; i < rightPatternArraySize; i++) {
            JsonElement rowElem = patternArray.get(i);

            // Protect pattern lines
            String rowStr = getSafeString(rowElem);
            if (rowStr == null || rowStr.length() != 3) return null;

            rows[i] = rowStr;
        }

        return rows;
    }

    private static boolean hasWallPattern(JsonObject recipe) {
        String[] rows = basePatternCheck(recipe, 6, 2);
        if (rows == null) return false;

        char c = rows[0].charAt(0);
        if (c == ' ') return false;

        String expectedLine = "" + c + c + c;
        return rows[0].equals(expectedLine) && rows[1].equals(expectedLine);
    }

    private static boolean hasFullBlockPattern(JsonObject recipe) {
        String[] rows = basePatternCheck(recipe, 1, 3);
        if (rows == null) return false;

        char c = rows[0].charAt(0);
        if (c == ' ') return false;

        String expectedLine = "" + c + c + c;
        return rows[0].equals(expectedLine) && rows[1].equals(expectedLine) && rows[2].equals(expectedLine);
    }

    private static boolean isMekanismRawBlockPattern(JsonObject recipe) {
        String result = getResult(recipe);
        if (result == null || !result.contains("block")) return false;

        String[] rows = basePatternCheck(recipe, 1, 3);
        if (rows == null) return false;

        char c = rows[0].charAt(0);
        if (c == ' ') return false;

        String expected = "" + c + c + c;
        return rows[0].equals(expected) && rows[1].charAt(0) == c && rows[2].charAt(0) == c && rows[2].equals(expected);
    }

    private static boolean hasSlabPattern(JsonObject recipe) {
        String[] rows = basePatternCheck(recipe, 6, 1);
        if (rows == null) return false;

        char c = rows[0].charAt(0);
        if (c == ' ') return false;

        String expected = "" + c + c + c;
        return rows[0].equals(expected);
    }

    private static boolean hasStairsPattern(JsonObject recipe) {
        String[] rows = basePatternCheck(recipe, 0, 3);
        if (rows == null) return false;

        char c = rows[0].charAt(0);
        if (c == ' ') return false;

        String expected0 = "" + c + "  ";
        String expected1 = "" + c + c + " ";
        String expected2 = "" + c + c + c;

        return rows[0].equals(expected0) && rows[1].equals(expected1) && rows[2].equals(expected2);
    }
}