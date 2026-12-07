package com.grimalkinAspirant.minebent.data.recipe;

import com.grimalkinAspirant.minebent.MINEBENT;
import com.grimalkinAspirant.minebent.items.MINEBENTBlocks;
import com.grimalkinAspirant.minebent.items.MINEBENTItems;
import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.block.MSBlocks;
import com.mraof.minestuck.data.recipe.IrradiatingRecipeBuilder;
import com.mraof.minestuck.item.MSItems;
import com.mraof.minestuck.util.ExtraModTags;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.internal.NeoForgeItemTagsProvider;

import javax.annotation.ParametersAreNonnullByDefault;
import javax.swing.text.html.HTML;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class BENTRecipeProvider extends RecipeProvider {
    public BENTRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    @Override
    protected void buildRecipes(RecipeOutput recipeBuilder){
        //Shaped
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, MSItems.ACTION_CLAWS_DRAWN.get())
                .pattern("m m")
                .pattern("mwm")
                .pattern("w w")
                .define('m', Items.DIAMOND)
                .define('w', ItemTags.PLANKS)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MSItems.CAT_CLAWS_DRAWN.get())
                .pattern("m m")
                .pattern("mwm")
                .pattern("w w")
                .define('m', Items.IRON_INGOT)
                .define('w', ItemTags.PLANKS)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.WOODEN_CLAWS_DRAWN.get())
                .pattern("m m")
                .pattern("mwm")
                .pattern("w w")
                .define('m', ItemTags.PLANKS)
                .define('w', ItemTags.PLANKS)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.GOLD_CLAWS_DRAWN.get())
                .pattern("m m")
                .pattern("mwm")
                .pattern("w w")
                .define('m', Items.GOLD_INGOT)
                .define('w', ItemTags.PLANKS)
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.COPPER_CLAWS_DRAWN.get())
                .pattern("m m")
                .pattern("mwm")
                .pattern("w w")
                .define('m', Items.COPPER_INGOT)
                .define('w', ItemTags.PLANKS)
                .unlockedBy("has_gold_ingot", has(Items.COPPER_INGOT))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.SAWDUST_LIPSTICK.get())
                .pattern("b")
                .pattern("m")
                .define('b', MINEBENTItems.RUST_BLOOD)
                .define('m', ItemTags.PLANKS)
                .unlockedBy("has_rust_blood", has(MINEBENTItems.RUST_BLOOD))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.CHALKY_LIPSTICK.get())
                .pattern("b")
                .pattern("m")
                .define('b', MINEBENTItems.GOLD_BLOOD)
                .define('m', ItemTags.STONE_TOOL_MATERIALS)
                .unlockedBy("has_gold_blood", has(MINEBENTItems.GOLD_BLOOD))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MSItems.LIPSTICK.get())
                .pattern("b")
                .pattern("m")
                .define('b', MINEBENTItems.JADE_BLOOD)
                .define('m', Items.IRON_INGOT)
                .unlockedBy("has_jade_blood", has(MINEBENTItems.JADE_BLOOD))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.SIX_KARAT_LIPSTICK.get())
                .pattern("b")
                .pattern("m")
                .define('b', MINEBENTItems.TEAL_BLOOD)
                .define('m', Items.GOLD_INGOT)
                .unlockedBy("has_teal_blood", has(MINEBENTItems.TEAL_BLOOD))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.ICED_LIPSTICK.get())
                .pattern("b")
                .pattern("m")
                .define('b', MINEBENTItems.PURPLE_BLOOD)
                .define('m', Items.DIAMOND)
                .unlockedBy("has_purple_blood", has(MINEBENTItems.PURPLE_BLOOD))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MSItems.DEMONBANE_RAGRIPPER.get())
                .pattern(" t ")
                .pattern("tct")
                .pattern(" m ")
                .define('t', MINEBENTItems.TROLL_HORN)
                .define('c', MSItems.LIPSTICK_CHAINSAW)
                .define('m', MINEBENTItems.MIRTHFUL_ESSENCE)
                .unlockedBy("has_mirthful_essence", has(MINEBENTItems.MIRTHFUL_ESSENCE))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.STONE_CANE.get())
                .pattern("  m")
                .pattern(" c ")
                .pattern("m  ")
                .define('m', ItemTags.STONE_TOOL_MATERIALS)
                .define('c', MSItems.CANE)
                .unlockedBy("has_cobblestone", has(ItemTags.STONE_TOOL_MATERIALS))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.GOLD_CANE.get())
                .pattern("  m")
                .pattern(" c ")
                .pattern("m  ")
                .define('m', Items.GOLD_INGOT)
                .define('c', MSItems.CANE)
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.DIAMOND_CANE.get())
                .pattern("  m")
                .pattern(" c ")
                .pattern("m  ")
                .define('m', Items.DIAMOND)
                .define('c', MSItems.CANE)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.WOODEN_CLUB.get())
                .pattern("m  ")
                .pattern(" m ")
                .pattern("  s")
                .define('m', ItemTags.PLANKS)
                .define('s', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.STONE_CLUB.get())
                .pattern("m  ")
                .pattern(" m ")
                .pattern("  s")
                .define('m', ItemTags.STONE_TOOL_MATERIALS)
                .define('s', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_cobblestone", has(ItemTags.STONE_TOOL_MATERIALS))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MSItems.METAL_BAT.get())
                .pattern("m  ")
                .pattern(" m ")
                .pattern("  s")
                .define('m', Items.IRON_INGOT)
                .define('s', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.GOLD_CLUB.get())
                .pattern("m  ")
                .pattern(" m ")
                .pattern("  s")
                .define('m', Items.GOLD_INGOT)
                .define('s', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.DIAMOND_CLUB.get())
                .pattern("m  ")
                .pattern(" m ")
                .pattern("  s")
                .define('m', Items.DIAMOND)
                .define('s', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.STONE_LANCE.get())
                .pattern("sm ")
                .pattern("mm ")
                .pattern("  t")
                .define('m', ItemTags.STONE_TOOL_MATERIALS)
                .define('s', Items.STONE_SWORD)
                .define('t', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_cobblestone", has(ItemTags.STONE_TOOL_MATERIALS))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.GOLD_LANCE.get())
                .pattern("sm ")
                .pattern("mm ")
                .pattern("  t")
                .define('m', Items.GOLD_INGOT)
                .define('s', Items.GOLDEN_SWORD)
                .define('t', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.DIAMOND_LANCE.get())
                .pattern("sm ")
                .pattern("mm ")
                .pattern("  t")
                .define('m', ItemTags.STONE_TOOL_MATERIALS)
                .define('s', Items.STONE_SWORD)
                .define('t', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MSItems.JOUSTING_LANCE.get())
                .pattern("sm ")
                .pattern("mm ")
                .pattern("  t")
                .define('m', Items.IRON_INGOT)
                .define('s', Items.IRON_SWORD)
                .define('t', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.DIAMOND_SICKLE.get())
                .pattern("mm ")
                .pattern("  m")
                .pattern(" s ")
                .define('m', Items.DIAMOND)
                .define('s', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.GOLD_SICKLE.get())
                .pattern("mm ")
                .pattern("  m")
                .pattern(" s ")
                .define('m', Items.GOLD_INGOT)
                .define('s', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.STONE_SICKLE.get())
                .pattern("mm ")
                .pattern("  m")
                .pattern(" s ")
                .define('m', ItemTags.STONE_TOOL_MATERIALS)
                .define('s', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_cobblestone", has(ItemTags.STONE_TOOL_MATERIALS))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.WOODEN_SICKLE.get())
                .pattern("mm ")
                .pattern("  m")
                .pattern(" s ")
                .define('m', ItemTags.PLANKS)
                .define('s', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MINEBENTItems.CHERUB_KEY.get())
                .pattern("z")
                .pattern("b")
                .pattern("d")
                .define('z', MSItems.ZILLIUM_SKITTLES)
                .define('b', Items.BONE_BLOCK)
                .define('d', Items.DRAGON_HEAD)
                .unlockedBy("has_zillium_skittles", has(MSItems.ZILLIUM_SKITTLES))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, MINEBENTItems.ROCKET_SHOES.get())
                .pattern("u u")
                .pattern("r r")
                .pattern("g g")
                .define('u', MSItems.RAW_URANIUM)
                .define('r', MINEBENTItems.RUBY)
                .define('g', Items.GUNPOWDER)
                .unlockedBy("has_ruby", has(MINEBENTItems.RUBY))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, MINEBENTItems.ROCKET_PACK.get())
                .pattern("rur")
                .pattern("rrr")
                .pattern("g g")
                .define('u', MSItems.RAW_URANIUM)
                .define('r', MINEBENTItems.RUBY)
                .define('g', Items.GUNPOWDER)
                .unlockedBy("has_ruby", has(MINEBENTItems.RUBY))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, MINEBENTBlocks.RUBY_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', MINEBENTItems.RUBY.get())
                .unlockedBy("has_ruby", has(MINEBENTItems.RUBY.get()))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, MINEBENTItems.SUNHAT.get())
                .pattern("###")
                .pattern("#j#")
                .define('#', Items.RED_WOOL)
                .define('j', MINEBENTItems.JADE_BLOOD)
                .unlockedBy("has_jade_blood", has(MINEBENTItems.JADE_BLOOD))
                .save(recipeBuilder);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, MSItems.HOOD_OF_THE_HUNTRESS.get())
                .pattern("###")
                .pattern("# #")
                .define('#', Items.BLUE_WOOL)
                .unlockedBy("has_blue_wool", has(Items.BLUE_WOOL))
                .save(recipeBuilder);
        //Smithing Table

        //Furnace
