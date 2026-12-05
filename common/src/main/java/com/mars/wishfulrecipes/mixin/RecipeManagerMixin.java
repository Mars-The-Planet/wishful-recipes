package com.mars.wishfulrecipes.mixin;

import com.google.common.collect.Lists;
import com.google.gson.*;
import com.mars.deimos.datagen.DeimosRecipeGenerator;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.Reader;
import java.util.*;

import static com.mars.wishfulrecipes.CommonClass.alreadyGeneratedRecipes;
import static com.mars.wishfulrecipes.CommonClass.itemsInTags;
import static com.mars.wishfulrecipes.WishfulRecipesConfig.*;


@Mixin(RecipeManager.class)
public abstract class RecipeManagerMixin {

    @Unique
    private static final Set<String> COBBLESTONE_TAGS = Set.of(
            "c:cobblestones/normal",
            "c:cobblestones",
            "forge:cobblestone/normal",
            "forge:cobblestone"
    );

    @Inject(method = "prepare", at = @At(value = "TAIL"))
    private void interceptPrepare(ResourceManager resourceManager, ProfilerFiller profiler, CallbackInfoReturnable<RecipeMap> cir) {
        if (alreadyGeneratedRecipes || only_use_default_lists_for_dynamic_recipes) return;

        List<JsonElement> loadedRecipes = new ArrayList<>();

        // Intercept and parse raw JSON files using listResources
        for (Map.Entry<Identifier, Resource> entry : resourceManager.listResources("recipe", id -> id.getPath().endsWith(".json")).entrySet()) {
            try (Reader reader = entry.getValue().openAsReader()) {
                loadedRecipes.add(JsonParser.parseReader(reader));
            } catch (Exception ignored) {}
        }

        // Key - Raw Metal Item
        // 0 - Raw Metal Item
        // 1 - Metal Item
        // 2 - Raw Metal Block
        // 3 - Metal Block
        // 4 - exp
        // "" - missing
        Map<String, String[]> isRawMetal = new HashMap<>();

        // is it ever part of a stonecutting recipe
        Set<String> isStone = new HashSet<>();

        Map<String, String> stairsBlocks = new HashMap<>();
        Map<String, String> slabsBlocks = new HashMap<>();
        Map<String, String> wallsBlocks = new HashMap<>();
        // ingredient, result
        Map<String, String[]> blastingStone = new HashMap<>();

        // first recipe loop
        for (JsonElement recipeElement : loadedRecipes) {
            try {
                JsonObject recipe = recipeElement.getAsJsonObject();
                String result = getResult(recipe);
                if (result == null) {
                    //System.out.println("SKIPPED (Result was null): " + recipe);
                    continue;
                }

                // looking for items in stonecutting recipes
                if (getIngredients(recipe).length > 0 && blasting_stone_enable && Objects.equals(getType(recipe), "minecraft:stonecutting")) {
                    isStone.addAll(Arrays.asList(getIngredients(recipe)));
                }

                // checking whether item has a blasting recipe
                if (blasting_raw_metal_blocks_enable && Objects.equals(getType(recipe), "minecraft:blasting")) {
                    String[] ingredients = getIngredients(recipe);
                    for (String ingredient : ingredients) {
                        if (!isRawMetal.containsKey(ingredient)) {
                            isRawMetal.put(ingredient, new String[]{ingredient, result, "", "", String.valueOf(getExp(recipe))});
                        }
                    }
                }

                // slabs to blocks
                if (hasSlabPattern(recipe) && slabs_to_blocks_enable) {
                    String[] keys = getKeys(recipe);

                    for (String key : keys) {
                        if (key == null) continue;
                        //System.out.println("\"" + result + ", " + key + "\",");
                        slabsBlocks.put(result, key);
                    }
                }

                if (hasStairsPattern(recipe)) {
                    String[] keys = getKeys(recipe);

                    for (String key : keys) {
                        if (key == null) continue;
                        //System.out.println("\"" + result + ", " + key + "\",");
                        stairsBlocks.put(result, key);
                    }
                }

                // walls to blocks
                if (hasWallPattern(recipe) && walls_to_blocks_enable) {
                    String[] keys = getKeys(recipe);

                    for (String key : keys) {
                        if (key == null) continue;
                        //System.out.println("\"" + result + ", " + key + "\",");
                        wallsBlocks.put(result, key);
                    }
                }

                // use use_stone_crafting_materials tag instead of cobblestone
                if (use_stone_crafting_materials_enable && use_stone_crafting_materials_list.contains(result)) {
                    JsonObject recipeCopy = recipe.deepCopy();
                    boolean modified = false;

                    // 1. SHAPED RECIPES (Checking the "key" object)
                    if (recipeCopy.has("key") && recipeCopy.get("key").isJsonObject()) {
                        JsonObject keyObject = recipeCopy.getAsJsonObject("key");

                        for (Map.Entry<String, JsonElement> entry : keyObject.entrySet()) {
                            if (isCobblestoneIngredient(entry.getValue())) {
                                // 1.21.2+ Standard: Replace the entire definition with a primitive string
                                entry.setValue(new com.google.gson.JsonPrimitive("#minecraft:stone_crafting_materials"));
                                modified = true;
                            }
                        }
                    }

                    // 2. SHAPELESS RECIPES (Checking the "ingredients" array)
                    if (recipeCopy.has("ingredients") && recipeCopy.get("ingredients").isJsonArray()) {
                        JsonArray ingredientsArray = recipeCopy.getAsJsonArray("ingredients");

                        for (int i = 0; i < ingredientsArray.size(); i++) {
                            if (isCobblestoneIngredient(ingredientsArray.get(i))) {
                                // 1.21.2+ Standard: Overwrite the element in the array with a primitive string
                                ingredientsArray.set(i, new com.google.gson.JsonPrimitive("#minecraft:stone_crafting_materials"));
                                modified = true;
                            }
                        }
                    }

                    if (modified) {
                        DeimosRecipeGenerator.RECIPES.add(recipeCopy);
                    }
                }
            }
            catch (Exception ignored) {}
        }

        // second recipe loop
        for (JsonElement recipeElement : loadedRecipes) {
            try {
                JsonObject recipe = recipeElement.getAsJsonObject();
                String result = getResult(recipe);
                if (result == null) continue;

                // to check for the rest of metal blasting properties
                if (blasting_raw_metal_blocks_enable && (hasFullBlockPattern(recipe) || isMekanismRawBlockPattern(recipe))) {
                    String[] keys = getKeys(recipe);

                    for (String key : keys) {
                        if (key == null) continue;

                        // for raw metal blocks
                        if (isRawMetal.containsKey(key)) {
                            String[] items = isRawMetal.get(key);
                            items[2] = result;
                            isRawMetal.put(key, items);
                        }

                        // for metal blocks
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
                    String[] ingredients = getIngredients(recipe);

                    for (String ingredient : ingredients) {
                        if (isStone.contains(ingredient) || isStone.contains(result)) {
                            //System.out.println("\"" + ingredient + ", " + result + ", " + getExp(recipe) + "\",");
                            blastingStone.put(ingredient, new String[]{result, String.valueOf(getExp(recipe))});
                        }
                    }
                }
            }
            catch (Exception ignored) {}
        }

        // fill and replace dynamic recipes with default values
        if (use_default_lists_for_dynamic_recipes) {
            for (String stairsEntry : stairs_blocks_default_list) {
                String[] stairsSet = (stairsEntry.replaceAll("\\s","")).split(",");
                stairsBlocks.put(stairsSet[0], stairsSet[1]);
            }

            for (String slabsEntry : slabs_blocks_default_list) {
                String[] slabsSet = (slabsEntry.replaceAll("\\s","")).split(",");
                slabsBlocks.put(slabsSet[0], slabsSet[1]);
            }

            for (String wallsEntry : walls_blocks_default_list) {
                String[] wallsSet = (wallsEntry.replaceAll("\\s","")).split(",");
                wallsBlocks.put(wallsSet[0], wallsSet[1]);
            }

            for (String rawBlastingEntry : raw_blasting_default_list) {
                String[] rawMetalSet = (rawBlastingEntry.replaceAll("\\s","")).split(",");
                isRawMetal.put(rawMetalSet[0], new String[]{rawMetalSet[0], "Not an empty string", rawMetalSet[1], rawMetalSet[2], rawMetalSet[3]});
            }

            for (String stoneBlastingEntry : stone_blasting_default_list) {
                String[] stoneSet = (stoneBlastingEntry.replaceAll("\\s","")).split(",");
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
                    DeimosRecipeGenerator.createShapedRecipeJson(Lists.newArrayList(stair), Lists.newArrayList("##", "##"), stairsBlocks.get(stair), alternative_stairs_to_blocks_amount);
                }
            }
        }
        if (slabs_to_blocks_enable) {
            for (String slab : slabsBlocks.keySet()) {
                DeimosRecipeGenerator.createShapelessRecipeJson(Lists.newArrayList(slab, slab), slabsBlocks.get(slab), slabs_to_blocks_amount);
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
                if (blasting_raw_metal_blocks_enable)
                    DeimosRecipeGenerator.createBlastingJson(items[2], items[3], blasting_raw_metal_blocks_cookingtime, 9 * Float.parseFloat(items[4]));
                if (smelting_raw_metal_blocks_enable)
                    DeimosRecipeGenerator.createSmeltingJson(items[2], items[3], 2 * blasting_raw_metal_blocks_cookingtime, 9 * Float.parseFloat(items[4]));
            }
        }
        if (blasting_stone_enable) {
            for (String ingredient : blastingStone.keySet()) {
                String[] output = blastingStone.get(ingredient);
                //System.out.println("IN: " + ingredient + ", OUTPUT: 0: " + output[0] + ", 1: " + output[1]);
                DeimosRecipeGenerator.createBlastingJson(ingredient, output[0], 100, Float.parseFloat(output[1]));
            }
        }

        alreadyGeneratedRecipes = true;
    }

