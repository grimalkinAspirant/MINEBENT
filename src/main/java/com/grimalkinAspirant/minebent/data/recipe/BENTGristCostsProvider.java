package com.grimalkinAspirant.minebent.data.recipe;

import com.mraof.minestuck.api.alchemy.recipe.GristCostRecipeBuilder;
import com.mraof.minestuck.item.MSItems;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import static com.grimalkinAspirant.minebent.items.MINEBENTItems.*;

import static com.grimalkinAspirant.minebent.items.MINEBENTItems.RUBY;
import static com.mraof.minestuck.api.alchemy.GristTypes.*;

public final class BENTGristCostsProvider {
    //Max Grist per Type; Around 3300000
    public static void buildRecipes(RecipeOutput recipeSaver){
        GristCostRecipeBuilder.of(SGRUB_CODE).grist(CHALK,16).grist(IODINE, 2).build(recipeSaver);
        GristCostRecipeBuilder.of(COMPLETED_SGRUB_CODE).grist(CHALK,16).grist(IODINE, 2).build(recipeSaver);
        GristCostRecipeBuilder.of(AHABS_CROSSHAIRS).grist(BUILD,1600000).grist(ZILLIUM, 1).build(recipeSaver);
        GristCostRecipeBuilder.of(EMPIRICISTS_WAND).grist(DIAMOND,100000).grist(AMETHYST, 25000).build(recipeSaver);
        GristCostRecipeBuilder.of(CANDY_BLOOD).grist(IODINE,8).grist(RUST, 8).grist(GARNET, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(RUST_BLOOD).grist(IODINE,8).grist(QUARTZ, 8).grist(RUST, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(BRONZE_BLOOD).grist(RUST,8).grist(GARNET, 8).grist(IODINE, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(GOLD_BLOOD).grist(IODINE,8).grist(AMBER, 8).grist(SULFUR, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(LIME_BLOOD).grist(IODINE,8).grist(URANIUM, 8).grist(SULFUR, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(OLIVE_BLOOD).grist(IODINE,8).grist(URANIUM, 8).grist(TAR, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(JADE_BLOOD).grist(IODINE,8).grist(QUARTZ, 8).grist(URANIUM, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(TEAL_BLOOD).grist(IODINE,8).grist(COBALT, 8).grist(DIAMOND, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(BLUE_BLOOD).grist(IODINE,8).grist(DIAMOND, 8).grist(COBALT, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(INDIGO_BLOOD).grist(IODINE,8).grist(SHALE, 8).grist(COBALT, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(PURPLE_BLOOD).grist(IODINE,8).grist(AMETHYST, 8).grist(SHALE, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(VIOLET_BLOOD).grist(IODINE,8).grist(SHALE, 8).grist(AMETHYST, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(FUCHSIA_BLOOD).grist(IODINE,8).grist(SHALE, 8).grist(MARBLE, 27).build(recipeSaver);
        GristCostRecipeBuilder.of(SMALL_GRUB).grist(IODINE,8).build(recipeSaver);
        GristCostRecipeBuilder.of(BIG_GRUB).grist(IODINE,12).build(recipeSaver);
        GristCostRecipeBuilder.of(BUG_MEAT).grist(IODINE,16).build(recipeSaver);
        GristCostRecipeBuilder.of(DRAGON_PACK).grist(CHALK,16).grist(SULFUR,112).grist(DIAMOND,64).grist(URANIUM,42).grist(CAULK,135).build(recipeSaver);
        GristCostRecipeBuilder.of(RUBY).grist(DIAMOND,9).grist(URANIUM,9).build(recipeSaver);
        GristCostRecipeBuilder.of(TROLL_HORN).grist(CHALK,3).grist(IODINE,3).build(recipeSaver);
        GristCostRecipeBuilder.of(MIRTHFUL_ESSENCE).grist(SHALE,144).grist(AMETHYST,288).build(recipeSaver);
        GristCostRecipeBuilder.of(MIRTHFUL_SCRIPTURES).grist(SHALE,144).grist(AMETHYST,288).build(recipeSaver);
    }
}