//        SimpleCookingRecipeBuilder.smelting(Ingredient.of(MINEBENTItems.SMALL_GRUB.get()),
//                RecipeCategory.FOOD,
//                MINEBENTItems.COOKED_SMALL_GRUB.get(), 0.35f, 200)
//                .unlockedBy("has_small_grub", has(MINEBENTItems.SMALL_GRUB.get()))
//                .save(recipeBuilder);
//        SimpleCookingRecipeBuilder.smelting(Ingredient.of(MINEBENTItems.BIG_GRUB.get()),
//                        RecipeCategory.FOOD,
//                        MINEBENTItems.COOKED_BIG_GRUB.get(), 0.35f, 200)
//                .unlockedBy("has_big_grub", has(MINEBENTItems.BIG_GRUB.get()))
//                .save(recipeBuilder);
//        SimpleCookingRecipeBuilder.smelting(Ingredient.of(MINEBENTItems.BUG_MEAT.get()),
//                        RecipeCategory.FOOD,
//                        MINEBENTItems.COOKED_BUG_MEAT.get(), 0.35f, 200)
//                .unlockedBy("has_bug_meat", has(MINEBENTItems.BUG_MEAT.get()))
//                .save(recipeBuilder);
//        SimpleCookingRecipeBuilder.smoking(Ingredient.of(MINEBENTItems.SMALL_GRUB.get()),
//                        RecipeCategory.FOOD,
//                        MINEBENTItems.COOKED_SMALL_GRUB.get(), 0.35f, 100)
//                .unlockedBy("has_small_grub", has(MINEBENTItems.SMALL_GRUB.get()))
//                .save(recipeBuilder);
//        SimpleCookingRecipeBuilder.smoking(Ingredient.of(MINEBENTItems.BIG_GRUB.get()),
//                        RecipeCategory.FOOD,
//                        MINEBENTItems.COOKED_BIG_GRUB.get(), 0.35f, 100)
//                .unlockedBy("has_big_grub", has(MINEBENTItems.BIG_GRUB.get()))
//                .save(recipeBuilder);
//        SimpleCookingRecipeBuilder.smoking(Ingredient.of(MINEBENTItems.BUG_MEAT.get()),
//                        RecipeCategory.FOOD,
//                        MINEBENTItems.COOKED_BUG_MEAT.get(), 0.35f, 100)
//                .unlockedBy("has_bug_meat", has(MINEBENTItems.BUG_MEAT.get()))
//                .save(recipeBuilder);
//        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(MINEBENTItems.SMALL_GRUB.get()),
//                        RecipeCategory.FOOD,
//                        MINEBENTItems.COOKED_SMALL_GRUB.get(), 0.35f, 600)
//                .unlockedBy("has_small_grub", has(MINEBENTItems.SMALL_GRUB.get()))
//                .save(recipeBuilder);
//        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(MINEBENTItems.BIG_GRUB.get()),
//                        RecipeCategory.FOOD,
//                        MINEBENTItems.COOKED_BIG_GRUB.get(), 0.35f, 600)
//                .unlockedBy("has_big_grub", has(MINEBENTItems.BIG_GRUB.get()))
//                .save(recipeBuilder);
//        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(MINEBENTItems.BUG_MEAT.get()),
//                        RecipeCategory.FOOD,
//                        MINEBENTItems.COOKED_BUG_MEAT.get(), 0.35f, 600)
//                .unlockedBy("has_bug_meat", has(MINEBENTItems.BUG_MEAT.get()))
//                .save(recipeBuilder);
        //Shapeless
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BONE_MEAL, 3)
                .requires(MINEBENTItems.TROLL_HORN.get())
                .unlockedBy("has_troll_horn", has(MINEBENTItems.TROLL_HORN))
                .save(recipeBuilder, ResourceLocation.fromNamespaceAndPath(MINEBENT.MODID, "bone_meal_from_troll_horn"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, MINEBENTItems.RUBY.get(), 9)
                .requires(MINEBENTBlocks.RUBY_BLOCK.get())
                .unlockedBy("has_ruby", has(MINEBENTItems.RUBY))
                .unlockedBy("has_ruby_block", has(MINEBENTBlocks.RUBY_BLOCK.get()))
                .save(recipeBuilder, ResourceLocation.fromNamespaceAndPath(MINEBENT.MODID, "ruby_from_block"));

        //
        BENTGristCostsProvider.buildRecipes(recipeBuilder);
        BENTCombinationsProvider.buildRecipes(recipeBuilder);

    }
}