    // === Helper methods ===

    @Unique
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

    @Unique
    private static boolean itemExists(String id) {
        Identifier identifier = id == null ? null : Identifier.tryParse(id);
        return identifier != null && BuiltInRegistries.ITEM.containsKey(identifier);
    }

    @Unique
    private static String getType(JsonObject recipe) {
        if (!recipe.has("type")) return null;

        JsonElement typeElement = recipe.get("type");
        if (!typeElement.isJsonPrimitive() || !typeElement.getAsJsonPrimitive().isString()) return null;

        return typeElement.getAsString();
    }

    @Unique
    private static float getExp(JsonObject recipe) {
        if (!recipe.has("experience")) return 0;

        JsonElement expElement = recipe.get("experience");
        if (!expElement.isJsonPrimitive() || !expElement.getAsJsonPrimitive().isNumber()) return 0;

        return expElement.getAsFloat();
    }

    @Unique
    private static String getResult(JsonObject recipe) {
        if (!recipe.has("result")) return null;
        JsonElement resultElement = recipe.get("result");

        // 1.21.3 format: Result can be just a primitive string e.g. "minecraft:iron_block"
        if (resultElement.isJsonPrimitive() && resultElement.getAsJsonPrimitive().isString()) {
            String result = resultElement.getAsString();
            if (itemExists(result)) return result;
        }

        // Fallback for object format e.g. {"id": "minecraft:iron_block", "count": 1}
        if (resultElement.isJsonObject()) {
            JsonObject resultObject = resultElement.getAsJsonObject();
            if (resultObject.has("id")) {
                String result = resultObject.get("id").getAsString();
                if (itemExists(result)) return result;
            }
        }

        return null;
    }

