package com.grimalkinAspirant.minebent.data;

import com.grimalkinAspirant.minebent.MINEBENT;
import com.grimalkinAspirant.minebent.items.MINEBENTItems;
import com.mraof.minestuck.Minestuck;
import com.grimalkinAspirant.minebent.items.MINEBENTBlocks;
import com.mraof.minestuck.data.*;
import com.mraof.minestuck.item.MSItems;
import net.minecraft.data.PackOutput;

public class MINEBENTEnUsLanguageProvider extends MinestuckLanguageProvider
{
	MINEBENTEnUsLanguageProvider(PackOutput output)
	{
		super(output, MINEBENT.MODID, "en_us");
	}
	
	@Override
	protected void addTranslations()
	{
        addItem(MINEBENTItems.TROLLLOGO_FAKEITEM, "Trollian");
        addItem(MINEBENTItems.SGRUB_CODE, "Sgrub Code");
        addItem(MINEBENTItems.COMPLETED_SGRUB_CODE, "Sgrub Code");
        addItem(MINEBENTItems.CHITIN, "Chitin");
        addItem(MINEBENTItems.MIRTHFUL_ESSENCE, "Mirthful Essence");
        addItem(MINEBENTItems.MIRTHFUL_SCRIPTURES, "Mirthful Scriptures");
        addItem(MINEBENTItems.RUBY, "Ruby");
        addItem(MINEBENTItems.TROLL_HORN, "Troll Horn");
        addItem(MINEBENTItems.CANDY_BLOOD, "Bottle of Blood");
        addItem(MINEBENTItems.RUST_BLOOD, "Rust Blood");
        addItem(MINEBENTItems.BRONZE_BLOOD, "Bronze Blood");
        addItem(MINEBENTItems.GOLD_BLOOD, "Gold Blood");
        addItem(MINEBENTItems.LIME_BLOOD, "Lime Blood");
        addItem(MINEBENTItems.OLIVE_BLOOD, "Olive Blood");
        addItem(MINEBENTItems.JADE_BLOOD, "Jade Blood");
        addItem(MINEBENTItems.TEAL_BLOOD, "Teal Blood");
        addItem(MINEBENTItems.BLUE_BLOOD, "Blue Blood");
        addItem(MINEBENTItems.INDIGO_BLOOD, "Indigo Blood");
        addItem(MINEBENTItems.PURPLE_BLOOD, "Purple Blood");
        addItem(MINEBENTItems.VIOLET_BLOOD, "Violet Blood");
        addItem(MINEBENTItems.FUCHSIA_BLOOD, "Fuchsia Blood");
        addItem(MINEBENTItems.SMALL_GRUB, "Small Grub");
        addItem(MINEBENTItems.COOKED_SMALL_GRUB, "Cooked Small Grub");
        addItem(MINEBENTItems.BIG_GRUB, "Big Grub");
        addItem(MINEBENTItems.COOKED_BIG_GRUB, "Cooked Big Grub");
        addItem(MINEBENTItems.BUG_MEAT, "Bug Meat");
        addItem(MINEBENTItems.COOKED_BUG_MEAT, "Cooked Bug Meat");
        addItem(MINEBENTItems.AHABS_CROSSHAIRS, "Ahab's Crosshairs");
        addItem(MINEBENTItems.EMPIRICISTS_WAND, "Empiricist's Wand");
        addItem(MINEBENTItems.CHERUB_KEY, "Cherub Key");
        addItem(MINEBENTItems.MIRTHFUL_SWORD, "Mirthful Sword");
        addItem(MINEBENTItems.MIRTHFUL_PICKAXE, "Mirthful Pickaxe");
        addItem(MINEBENTItems.MIRTHFUL_SHOVEL, "Mirthful Shovel");
        addItem(MINEBENTItems.MIRTHFUL_AXE, "Mirthful Axe");
        addItem(MINEBENTItems.MIRTHFUL_HOE, "Mirthful Hoe");
        addItem(MINEBENTItems.CHITIN_HELMET, "Chitin Helmet");
        addItem(MINEBENTItems.CHITIN_CHESTPLATE, "Chitin Chestplate");
        addItem(MINEBENTItems.CHITIN_LEGGINGS, "Chitin Leggings");
        addItem(MINEBENTItems.CHITIN_BOOTS, "Chitin Boots");
        addItem(MINEBENTItems.MIRTHFUL_MASQUE, "Mirthful Masque");
        addItem(MINEBENTItems.MIRTHFUL_CHESTPLATE, "Mirthful Chestplate");
        addItem(MINEBENTItems.MIRTHFUL_LEGGINGS, "Mirthful Leggings");
        addItem(MINEBENTItems.MIRTHFUL_BOOTS, "Mirthful Boots");
        addItem(MINEBENTItems.OPEN_UMBRELLA, "Umbrella");
        addItem(MINEBENTItems.ROCKET_SHOES, "Rocket Shoes");
        addItem(MINEBENTItems.ROCKET_PACK, "Rocket Pack");
        addItem(MINEBENTItems.DRAGON_PACK, "Dragonwing Rocket Pack");
        addItem(MINEBENTItems.SUNHAT, "Sunhat");
        addItem(MINEBENTItems.CONE_HORNS, "Cone Horns");
        addItem(MINEBENTItems.WOODEN_SICKLE, "Wooden Sickle");
        addItem(MINEBENTItems.WOODEN_CLAWS_DRAWN, "Wooden Claws");
        addItem(MINEBENTItems.WOODEN_CLAWS_SHEATHED, "Wooden Claws");
        addItem(MINEBENTItems.WOODEN_CHAINSAW, "Wooden Chainsaw");
        addItem(MINEBENTItems.SAWDUST_LIPSTICK, "Sawdust Lipstick");
        addItem(MSItems.CANE, "Wooden Cane");
        addItem(MINEBENTItems.WOODEN_CLUB, "Wooden Club");
        addItem(MINEBENTItems.STONE_LANCE, "Stone Lance");
        addItem(MINEBENTItems.STONE_SICKLE, "Stone Sickle");
        addItem(MSItems.MAKESHIFT_CLAWS_DRAWN, "Stone Claws");
        addItem(MSItems.MAKESHIFT_CLAWS_SHEATHED, "Stone Claws");
        addItem(MINEBENTItems.STONE_CHAINSAW, "Stone Chainsaw");
        addItem(MINEBENTItems.CHALKY_LIPSTICK, "Chalky Lipstick");
        addItem(MINEBENTItems.STONE_CANE, "Stone Cane");
        addItem(MINEBENTItems.STONE_CLUB, "Stone Club");
        addItem(MSItems.JOUSTING_LANCE, "Iron Lance");
        addItem(MSItems.SICKLE, "Iron Sickle");
        addItem(MSItems.CAT_CLAWS_DRAWN, "Iron Claws");
        addItem(MSItems.CAT_CLAWS_SHEATHED, "Iron Claws");
        addItem(MSItems.LIPSTICK_CHAINSAW, "Iron Chainsaw");
        addItem(MSItems.METAL_BAT, "Iron Club");
        addItem(MINEBENTItems.GOLD_LANCE, "Gold Lance");
        addItem(MINEBENTItems.GOLD_SICKLE, "Gold Sickle");
        addItem(MINEBENTItems.GOLD_CLAWS_DRAWN, "Gold Claws");
        addItem(MINEBENTItems.GOLD_CLAWS_SHEATHED, "Gold Claws");
        addItem(MINEBENTItems.GOLD_CHAINSAW, "Gold Chainsaw");
        addItem(MINEBENTItems.SIX_KARAT_LIPSTICK, "Sawdust Lipstick");
        addItem(MINEBENTItems.GOLD_CANE, "Gold Cane");
        addItem(MINEBENTItems.GOLD_CLUB, "Gold Club");
        addItem(MINEBENTItems.COPPER_CLAWS_DRAWN, "Copper Claws");
        addItem(MINEBENTItems.COPPER_CLAWS_SHEATHED, "Copper Claws");
        addItem(MINEBENTItems.DIAMOND_LANCE, "Diamond Lance");
        addItem(MINEBENTItems.DIAMOND_SICKLE, "Diamond Sickle");
        addItem(MSItems.ACTION_CLAWS_DRAWN, "Diamond Claws");
        addItem(MSItems.ACTION_CLAWS_SHEATHED, "Diamond Claws");
        addItem(MINEBENTItems.DIAMOND_CHAINSAW, "Diamond Chainsaw");
        addItem(MINEBENTItems.ICED_LIPSTICK, "Sawdust Lipstick");
        addItem(MINEBENTItems.DIAMOND_CANE, "Diamond Cane");
        addItem(MINEBENTItems.DIAMOND_CLUB, "Diamond Club");
        addItem(MINEBENTItems.MIRTHFUL_LANCE, "Mirthful Lance");
        addItem(MINEBENTItems.MIRTHFUL_SICKLE, "Mirthful Sickle");
        addItem(MINEBENTItems.MIRTHFUL_CLAWS_DRAWN, "Mirthful Claws");
        addItem(MINEBENTItems.MIRTHFUL_CLAWS_SHEATHED, "Mirthful Claws");
        addItem(MINEBENTItems.MIRTHFUL_CANE, "Mirthful Cane");
        addItem(MINEBENTItems.MIRTHFUL_CLUB, "Mirthful Club");

        addBlock(MINEBENTBlocks.CHERUB_PORTAL, "Cherub Portal");
		addBlock(MINEBENTBlocks.RUBY_BLOCK, "Block of Ruby");
		addBlock(MINEBENTBlocks.FELTSTONE, "Feltstone");
		addBlock(MINEBENTBlocks.CARNIVAL_GROUND, "Carnival Ground");
		addBlock(MINEBENTBlocks.TROLLSTONE, "Trollstone");
		addBlock(MINEBENTBlocks.TROLLSTONE_STAIRS, "Trollstone Stairs");
		addBlock(MINEBENTBlocks.TROLLSTONE_SLAB, "Trollstone Slab");
		addBlock(MINEBENTBlocks.TROLLSTONE_BUTTON, "Trollstone Button");
		addBlock(MINEBENTBlocks.TROLLSTONE_PRESSURE_PLATE, "Trollstone Pressure Plate");
		addBlock(MINEBENTBlocks.COBBLED_TROLLSTONE, "Cobbled Trollstone");
		addBlock(MINEBENTBlocks.COBBLED_TROLLSTONE_STAIRS, "Cobbled Trollstone Stairs");
		addBlock(MINEBENTBlocks.COBBLED_TROLLSTONE_SLAB, "Cobbled Trollstone Slab");
		addBlock(MINEBENTBlocks.COBBLED_TROLLSTONE_WALL, "Cobbled Trollstone Wall");
		addBlock(MINEBENTBlocks.TROLLSTONE_BRICKS, "Trollstone Bricks");
		addBlock(MINEBENTBlocks.TROLLSTONE_BRICK_STAIRS, "Trollstone Brick Stairs");
		addBlock(MINEBENTBlocks.TROLLSTONE_BRICK_SLAB, "Trollstone Brick Slab");
		addBlock(MINEBENTBlocks.TROLLSTONE_BRICK_WALL, "Trollstone Brick Wall");
		addBlock(MINEBENTBlocks.CRACKED_TROLLSTONE_BRICKS, "Cracked Trollstone Bricks");
		addBlock(MINEBENTBlocks.CHISELED_TROLLSTONE_BRICKS, "Chiseled Trollstone Bricks");
		addBlock(MINEBENTBlocks.MOSSY_COBBLED_TROLLSTONE, "Mossy Cobbled Trollstone");
		addBlock(MINEBENTBlocks.MOSSY_TROLLSTONE_BRICKS, "Mossy Trollstone Bricks");

        addBlock(MINEBENTBlocks.TROLLSLATE, "Trollslate");
        addBlock(MINEBENTBlocks.TROLLSLATE_STAIRS, "Trollslate Stairs");
        addBlock(MINEBENTBlocks.TROLLSLATE_SLAB, "Trollslate Slab");
        addBlock(MINEBENTBlocks.POLISHED_TROLLSLATE, "Polished Trollslate");
        addBlock(MINEBENTBlocks.POLISHED_TROLLSLATE_SLAB, "Polished Trollslate Slab");
        addBlock(MINEBENTBlocks.POLISHED_TROLLSLATE_WALL, "Polished Trollslate Wall");
        addBlock(MINEBENTBlocks.POLISHED_TROLLSLATE_STAIRS, "Polished Trollslate Stairs");
        addBlock(MINEBENTBlocks.COBBLED_TROLLSLATE, "Cobbled Trollslate");
        addBlock(MINEBENTBlocks.COBBLED_TROLLSLATE_STAIRS, "Cobbled Trollslate Stairs");
        addBlock(MINEBENTBlocks.COBBLED_TROLLSLATE_SLAB, "Cobbled Trollslate Slab");
        addBlock(MINEBENTBlocks.COBBLED_TROLLSLATE_WALL, "Cobbled Trollslate Wall");
        addBlock(MINEBENTBlocks.TROLLSLATE_BRICKS, "Trollslate Bricks");
        addBlock(MINEBENTBlocks.TROLLSLATE_BRICK_STAIRS, "Trollslate Brick Stairs");
        addBlock(MINEBENTBlocks.TROLLSLATE_BRICK_SLAB, "Trollslate Brick Slab");
        addBlock(MINEBENTBlocks.TROLLSLATE_BRICK_WALL, "Trollslate Brick Wall");
        addBlock(MINEBENTBlocks.CRACKED_TROLLSLATE_BRICKS, "Cracked Trollslate Bricks");
        addBlock(MINEBENTBlocks.TROLLSLATE_TILES, "Trollslate Tiles");
        addBlock(MINEBENTBlocks.TROLLSLATE_TILE_STAIRS, "Trollslate Tile Stairs");
        addBlock(MINEBENTBlocks.TROLLSLATE_TILE_SLAB, "Trollslate Tile Slab");
		addBlock(MINEBENTBlocks.TROLLSLATE_TILE_WALL, "Trollslate Tile Wall");
		addBlock(MINEBENTBlocks.CRACKED_TROLLSLATE_TILES, "Cracked Trollslate Tiles");
        addBlock(MINEBENTBlocks.CHISELED_TROLLSLATE, "Chiseled Trollslate");

        addBlock(MINEBENTBlocks.TROLLSTONE_COAL_ORE, "Coal Ore");
		addBlock(MINEBENTBlocks.TROLLSLATE_COAL_ORE, "Trollslate Coal Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_COPPER_ORE, "Copper Ore");
        addBlock(MINEBENTBlocks.TROLLSLATE_COPPER_ORE, "Trollslate Copper Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_IRON_ORE, "Iron Ore");
        addBlock(MINEBENTBlocks.TROLLSLATE_IRON_ORE, "Trollslate Iron Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_GOLD_ORE, "Gold Ore");
        addBlock(MINEBENTBlocks.TROLLSLATE_GOLD_ORE, "Trollslate Gold Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_LAPIS_ORE, "Lapis Ore");
        addBlock(MINEBENTBlocks.TROLLSLATE_LAPIS_ORE, "Trollslate Lapis Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_REDSTONE_ORE, "Redstone Ore");
        addBlock(MINEBENTBlocks.TROLLSLATE_REDSTONE_ORE, "Trollslate Redstone Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_DIAMOND_ORE, "Diamond Ore");
        addBlock(MINEBENTBlocks.TROLLSLATE_DIAMOND_ORE, "Trollslate Diamond Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_RUBY_ORE, "Ruby Ore");
        addBlock(MINEBENTBlocks.TROLLSLATE_RUBY_ORE, "Trollslate Ruby Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_CRUXITE_ORE, "Cruxite Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_URANIUM_ORE, "Uranium Ore");
        addBlock(MINEBENTBlocks.TROLLSLATE_URANIUM_ORE, "Trollslate Uranium Ore");
        addBlock(MINEBENTBlocks.TROLLSTONE_QUARTZ_ORE, "Quartz Ore");

        addBlock(MINEBENTBlocks.FLUSHDESITE, "Flushdesite");
		addBlock(MINEBENTBlocks.FLUSHDESITE_STAIRS, "Flushdesite Stairs");
		addBlock(MINEBENTBlocks.FLUSHDESITE_SLAB, "Flushdesite Slab");
		addBlock(MINEBENTBlocks.FLUSHDESITE_WALL, "Flushdesite Wall");
		addBlock(MINEBENTBlocks.POLISHED_FLUSHDESITE, "Polished Flushdesite");
		addBlock(MINEBENTBlocks.POLISHED_FLUSHDESITE_STAIRS, "Polished Flushdesite Stairs");
		addBlock(MINEBENTBlocks.POLISHED_FLUSHDESITE_SLAB, "Polished Flushdesite Slab");
        addBlock(MINEBENTBlocks.PALEORITE, "Paleorite");
        addBlock(MINEBENTBlocks.PALEORITE_STAIRS, "Paleorite Stairs");
        addBlock(MINEBENTBlocks.PALEORITE_SLAB, "Paleorite Slab");
        addBlock(MINEBENTBlocks.PALEORITE_WALL, "Paleorite Wall");
        addBlock(MINEBENTBlocks.POLISHED_PALEORITE, "Polished Paleorite");
        addBlock(MINEBENTBlocks.POLISHED_PALEORITE_STAIRS, "Polished Paleorite Stairs");
        addBlock(MINEBENTBlocks.POLISHED_PALEORITE_SLAB, "Polished Paleorite Slab");
        addBlock(MINEBENTBlocks.ASHENITE, "Ashenite");
        addBlock(MINEBENTBlocks.ASHENITE_STAIRS, "Ashenite Stairs");
        addBlock(MINEBENTBlocks.ASHENITE_SLAB, "Ashenite Slab");
        addBlock(MINEBENTBlocks.ASHENITE_WALL, "Ashenite Wall");
        addBlock(MINEBENTBlocks.POLISHED_ASHENITE, "Polished Ashenite");
        addBlock(MINEBENTBlocks.POLISHED_ASHENITE_STAIRS, "Polished Ashenite Stairs");
        addBlock(MINEBENTBlocks.POLISHED_ASHENITE_SLAB, "Polished Ashenite Slab");
		addBlock(MINEBENTBlocks.BROODSTONE, "Broodstone");
		addBlock(MINEBENTBlocks.BROODSTONE_STAIRS, "Broodstone Stairs");
		addBlock(MINEBENTBlocks.BROODSTONE_SLAB, "Broodstone Slab");
		addBlock(MINEBENTBlocks.BROODSTONE_WALL, "Broodstone Wall");
		addBlock(MINEBENTBlocks.BROODSTONE_BRICKS, "Broodstone Bricks");
		addBlock(MINEBENTBlocks.BROODSTONE_BRICK_STAIRS, "Broodstone Brick Stairs");
		addBlock(MINEBENTBlocks.BROODSTONE_BRICK_SLAB, "Broodstone Brick Slab");
		addBlock(MINEBENTBlocks.BROODSTONE_BRICK_WALL, "Broodstone Brick Wall");

        addBlock(MINEBENTBlocks.RAINBOW_SAND, "Rainbow Sand");
        addBlock(MINEBENTBlocks.RAINBOW_SANDSTONE, "Rainbow Sandstone");
        addBlock(MINEBENTBlocks.RAINBOW_SANDSTONE_SLAB, "Rainbow Sandstone Slab");
        addBlock(MINEBENTBlocks.RAINBOW_SANDSTONE_WALL, "Rainbow Sandstone Wall");
        addBlock(MINEBENTBlocks.RAINBOW_SANDSTONE_STAIRS, "Rainbow Sandstone Stairs");
        addBlock(MINEBENTBlocks.CUT_RAINBOW_SANDSTONE, "Cut Rainbow Sandstone");
        addBlock(MINEBENTBlocks.CHISELED_RAINBOW_SANDSTONE, "Chiseled Rainbow Sandstone");
        addBlock(MINEBENTBlocks.CUT_RAINBOW_SANDSTONE_SLAB, "Cut Rainbow Sandstone Slab");
        addBlock(MINEBENTBlocks.SMOOTH_RAINBOW_SANDSTONE, "Smooth Rainbow Sandstone");
        addBlock(MINEBENTBlocks.SMOOTH_RAINBOW_SANDSTONE_SLAB, "Smooth Rainbow Sandstone Slab");
        addBlock(MINEBENTBlocks.SMOOTH_RAINBOW_SANDSTONE_STAIRS, "Smooth Rainbow Sandstone Stairs");
        addBlock(MINEBENTBlocks.DARKSAND, "Darksand");
        addBlock(MINEBENTBlocks.DARKSANDSTONE, "Darksandstone");
        addBlock(MINEBENTBlocks.DARKSANDSTONE_SLAB, "Darksandstone Slab");
        addBlock(MINEBENTBlocks.DARKSANDSTONE_STAIRS, "Darksandstone Stairs");
        addBlock(MINEBENTBlocks.DARKSANDSTONE_WALL, "Darksandstone Wall");
        addBlock(MINEBENTBlocks.CHISELED_DARKSANDSTONE, "Chiseled Darksandstone");
        addBlock(MINEBENTBlocks.CUT_DARKSANDSTONE, "Cut Darksandstone");
        addBlock(MINEBENTBlocks.CUT_DARKSANDSTONE_SLAB, "Cut Darksandstone Slab");
        addBlock(MINEBENTBlocks.SMOOTH_DARKSANDSTONE, "Smooth Darksandstone");
        addBlock(MINEBENTBlocks.SMOOTH_DARKSANDSTONE_SLAB, "Smooth Darksandstone Slab");
        addBlock(MINEBENTBlocks.SMOOTH_DARKSANDSTONE_STAIRS, "Smooth Darksandstone Stairs");

        addBlock(MINEBENTBlocks.RED_STONE, "Red Stone");
        addBlock(MINEBENTBlocks.RED_STONE_WALL, "Red Stone Wall");
        addBlock(MINEBENTBlocks.RED_STONE_BUTTON, "Red Stone Button");
        addBlock(MINEBENTBlocks.RED_STONE_PRESSURE_PLATE, "Red Stone Pressure Plate");
        addBlock(MINEBENTBlocks.POLISHED_RED_STONE, "Polished Red Stone");
        addBlock(MINEBENTBlocks.POLISHED_RED_STONE_STAIRS, "Polished Red Stone Stairs");
        addBlock(MINEBENTBlocks.POLISHED_RED_STONE_SLAB, "Polished Red Stone Slab");
        addBlock(MINEBENTBlocks.POLISHED_RED_STONE_WALL, "Polished Red Stone Wall");
        addBlock(MINEBENTBlocks.RED_STONE_BRICKS, "Red Stone Bricks");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_WALL, "Red Stone Brick Wall");
        addBlock(MINEBENTBlocks.RED_STONE_COLUMN, "Red Stone Column");
        addBlock(MINEBENTBlocks.CHISELED_RED_STONE_BRICKS, "Chiseled Red Stone Bricks");
        addBlock(MINEBENTBlocks.HORIZONTAL_RED_STONE_BRICKS, "Horizontal Red Stone Bricks");
        addBlock(MINEBENTBlocks.HORIZONTAL_RED_STONE_BRICK_STAIRS, "Horizontal Red Stone Brick Stairs");
        addBlock(MINEBENTBlocks.HORIZONTAL_RED_STONE_BRICK_SLAB, "Horizontal Red Stone Brick Slab");
        addBlock(MINEBENTBlocks.HORIZONTAL_RED_STONE_BRICK_WALL, "Horizontal Red Stone Brick Wall");
        addBlock(MINEBENTBlocks.VERTICAL_RED_STONE_BRICKS, "Vertical Red Stone Bricks");
        addBlock(MINEBENTBlocks.VERTICAL_RED_STONE_BRICK_STAIRS, "Vertical Red Stone Brick Stairs");
        addBlock(MINEBENTBlocks.VERTICAL_RED_STONE_BRICK_SLAB, "Vertical Red Stone Brick Slab");
        addBlock(MINEBENTBlocks.VERTICAL_RED_STONE_BRICK_WALL, "Vertical Red Stone Brick Wall");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_EMBEDDED_LADDER, "Red Stone Brick Embedded Ladder");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_TRIM, "Red Stone Brick Trim");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_FROG, "Red Stone Brick Frog Hieroglyph");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_LOTUS, "Red Stone Brick Lotus Hieroglyph");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_NAK_LEFT, "Red Stone Brick Nakagator Left Hieroglyph");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_NAK_RIGHT, "Red Stone Brick Nakagator Right Hieroglyph");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_SKAIA, "Red Stone Brick Skaia Hieroglyph");
        addBlock(MINEBENTBlocks.RED_STONE_STAIRS, "Red Stone Stairs");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_STAIRS, "Red Stone Brick Stairs");
        addBlock(MINEBENTBlocks.STEEP_RED_STONE_BRICK_STAIRS_BASE, "Steep Red Stone Brick Stairs Base");
        addBlock(MINEBENTBlocks.STEEP_RED_STONE_BRICK_STAIRS_TOP, "Steep Red Stone Brick Stairs Top");
        addBlock(MINEBENTBlocks.RED_STONE_BRICK_SLAB, "Red Stone Brick Slab");

        addBlock(MINEBENTBlocks.BLUE_STONE, "Blue Stone");
        addBlock(MINEBENTBlocks.BLUE_STONE_WALL, "Blue Stone Wall");
        addBlock(MINEBENTBlocks.BLUE_STONE_BUTTON, "Blue Stone Button");
        addBlock(MINEBENTBlocks.BLUE_STONE_PRESSURE_PLATE, "Blue Stone Pressure Plate");
        addBlock(MINEBENTBlocks.POLISHED_BLUE_STONE, "Polished Blue Stone");
        addBlock(MINEBENTBlocks.POLISHED_BLUE_STONE_STAIRS, "Polished Blue Stone Stairs");
        addBlock(MINEBENTBlocks.POLISHED_BLUE_STONE_SLAB, "Polished Blue Stone Slab");
        addBlock(MINEBENTBlocks.POLISHED_BLUE_STONE_WALL, "Polished Blue Stone Wall");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICKS, "Blue Stone Bricks");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_WALL, "Blue Stone Brick Wall");
        addBlock(MINEBENTBlocks.BLUE_STONE_COLUMN, "Blue Stone Column");
        addBlock(MINEBENTBlocks.CHISELED_BLUE_STONE_BRICKS, "Chiseled Blue Stone Bricks");
        addBlock(MINEBENTBlocks.HORIZONTAL_BLUE_STONE_BRICKS, "Horizontal Blue Stone Bricks");
        addBlock(MINEBENTBlocks.HORIZONTAL_BLUE_STONE_BRICK_STAIRS, "Horizontal Blue Stone Brick Stairs");
        addBlock(MINEBENTBlocks.HORIZONTAL_BLUE_STONE_BRICK_SLAB, "Horizontal Blue Stone Brick Slab");
        addBlock(MINEBENTBlocks.HORIZONTAL_BLUE_STONE_BRICK_WALL, "Horizontal Blue Stone Brick Wall");
        addBlock(MINEBENTBlocks.VERTICAL_BLUE_STONE_BRICKS, "Vertical Blue Stone Bricks");
        addBlock(MINEBENTBlocks.VERTICAL_BLUE_STONE_BRICK_STAIRS, "Vertical Blue Stone Brick Stairs");
        addBlock(MINEBENTBlocks.VERTICAL_BLUE_STONE_BRICK_SLAB, "Vertical Blue Stone Brick Slab");
        addBlock(MINEBENTBlocks.VERTICAL_BLUE_STONE_BRICK_WALL, "Vertical Blue Stone Brick Wall");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_EMBEDDED_LADDER, "Blue Stone Brick Embedded Ladder");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_TRIM, "Blue Stone Brick Trim");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_IGUANA_LEFT, "Blue Stone Brick Iguana Left Hieroglyph");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_IGUANA_RIGHT, "Blue Stone Brick Iguana Right Hieroglyph");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_SALAMANDER_LEFT, "Blue Stone Brick Salamander Left Hieroglyph");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_SALAMANDER_RIGHT, "Blue Stone Brick Salamander Right Hieroglyph");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_TURTLE, "Blue Stone Brick Turtle Hieroglyph");
        addBlock(MINEBENTBlocks.BLUE_STONE_STAIRS, "Blue Stone Stairs");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_STAIRS, "Blue Stone Brick Stairs");
        addBlock(MINEBENTBlocks.STEEP_BLUE_STONE_BRICK_STAIRS_BASE, "Steep Blue Stone Brick Stairs Base");
        addBlock(MINEBENTBlocks.STEEP_BLUE_STONE_BRICK_STAIRS_TOP, "Steep Blue Stone Brick Stairs Top");
        addBlock(MINEBENTBlocks.BLUE_STONE_BRICK_SLAB, "Blue Stone Brick Slab");

