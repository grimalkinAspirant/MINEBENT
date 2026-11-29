package com.grimalkinAspirant.minebent.data.tag;

import com.grimalkinAspirant.minebent.MINEBENT;
import com.grimalkinAspirant.minebent.items.MINEBENTItems;
import com.grimalkinAspirant.minebent.items.MINEBENTTags;
import com.mraof.minestuck.block.MSBlocks;
import com.mraof.minestuck.item.MSItems;
import com.mraof.minestuck.item.weapon.MSToolType;
import com.mraof.minestuck.item.weapon.MagicAOERightClickEffect;
import com.mraof.minestuck.item.weapon.MagicRangedRightClickEffect;
import com.mraof.minestuck.item.weapon.WeaponItem;
import com.mraof.minestuck.item.weapon.projectiles.ConsumableProjectileWeaponItem;
import com.mraof.minestuck.item.weapon.projectiles.ReturningProjectileWeaponItem;
import com.mraof.minestuck.util.ExtraModTags;
import com.mraof.minestuck.util.MSTags;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static com.grimalkinAspirant.minebent.items.MINEBENTItems.*;
import static com.mraof.minestuck.item.MSItemTypes.*;
import static com.mraof.minestuck.item.MSItems.*;
import static com.mraof.minestuck.util.MSTags.Items.*;
import static net.minecraft.tags.ItemTags.*;
import static net.neoforged.neoforge.common.Tags.Items.*;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class BENTItemTagsProvider extends ItemTagsProvider
{
	public BENTItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTagProvider, @Nullable ExistingFileHelper existingFileHelper)
	{
		super(output, lookupProvider, blockTagProvider, MINEBENT.MODID, existingFileHelper);
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		List<MSToolType> minebentMiningToolTypes = List.of(SICKLE_TOOL, SCYTHE_TOOL, CLAWS_TOOL, HAMMER_TOOL, FORK_TOOL);
		List<MSToolType> minebentMeleeToolTypes = List.of(LANCE_TOOL, CLUB_TOOL, KNIFE_TOOL, KEY_TOOL, FAN_TOOL, BATON_TOOL, STAFF_TOOL, CANE_TOOL, WAND_TOOL);
		List<MSToolType> minebentToolTypes = Stream.concat(minebentMiningToolTypes.stream(), minebentMeleeToolTypes.stream()).toList();
		
		tag(SWORDS).add(MIRTHFUL_SWORD.get()).add(relevantItems(item -> hasToolType(item, List.of(SWORD_TOOL))));
		tag(AXES).add(MIRTHFUL_AXE.get()).add(relevantItems(item -> hasToolType(item, List.of(AXE_TOOL, CHAINSAW_TOOL))));
		tag(PICKAXES).add(MIRTHFUL_PICKAXE.get()).add(relevantItems(item -> hasToolType(item, List.of(PICKAXE_TOOL))));
		tag(SHOVELS).add(MIRTHFUL_SHOVEL.get()).add(relevantItems(item -> hasToolType(item, List.of(SHOVEL_TOOL, SPOON_TOOL))));
		tag(HOES).add(MIRTHFUL_HOE.get());
		tag(HEAD_ARMOR).add(relevantItems(item -> isArmorType(item, ArmorItem.Type.HELMET)));
		tag(CHEST_ARMOR).add(relevantItems(item -> isArmorType(item, ArmorItem.Type.CHESTPLATE)));
		tag(LEG_ARMOR).add(relevantItems(item -> isArmorType(item, ArmorItem.Type.LEGGINGS)));
		tag(FOOT_ARMOR).add(relevantItems(item -> isArmorType(item, ArmorItem.Type.BOOTS)));
		tag(CLUSTER_MAX_HARVESTABLES).add(relevantItems(item -> hasToolType(item, List.of(PICKAXE_TOOL, HAMMER_TOOL))));
		tag(BREAKS_DECORATED_POTS).add(relevantItems(item -> hasToolType(item, minebentToolTypes)));
		
		tag(MINING_TOOL_TOOLS).add(relevantItems(item -> hasToolType(item, List.of(PICKAXE_TOOL, HAMMER_TOOL))));
		tag(MELEE_WEAPON_TOOLS).add(relevantItems(item -> item instanceof WeaponItem));
		tag(TOOLS_SPEAR).add(relevantItems(item -> hasToolType(item, List.of(LANCE_TOOL))));
        tag(RANGED_WEAPON_TOOLS).add(relevantItems(item -> item instanceof ConsumableProjectileWeaponItem || (item instanceof WeaponItem weapon && (weapon.getItemRightClickEffect() instanceof MagicRangedRightClickEffect || weapon.getItemRightClickEffect() instanceof MagicAOERightClickEffect))));

        tag(DURABILITY_ENCHANTABLE).add(relevantItems(item -> (item instanceof WeaponItem && item.isDamageable(item.getDefaultInstance())) || item instanceof ReturningProjectileWeaponItem));
		tag(MINING_ENCHANTABLE).add(relevantItems(item -> hasToolType(item, minebentMiningToolTypes)));
		tag(MINING_LOOT_ENCHANTABLE).add(relevantItems(item -> hasToolType(item, minebentMiningToolTypes)));
		tag(SWORD_ENCHANTABLE).add(relevantItems(item -> item instanceof WeaponItem));
		tag(SHARP_WEAPON_ENCHANTABLE).add(relevantItems(item -> item instanceof WeaponItem));
		tag(VANISHING_ENCHANTABLE).add(relevantItems(item -> item instanceof WeaponItem));
		
//		tag(Tags.Items.MUSIC_DISCS).add(MUSIC_DISC_MEGALOVANIA_SHARKMIX.get(), MUSIC_DISC_KNIGHT_RUSH.get(), MUSIC_DISC_BLACK_METAL.get());
//      tag(CASSETTES).add(MSItems.CASSETTE_MEGALOVANIA_SHARKMIX.get(), CASSETTE_KNIGHT_RUSH.get(), CASSETTE_BLACK_METAL.get());

        tag(MINEBENTTags.Items.TROLL_BLOOD).add(RUST_BLOOD.get(), BRONZE_BLOOD.get(), GOLD_BLOOD.get(),LIME_BLOOD.get(),
                OLIVE_BLOOD.get(), JADE_BLOOD.get(), TEAL_BLOOD.get(),BLUE_BLOOD.get(),
                INDIGO_BLOOD.get(), PURPLE_BLOOD.get(), VIOLET_BLOOD.get(),FUCHSIA_BLOOD.get());
		tag(BUGS).add(SMALL_GRUB.get()).add(COOKED_SMALL_GRUB.get()).add(BIG_GRUB.get()).add(COOKED_BIG_GRUB.get()).add(BUG_MEAT.get()).add(COOKED_BUG_MEAT.get());
        tag(MEAT).add(SMALL_GRUB.get()).add(COOKED_SMALL_GRUB.get()).add(BIG_GRUB.get()).add(COOKED_BIG_GRUB.get()).add(BUG_MEAT.get()).add(COOKED_BUG_MEAT.get());
        tag(MINEBENTTags.Items.ALTERNIAN_RELIC).add(AHABS_CROSSHAIRS.get()).add(FLUORITE_OCTET.get());
		tag(MAGIC_WEAPON).add(EMPIRICISTS_WAND.get());
		tag(LEGENDARY).add(AHABS_CROSSHAIRS.get()).add(EMPIRICISTS_WAND.get()).add(CHERUB_KEY.get());
	}

    private static Item[] relevantItems(Predicate<Item> predicate)
    {
        return MINEBENTItems.ITEMS.getEntries().stream().map(Supplier::get).filter(predicate).toArray(Item[]::new);
    }

    private static boolean hasToolType(Item item, List<MSToolType> toolTypes)
    {
        if(!(item instanceof WeaponItem weaponItem) || weaponItem.getToolTypes() == null)
            return false;

        List<MSToolType> weaponTypes = weaponItem.getToolTypes();

        for(MSToolType toolType : toolTypes)
            if(weaponTypes.contains(toolType))
                return true;

        return false;
    }

    private static boolean isArmorType(Item item, ArmorItem.Type type)
    {
        if(item instanceof ArmorItem armorItem)
            return armorItem.getType() == type;

        return false;
    }
	
	@Override
	public String getName()
	{
		return "MINEBENT Item Tags";
	}
}