    @Unique
    private static int getCount(JsonObject recipe) {
        if (!recipe.has("result")) return 0;
        JsonElement resultElement = recipe.get("result");

        // 1.21.3 format: If it's just a string, count implicitly defaults to 1
        if (resultElement.isJsonPrimitive() && resultElement.getAsJsonPrimitive().isString()) {
            return 1;
        }

        if (resultElement.isJsonObject()) {
            JsonObject resultObject = resultElement.getAsJsonObject();
            if (resultObject.has("count")) {
                return resultObject.get("count").getAsInt();
            }
            return 1; // Explicit object without a count also defaults to 1
        }

        return 0;
    }

    @Unique
    private static String[] getIngredients(JsonObject recipe) {
        List<String> ingredientsList = new ArrayList<>();

        if (recipe != null && recipe.isJsonObject()) {
            if (recipe.has("ingredient")) {
                JsonElement ingredientElement = recipe.get("ingredient");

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

    @Unique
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

    @Unique
    private static void extractItemString(JsonElement element, List<String> list) {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            String str = element.getAsString();
            if (str.startsWith("#")) {
                String tag = str.substring(1);
                if (itemsInTags.containsKey(tag)) {
                    List<String> items = itemsInTags.get(tag);
                    for (String item : items) {
                        if (itemExists(item)) {
                            list.add(item);
                        }
                    }
                }
            } else if (itemExists(str)){
                list.add(str);
            }
        } else if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();

            // 1.21.2+ uses "id", legacy uses "item"
            if (obj.has("item")) {
                String item = obj.get("item").getAsString();
                if (itemExists(item))   list.add(item);
            } else if (obj.has("id")) {
                String item = obj.get("id").getAsString();
                if (itemExists(item))   list.add(item);
            } else if (obj.has("tag")) {
                String tag = obj.get("tag").getAsString();
                if (itemsInTags.containsKey(tag)) {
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
        JsonElement ingredientElement = entry;

        boolean isCobblestone = false;

        if (ingredientElement.isJsonPrimitive() && ingredientElement.getAsJsonPrimitive().isString()) {
            if (ingredientElement.getAsString().equals("minecraft:cobblestone")) isCobblestone = true;
            if (ingredientElement.getAsString().equals("#c:cobblestones/normal")) isCobblestone = true;
        } else if (ingredientElement.isJsonObject()) {
            JsonObject ingredientObject = ingredientElement.getAsJsonObject();
            if (ingredientObject.has("item") && ingredientObject.get("item").isJsonPrimitive() && ingredientObject.get("item").getAsString().equals("minecraft:cobblestone")) {
                isCobblestone = true;
            } else if (ingredientObject.has("id") && ingredientObject.get("id").isJsonPrimitive() && ingredientObject.get("id").getAsString().equals("minecraft:cobblestone")) {
                isCobblestone = true;
            } else if (ingredientObject.has("item") && ingredientObject.get("item").isJsonPrimitive() && ingredientObject.get("item").getAsString().equals("#c:cobblestones/normal")) {
                isCobblestone = true;
            } else if (ingredientObject.has("id") && ingredientObject.get("id").isJsonPrimitive() && ingredientObject.get("id").getAsString().equals("#c:cobblestones/normal")) {
                isCobblestone = true;
            }
        }
        return isCobblestone;
    }

    // if rightAmount set to 0 it doesnt check for it
    @Unique
    private static String[] basePatternCheck(JsonObject recipe, int rightAmount, int rightPatternArraySize) {
        if (!getType(recipe).equals("minecraft:crafting_shaped")) return null;

        if (rightAmount != 0 && getCount(recipe) != rightAmount) return null;

        if (!recipe.has("pattern")) return null;

        JsonElement patternElem = recipe.get("pattern");
        if (!patternElem.isJsonArray()) return null;

        JsonArray patternArray = patternElem.getAsJsonArray();
        if (patternArray.size() != rightPatternArraySize) return null;

        String[] rows = new String[rightPatternArraySize];
        for (int i = 0; i < rightPatternArraySize; i++) {
            JsonElement rowElem = patternArray.get(i);
            if (!rowElem.isJsonPrimitive() || !rowElem.getAsJsonPrimitive().isString()) return null;
            rows[i] = rowElem.getAsString();
            if (rows[i].length() != 3) return null;
        }

        return rows;
    }

    @Unique
    private static boolean hasWallPattern(JsonObject recipe) {
        String[] rows = basePatternCheck(recipe, 6, 2);
        if (rows == null) return false;

        char c = rows[0].charAt(0);
        if (c == ' ') return false;

        String expectedLine = "" + c + c + c;
        return rows[0].equals(expectedLine) && rows[1].equals(expectedLine);
    }

    @Unique
    private static boolean hasFullBlockPattern(JsonObject recipe) {
        String[] rows = basePatternCheck(recipe, 1, 3);
        if (rows == null) return false;

        char c = rows[0].charAt(0);
        if (c == ' ') return false;

        String expectedLine = "" + c + c + c;
        return rows[0].equals(expectedLine) && rows[1].equals(expectedLine) && rows[2].equals(expectedLine);
    }

    @Unique
    private static boolean isMekanismRawBlockPattern(JsonObject recipe) {
        if (!getResult(recipe).contains("block")) return false;

        String[] rows = basePatternCheck(recipe, 1, 3);
        if (rows == null) return false;

        char c = rows[0].charAt(0);
        if (c == ' ') return false;

        String expected = "" + c + c + c;
        return rows[0].equals(expected) && rows[1].charAt(0) == c && rows[2].charAt(0) == c && rows[2].equals(expected);
    }

    @Unique
    private static boolean hasSlabPattern(JsonObject recipe) {
        String[] rows = basePatternCheck(recipe, 6, 1);
        if (rows == null) return false;

        char c = rows[0].charAt(0);
        if (c == ' ') return false;

        String expected = "" + c + c + c;
        return rows[0].equals(expected);
    }

    @Unique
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