//		addBlock(MINEBENTBlocks.NEGATIVE_CAKE, "Negative Cake");
//		addBlockStore(MINEBENTBlocks.FUCHSIA_CAKE, "Fuschia Cake");
//		addTooltip(MINEBENTBlocks.HORSE_CLOCK, "It is so majestic you want to weep");
//		addBlockStoreTooltip(MINEBENTBlocks.MINI_FROG_STATUE, "Some say it's creepy, some say it's cute, others would say it's contraband, so keep it out of sight!");
//
//		addItem(MSItems.CLAW_HAMMER, "Claw Hammer");
//		addItemTooltip(MSItems.CLAW_HAMMER, "An average hammer found in about any garage. It can also destroy blocks");
//		addItemExtra(MSItems.SHATTER_BACON, OnHitEffect.SORD_DROP_MESSAGE, "The grease caused the ShatterBacon to slip from your grasp!");
//		addItemStore(MSItems.ACE_OF_HEARTS, "Heart Sigil");
//		addItemStoreTooltip(MSItems.ACE_OF_HEARTS, "This thing MUST have magical love powers!");
//
//		addStore(Items.PUMPKIN_PIE, "Tasty Pie");
//		addStoreTooltip(Items.PUMPKIN_PIE, "This pie appeared in storage a few days ago out of nowhere. No idea where it came from, but it sure is tasty!");
//
//		addEntityType(MSEntityTypes.SALAMANDER, "Salamander");
//		addEntityTypeExtra(MSEntityTypes.SALAMANDER, "plural", "Salamanders");
//		addEntityTypeExtra(MSEntityTypes.SALAMANDER, "sound", "Glub");
//		addEntityTypeExtra(MSEntityTypes.SALAMANDER, "sound.2", "GLUB");
//
//		addAdvancement(MSAdvancementProvider.ROOT, "Minestuck", "The Beginning of Something Really Excellent");
//
//		addLand(FungiLandType.FUNGI, "Fungi");
//
		addDimension("alternia", "Alternia");
