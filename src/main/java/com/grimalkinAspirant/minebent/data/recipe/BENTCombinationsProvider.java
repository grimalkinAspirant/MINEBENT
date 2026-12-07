package com.grimalkinAspirant.minebent.data.recipe;

import com.grimalkinAspirant.minebent.MINEBENT;
import com.grimalkinAspirant.minebent.items.MINEBENTItems;
import com.grimalkinAspirant.minebent.items.MINEBENTTags;
import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.api.alchemy.recipe.combination.CombinationRecipeBuilder;
import com.mraof.minestuck.block.AspectTreeBlocks;
import com.mraof.minestuck.block.SkaiaBlocks;
import com.mraof.minestuck.item.MSItems;
import com.mraof.minestuck.util.MSTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

public class BENTCombinationsProvider {
    public static void buildRecipes(RecipeOutput consumer){
        CombinationRecipeBuilder.of(MINEBENTItems.EMPIRICISTS_WAND).input(MINEBENTItems.AHABS_CROSSHAIRS).and().input(MSTags.Items.MAGIC_WEAPON).build(consumer);
        CombinationRecipeBuilder.of(Items.EMERALD).input(MINEBENTItems.RUBY).or().input(Items.GREEN_DYE).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.RUBY).input(Items.EMERALD).or().input(Items.RED_DYE).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.DRAGON_PACK).input(MINEBENTItems.ROCKET_PACK).and().input(Items.ELYTRA).build(consumer);
        CombinationRecipeBuilder.of(Items.NETHERITE_INGOT).input(Items.IRON_INGOT).and().input(MINEBENTItems.MIRTHFUL_ESSENCE).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.MIRTHFUL_SCRIPTURES).input(MINEBENTItems.MIRTHFUL_ESSENCE).or().input(Items.BOOK).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.MIRTHFUL_ESSENCE).input(MSItems.SOPOR_SLIME_PIE).and().input(Items.NETHERITE_INGOT).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.TROLL_HORN).input(MINEBENTTags.Items.TROLL_BLOOD).or().input(Items.BONE).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.RUBY_BLOCK).input(MINEBENTItems.RUBY).or().input(Items.STONE).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.RUST_BLOOD).input(Items.IRON_INGOT).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.BRONZE_BLOOD).input(Items.COPPER_INGOT).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.GOLD_BLOOD).input(Items.GOLD_INGOT).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.LIME_BLOOD).input(Items.LIME_DYE).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.OLIVE_BLOOD).input(Items.SWEET_BERRIES).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.JADE_BLOOD).input(Items.EMERALD).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.TEAL_BLOOD).input(Items.CYAN_DYE).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.BLUE_BLOOD).input(Items.DIAMOND).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.INDIGO_BLOOD).input(Items.DIAMOND_HORSE_ARMOR).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.PURPLE_BLOOD).input(MINEBENTItems.MIRTHFUL_ESSENCE).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.VIOLET_BLOOD).input(Items.COD).or().input(MSItems.BLOOD_BUCKET).build(consumer);
        CombinationRecipeBuilder.of(MINEBENTItems.FUCHSIA_BLOOD).input(Items.GOLDEN_HELMET).or().input(MSItems.BLOOD_BUCKET).build(consumer);
    }

}