//		addDimension("green_moon", "Scratch's Moon");
//		addDimension("pink_moon", "Fuchsia Moon");
//		addBiome("skaia", "The Battlefield");
//
//		addEffect(MSEffects.SOPOR_SICKNESS, "Sopor Stupor");
//		addEffectDescription(MSEffects.SOPOR_SICKNESS, "Damages the player over time. Prevents the application of some effects, as long as their level is lower or equal");
//
//		addStrife(KindAbstratusList.SWORD, "Bladekind");
//
//		addThemeName(MSComputerThemes.DEFAULT, "Default");
//
//		addSimpleDeathMessage(MSDamageTypeProvider.SPIKE_MSG, "%s was filled with too many holes from spikes",
//				"%1$s was caught in a spike trap whilst trying to escape %2$s");
//
//		addSubtitles("intellibeam_laserstation_exp_gather", "Intellibeam absorbs experience");
//
//		addSubtitles("bite", "Teeth bite down");
//		addEntitySubtitles(MSEntityTypes.NAKAGATOR, "ambient", "Nakagator naks");
//		addEntitySubtitles(MSEntityTypes.NAKAGATOR, "hurt", "Nakagator hurts");
//		addEntitySubtitles(MSEntityTypes.NAKAGATOR, "death", "Nakagator dies");
	}
}
