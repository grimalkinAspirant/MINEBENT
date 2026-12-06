package com.grimalkinAspirant.minebent.data;

import com.grimalkinAspirant.minebent.MINEBENT;

import static com.grimalkinAspirant.minebent.MINEBENT.BLOCKS;
import static com.grimalkinAspirant.minebent.items.MINEBENTBlocks.*;

import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.block.CustomLampBlock;
import com.mraof.minestuck.block.ItemBlockPair;
import com.mraof.minestuck.block.MSBlocks;
import com.mraof.minestuck.block.MSProperties;
import com.mraof.minestuck.block.machine.ComputerBlock;
import com.mraof.minestuck.data.MSBlockStateProvider;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.client.model.generators.*;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.minecraft.resources.ResourceLocation;
import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.block.*;
import com.mraof.minestuck.block.machine.*;
import com.mraof.minestuck.block.redstone.*;
import com.mraof.minestuck.item.MSItems;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.client.model.generators.*;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;

public class BENTBlockstateProvider extends BlockStateProvider {
    public BENTBlockstateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MINEBENT.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels()
    {

        simpleBlock(RUBY_BLOCK.get());
        simpleBlock(FELTSTONE.get());
//      simpleBlock(CARNIVAL_GROUND.get());

        simpleBlock(COBBLED_TROLLSTONE.get());
        stairsWithItem(COBBLED_TROLLSTONE_STAIRS, COBBLED_TROLLSTONE);
        slabWithItem(COBBLED_TROLLSTONE_SLAB, COBBLED_TROLLSTONE);
        wallWithItem(COBBLED_TROLLSTONE_WALL, COBBLED_TROLLSTONE);

        simpleBlock(TROLLSTONE.get());
        stairsWithItem(TROLLSTONE_STAIRS, TROLLSTONE);
        slabWithItem(TROLLSTONE_SLAB, TROLLSTONE);
        buttonWithItem(TROLLSTONE_BUTTON, TROLLSTONE);
        pressurePlateWithItem(TROLLSTONE_PRESSURE_PLATE, TROLLSTONE);

        simpleBlock(TROLLSTONE_BRICKS.get());
        stairsWithItem(TROLLSTONE_BRICK_STAIRS, TROLLSTONE_BRICKS);
        slabWithItem(TROLLSTONE_BRICK_SLAB, TROLLSTONE_BRICKS);
        wallWithItem(TROLLSTONE_BRICK_WALL, TROLLSTONE_BRICKS);

        simpleBlock(CRACKED_TROLLSTONE_BRICKS.get());
        simpleBlock(CHISELED_TROLLSTONE_BRICKS.get());
        simpleBlock(MOSSY_COBBLED_TROLLSTONE.get());
        simpleBlock(MOSSY_TROLLSTONE_BRICKS.get());

        logBlock(TROLLSLATE.get());
        stairsWithItem(TROLLSLATE_STAIRS, TROLLSLATE);
        slabWithItem(TROLLSLATE_SLAB, TROLLSLATE);
        buttonWithItem(TROLLSLATE_BUTTON, TROLLSLATE);
        pressurePlateWithItem(TROLLSLATE_PRESSURE_PLATE, TROLLSLATE);

        simpleBlock(POLISHED_TROLLSLATE.get());
        stairsWithItem(POLISHED_TROLLSLATE_STAIRS, POLISHED_TROLLSLATE);
        slabWithItem(POLISHED_TROLLSLATE_SLAB, POLISHED_TROLLSLATE);
        wallWithItem(POLISHED_TROLLSLATE_WALL, POLISHED_TROLLSLATE);

        simpleBlock(COBBLED_TROLLSLATE.get());
        stairsWithItem(COBBLED_TROLLSLATE_STAIRS, COBBLED_TROLLSLATE);
        slabWithItem(COBBLED_TROLLSLATE_SLAB, COBBLED_TROLLSLATE);
        wallWithItem(COBBLED_TROLLSLATE_WALL, COBBLED_TROLLSLATE);

        simpleBlock(TROLLSLATE_BRICKS.get());
        stairsWithItem(TROLLSLATE_BRICK_STAIRS, TROLLSLATE_BRICKS);
        slabWithItem(TROLLSLATE_BRICK_SLAB, TROLLSLATE_BRICKS);
        wallWithItem(TROLLSLATE_BRICK_WALL, TROLLSLATE_BRICKS);

        simpleBlock(TROLLSLATE_TILES.get());
        stairsWithItem(TROLLSLATE_TILE_STAIRS, TROLLSLATE_TILES);
        slabWithItem(TROLLSLATE_TILE_SLAB, TROLLSLATE_TILES);
        wallWithItem(TROLLSLATE_TILE_WALL, TROLLSLATE_TILES);

        simpleBlock(CRACKED_TROLLSLATE_BRICKS.get());
        simpleBlock(CRACKED_TROLLSLATE_TILES.get());
        simpleBlock(CHISELED_TROLLSLATE.get());

        simpleBlock(BROODSTONE.get());
        stairsWithItem(BROODSTONE_STAIRS, BROODSTONE);
        slabWithItem(BROODSTONE_SLAB, BROODSTONE);
        wallWithItem(BROODSTONE_WALL, BROODSTONE);

        simpleBlock(BROODSTONE_BRICKS.get());
        stairsWithItem(BROODSTONE_BRICK_STAIRS, BROODSTONE_BRICKS);
        slabWithItem(BROODSTONE_BRICK_SLAB, BROODSTONE_BRICKS);
        wallWithItem(BROODSTONE_BRICK_WALL, BROODSTONE_BRICKS);

        simpleBlock(FLUSHDESITE.get());
        stairsWithItem(FLUSHDESITE_STAIRS, FLUSHDESITE);
        slabWithItem(FLUSHDESITE_SLAB, FLUSHDESITE);
        wallWithItem(FLUSHDESITE_WALL, FLUSHDESITE);

        simpleBlock(POLISHED_FLUSHDESITE.get());
        stairsWithItem(POLISHED_FLUSHDESITE_STAIRS, POLISHED_FLUSHDESITE);
        slabWithItem(POLISHED_FLUSHDESITE_SLAB, POLISHED_FLUSHDESITE);

        simpleBlock(PALEORITE.get());
        stairsWithItem(PALEORITE_STAIRS, PALEORITE);
        slabWithItem(PALEORITE_SLAB, PALEORITE);
        wallWithItem(PALEORITE_WALL, PALEORITE);

        simpleBlock(POLISHED_PALEORITE.get());
        stairsWithItem(POLISHED_PALEORITE_STAIRS, POLISHED_PALEORITE);
        slabWithItem(POLISHED_PALEORITE_SLAB, POLISHED_PALEORITE);

        simpleBlock(ASHENITE.get());
        stairsWithItem(ASHENITE_STAIRS, ASHENITE);
        slabWithItem(ASHENITE_SLAB, ASHENITE);
        wallWithItem(ASHENITE_WALL, ASHENITE);

        simpleBlock(POLISHED_ASHENITE.get());
        stairsWithItem(POLISHED_ASHENITE_STAIRS, POLISHED_ASHENITE);
        slabWithItem(POLISHED_ASHENITE_SLAB, POLISHED_ASHENITE);

        simpleBlock(TROLLSTONE_COAL_ORE.get());
        simpleBlock(TROLLSTONE_COPPER_ORE.get());
        simpleBlock(TROLLSTONE_IRON_ORE.get());
        simpleBlock(TROLLSTONE_REDSTONE_ORE.get());
        simpleBlock(TROLLSTONE_GOLD_ORE.get());
        simpleBlock(TROLLSTONE_LAPIS_ORE.get());
        simpleBlock(TROLLSTONE_DIAMOND_ORE.get());
        simpleBlock(TROLLSTONE_QUARTZ_ORE.get());
        simpleBlock(TROLLSTONE_CRUXITE_ORE.get());
        simpleBlock(TROLLSTONE_URANIUM_ORE.get());
        simpleBlock(TROLLSTONE_RUBY_ORE.get());
        simpleBlock(TROLLSLATE_COAL_ORE.get());
        simpleBlock(TROLLSLATE_COPPER_ORE.get());
        simpleBlock(TROLLSLATE_IRON_ORE.get());
        simpleBlock(TROLLSLATE_REDSTONE_ORE.get());
        simpleBlock(TROLLSLATE_GOLD_ORE.get());
        simpleBlock(TROLLSLATE_LAPIS_ORE.get());
        simpleBlock(TROLLSLATE_DIAMOND_ORE.get());
        simpleBlock(TROLLSLATE_URANIUM_ORE.get());
        simpleBlock(TROLLSLATE_RUBY_ORE.get());

        simpleBlock(RAINBOW_SAND.get());
        simpleBlockWithItem(RAINBOW_SANDSTONE,
                id -> models().cubeBottomTop(id.getPath(),
                        texture(id),
                        texture(id.withSuffix("_bottom")),
                        texture(id.withSuffix("_top"))));
        wallWithItem(RAINBOW_SANDSTONE_WALL, RAINBOW_SANDSTONE);
        simpleBlockWithItem(CUT_RAINBOW_SANDSTONE,
                id -> models().cubeBottomTop(id.getPath(),
                        texture(id),
                        texture(id("rainbow_sandstone_top")),
                        texture(id("rainbow_sandstone_top"))));
        simpleBlock(SMOOTH_RAINBOW_SANDSTONE.get());
        slabWithItem(SMOOTH_RAINBOW_SANDSTONE_SLAB, SMOOTH_RAINBOW_SANDSTONE);
        stairsWithItem(SMOOTH_RAINBOW_SANDSTONE_STAIRS, SMOOTH_RAINBOW_SANDSTONE);
        simpleBlockWithItem(CHISELED_RAINBOW_SANDSTONE,
                id -> models().cubeBottomTop(id.getPath(),
                        texture(id),
                        texture(id("rainbow_sandstone_top")),
                        texture(id("rainbow_sandstone_top"))));

        simpleBlock(DARKSAND.get());
        simpleBlockWithItem(DARKSANDSTONE,
                id -> models().cubeBottomTop(id.getPath(),
                        texture(id),
                        texture(id.withSuffix("_bottom")),
                        texture(id.withSuffix("_top"))));
        wallWithItem(DARKSANDSTONE_WALL, DARKSANDSTONE);
        simpleBlockWithItem(CUT_DARKSANDSTONE,
                id -> models().cubeBottomTop(id.getPath(),
                        texture(id),
                        texture(id("darksandstone_top")),
                        texture(id("darksandstone_top"))));
        simpleBlock(SMOOTH_DARKSANDSTONE.get());
        slabWithItem(SMOOTH_DARKSANDSTONE_SLAB, SMOOTH_DARKSANDSTONE);
        stairsWithItem(SMOOTH_DARKSANDSTONE_STAIRS, SMOOTH_DARKSANDSTONE);
        simpleBlockWithItem(CHISELED_DARKSANDSTONE,
                id -> models().cubeBottomTop(id.getPath(),
                        texture(id),
                        texture(id("darksandstone_top")),
                        texture(id("darksandstone_top"))));

        simpleBlock(RED_STONE.get());
        wallWithItem(RED_STONE_WALL, RED_STONE);
        buttonWithItem(RED_STONE_BUTTON, RED_STONE);
        pressurePlateWithItem(RED_STONE_PRESSURE_PLATE, RED_STONE);

        simpleBlock(POLISHED_RED_STONE.get());
        stairsWithItem(POLISHED_RED_STONE_STAIRS, POLISHED_RED_STONE);
        slabWithItem(POLISHED_RED_STONE_SLAB, POLISHED_RED_STONE);
        wallWithItem(POLISHED_RED_STONE_WALL, POLISHED_RED_STONE);

        simpleBlock(RED_STONE_BRICKS.get());
        wallWithItem(RED_STONE_BRICK_WALL, RED_STONE_BRICKS);

        logBlock(RED_STONE_COLUMN.get());
        simpleBlock(CHISELED_RED_STONE_BRICKS.get());

        simpleBlock(HORIZONTAL_RED_STONE_BRICKS.get());
        stairsWithItem(HORIZONTAL_RED_STONE_BRICK_STAIRS, HORIZONTAL_RED_STONE_BRICKS);
        slabWithItem(HORIZONTAL_RED_STONE_BRICK_SLAB, HORIZONTAL_RED_STONE_BRICKS);
        wallWithItem(HORIZONTAL_RED_STONE_BRICK_WALL, HORIZONTAL_RED_STONE_BRICKS);

        simpleBlock(VERTICAL_RED_STONE_BRICKS.get());
        stairsWithItem(VERTICAL_RED_STONE_BRICK_STAIRS, VERTICAL_RED_STONE_BRICKS);
        slabWithItem(VERTICAL_RED_STONE_BRICK_SLAB, VERTICAL_RED_STONE_BRICKS);
        wallWithItem(VERTICAL_RED_STONE_BRICK_WALL, VERTICAL_RED_STONE_BRICKS);

        logBlock(RED_STONE_BRICK_TRIM.get());
//        trimWithItem(RED_STONE_BRICK_TRIM,
//                id -> models().cubeColumn(
//                        id.getPath(),
//                        texture(id),
//                        texture("red_stone_bricks")),
//                id -> models().cubeColumn(
//                        id.withSuffix("_flipped").getPath(),
//                        texture(id.withSuffix("_flipped")),
//                        texture("red_stone_bricks")));

        simpleHorizontalWithItem(RED_STONE_BRICK_EMBEDDED_LADDER,
                id -> models().getExistingFile(id));
        simpleHorizontalWithItem(STEEP_RED_STONE_BRICK_STAIRS_BASE, this::existing);
        simpleHorizontalWithItem(STEEP_RED_STONE_BRICK_STAIRS_TOP, this::existing);

        stairsWithItem(RED_STONE_STAIRS, RED_STONE);
        stairsWithItem(RED_STONE_BRICK_STAIRS, RED_STONE_BRICKS);
        slabWithItem(RED_STONE_SLAB, RED_STONE);
        slabWithItem(RED_STONE_BRICK_SLAB, RED_STONE_BRICKS);

        simpleBlock(RED_STONE_BRICK_FROG.get());
        simpleBlock(RED_STONE_BRICK_LOTUS.get());
        simpleBlock(RED_STONE_BRICK_NAK_LEFT.get());
        simpleBlock(RED_STONE_BRICK_NAK_RIGHT.get());
        simpleBlock(RED_STONE_BRICK_SKAIA.get());

        simpleBlock(BLUE_STONE.get());
        wallWithItem(BLUE_STONE_WALL, BLUE_STONE);
        buttonWithItem(BLUE_STONE_BUTTON, BLUE_STONE);
        pressurePlateWithItem(BLUE_STONE_PRESSURE_PLATE, BLUE_STONE);

        simpleBlock(POLISHED_BLUE_STONE.get());
        stairsWithItem(POLISHED_BLUE_STONE_STAIRS, POLISHED_BLUE_STONE);
        slabWithItem(POLISHED_BLUE_STONE_SLAB, POLISHED_BLUE_STONE);
        wallWithItem(POLISHED_BLUE_STONE_WALL, POLISHED_BLUE_STONE);

        simpleBlock(BLUE_STONE_BRICKS.get());
        wallWithItem(BLUE_STONE_BRICK_WALL, BLUE_STONE_BRICKS);

        logBlock(BLUE_STONE_COLUMN.get());
        simpleBlock(CHISELED_BLUE_STONE_BRICKS.get());

        simpleBlock(HORIZONTAL_BLUE_STONE_BRICKS.get());
        stairsWithItem(HORIZONTAL_BLUE_STONE_BRICK_STAIRS, HORIZONTAL_BLUE_STONE_BRICKS);
        slabWithItem(HORIZONTAL_BLUE_STONE_BRICK_SLAB, HORIZONTAL_BLUE_STONE_BRICKS);
        wallWithItem(HORIZONTAL_BLUE_STONE_BRICK_WALL, HORIZONTAL_BLUE_STONE_BRICKS);

        simpleBlock(VERTICAL_BLUE_STONE_BRICKS.get());
        stairsWithItem(VERTICAL_BLUE_STONE_BRICK_STAIRS, VERTICAL_BLUE_STONE_BRICKS);
        slabWithItem(VERTICAL_BLUE_STONE_BRICK_SLAB, VERTICAL_BLUE_STONE_BRICKS);
        wallWithItem(VERTICAL_BLUE_STONE_BRICK_WALL, VERTICAL_BLUE_STONE_BRICKS);

        logBlock(BLUE_STONE_BRICK_TRIM.get());
//        trimWithItem(BLUE_STONE_BRICK_TRIM,
//                id -> models().cubeColumn(
//                        id.getPath(),
//                        texture(id),
//                        texture("blue_stone_bricks")),
//                id -> models().cubeColumn(
//                        id.withSuffix("_flipped").getPath(),
//                        texture(id.withSuffix("_flipped")),
//                        texture("blue_stone_bricks")));

        simpleBlock(BLUE_STONE_BRICK_IGUANA_LEFT.get());
        simpleBlock(BLUE_STONE_BRICK_IGUANA_RIGHT.get());
        simpleBlock(BLUE_STONE_BRICK_SALAMANDER_LEFT.get());
        simpleBlock(BLUE_STONE_BRICK_SALAMANDER_RIGHT.get());
        simpleBlock(BLUE_STONE_BRICK_TURTLE.get());

        stairsWithItem(BLUE_STONE_STAIRS, BLUE_STONE);
        stairsWithItem(BLUE_STONE_BRICK_STAIRS, BLUE_STONE_BRICKS);
        slabWithItem(BLUE_STONE_SLAB, BLUE_STONE);
        slabWithItem(BLUE_STONE_BRICK_SLAB, BLUE_STONE_BRICKS);

        simpleHorizontalWithItem(BLUE_STONE_BRICK_EMBEDDED_LADDER,
                id -> models().getExistingFile(id));
        simpleHorizontalWithItem(STEEP_BLUE_STONE_BRICK_STAIRS_BASE, this::existing);
        simpleHorizontalWithItem(STEEP_BLUE_STONE_BRICK_STAIRS_TOP, this::existing);

        logBlock(STRIPPED_COBALT_LOG.get());
        axisWithItem(STRIPPED_COBALT_WOOD,
                id -> models().cubeColumn(id.getPath(),
                        texture("stripped_cobalt_log"),
                        texture("stripped_cobalt_log")));
        logBlock(COBALT_LOG.get());
        axisWithItem(COBALT_WOOD,
                id -> models().cubeColumn(id.getPath(),
                        texture("cobalt_log"),
                        texture("cobalt_log")));
        simpleBlock(COBALT_LEAVES.get());
        simpleBlock(COBALT_SAPLING, id -> models().cross(id.getPath(), texture(id)).renderType("cutout"));
        pottedSaplingBlock(POTTED_COBALT_SAPLING, COBALT_SAPLING);
        simpleBlock(COBALT_PLANKS.get());
        stairsWithItem(COBALT_PLANKS_STAIRS, COBALT_PLANKS);
        slabWithItem(COBALT_PLANKS_SLAB, COBALT_PLANKS);
        buttonWithItem(COBALT_PLANKS_BUTTON, COBALT_PLANKS);
        pressurePlateWithItem(COBALT_PLANKS_PRESSURE_PLATE, COBALT_PLANKS);
        fenceWithItem(COBALT_PLANKS_FENCE, COBALT_PLANKS);
        fenceGateWithItem(COBALT_PLANKS_FENCE_GATE, COBALT_PLANKS);
        simpleDoorBlock(COBALT_PLANKS_DOOR);
        trapDoorWithItem(COBALT_PLANKS_TRAPDOOR);
        signBlock(COBALT_PLANKS_SIGN.get(), COBALT_PLANKS_WALL_SIGN.get(),
                blockTexture(COBALT_PLANKS.get()));
        hangingSignBlock(COBALT_PLANKS_HANGING_SIGN.get(), COBALT_PLANKS_WALL_HANGING_SIGN.get(),
                blockTexture(COBALT_PLANKS.get()));
    }

    private ModelFile existing(ResourceLocation id)
    {
        return this.models().getExistingFile(id);
    }

    public ModelFile ladder(ResourceLocation id)
    {
        ResourceLocation texture = texture(id);
        String textureKey = "texture";
        return this.models().getBuilder(id.getPath())
                .ao(false)
                .renderType("cutout")
                .texture("particle", texture)
                .texture(textureKey, texture)
                .element()
                .from(0, 0, 15.2F)
                .to(16, 16, 15.2F)
                .shade(false)
                .face(Direction.NORTH).uvs(0, 0, 16, 16).texture('#' + textureKey).end()
                .face(Direction.SOUTH).uvs(0, 0, 16, 16).texture('#' + textureKey).end()
                .end();
    }

    public void hangingSignBlock(Block signBlock, Block wallSignBlock, ResourceLocation texture)
    {
        ModelFile sign = models().sign(name(signBlock), texture);
        hangingSignBlock(signBlock, wallSignBlock, sign);
    }

    public void hangingSignBlock(Block signBlock, Block wallSignBlock, ModelFile sign)
    {
        simpleBlock(signBlock, sign);
        simpleBlock(wallSignBlock, sign);
    }

    private String name(Block block)
    {
        return key(block).getPath();
    }

    private ResourceLocation key(Block block)
    {
        return BuiltInRegistries.BLOCK.getKey(block);
    }

    private BlockModelBuilder cubeAll(ResourceLocation id)
    {
        return models().cubeAll(id.getPath(), texture(id));
    }

    ModelFile empty(String path, ResourceLocation particleTexture)
    {
        return models().getBuilder(path).texture("particle", particleTexture);
    }

    private ModelFile fluidModel(ResourceLocation id)
    {
        return empty(id.getPath(), texture(id.withPrefix("still_")));
    }

    private ConfiguredModel[] variantModels(int count, IntFunction<ModelFile> modelProvider)
    {
        ConfiguredModel[] models = new ConfiguredModel[count];
        for(int i = 0; i < count; i++)
            models[i] = new ConfiguredModel(modelProvider.apply(i));

        return models;
    }

    private ConfiguredModel[] weightedVariantModels(int[] weights, IntFunction<ModelFile> modelProvider)
    {
        ConfiguredModel[] models = new ConfiguredModel[weights.length];
        for(int i = 0; i < weights.length; i++)
            models[i] = ConfiguredModel.builder().modelFile(modelProvider.apply(i)).weight(weights[i]).buildLast();

        return models;
    }

    @SuppressWarnings("SameParameterValue")
    public void variantsWithItem(DeferredBlock<?> block, int count, IntFunction<ModelFile> modelProvider)
    {
        ConfiguredModel[] models = variantModels(count, modelProvider);
        getVariantBuilder(block.get()).partialState().setModels(models);
        simpleBlockItem(block.get(), models[0].model);
    }

    public void weightedVariantsWithItem(DeferredBlock<?> block, int[] weights, IntFunction<ModelFile> modelProvider)
    {
        ConfiguredModel[] models = weightedVariantModels(weights, modelProvider);
        getVariantBuilder(block.get()).partialState().setModels(models);
        simpleBlockItem(block.get(), models[0].model);
    }

    private void fluid(DeferredBlock<LiquidBlock> block)
    {
        simpleBlock(block, this::fluidModel);
    }

    public void simpleBlockWithItem(ItemBlockPair<?, ?> pair)
    {
        simpleBlockWithItem(pair::asBlock);
    }

    public void simpleBlockWithItem(Supplier<Block> block)
    {
        simpleBlockWithItem(block.get(), cubeAll(block.get()));
    }

    public void simpleBlock(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider)
    {
        simpleBlock(block.get(), modelProvider.apply(block.getId()));
    }

    public void simpleBlockWithItem(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider)
    {
        simpleBlockWithItem(block.get(), modelProvider.apply(block.getId()));
    }

    public void simpleHorizontal(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider)
    {
        simpleHorizontal(block, 180, modelProvider);
    }

    private void simpleHorizontal(DeferredBlock<?> block, int angleOffset, Function<ResourceLocation, ModelFile> modelProvider)
    {
        var model = modelProvider.apply(block.getId());
        horizontal(block, angleOffset, $ -> model, BlockStateProperties.WATERLOGGED, MSProperties.MACHINE_TOGGLE, BlockStateProperties.POWERED, BlockStateProperties.POWER);
    }

    private void horizontal(DeferredBlock<?> block, Function<BlockState, ModelFile> modelProvider, Property<?>... ignored)
    {
        horizontal(block, 180, modelProvider, ignored);
    }

    private void horizontal(DeferredBlock<?> block, int angleOffset, Function<BlockState, ModelFile> modelProvider, Property<?>... ignored)
    {
        getVariantBuilder(block.get())
                .forAllStatesExcept(state -> ConfiguredModel.builder()
                                .modelFile(modelProvider.apply(state))
                                .rotationY(((int) state.getValue(BlockStateProperties.HORIZONTAL_FACING).toYRot() + angleOffset) % 360)
                                .build(),
                        ignored
                );
    }

    private void simpleHorizontalWithItem(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider)
    {
        var model = modelProvider.apply(block.getId());
        simpleHorizontal(block, $ -> model);
        simpleBlockItem(block.get(), model);
    }

    @SuppressWarnings("SameParameterValue")
    private void simpleHorizontalWithItem(DeferredBlock<?> block, int angleOffset, Function<ResourceLocation, ModelFile> modelProvider)
    {
        var model = modelProvider.apply(block.getId());
        simpleHorizontal(block, angleOffset, $ -> model);
        simpleBlockItem(block.get(), model);
    }

    private void directionalUpWithItem(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider)
    {
        var model = modelProvider.apply(block.getId());
        directionalUp(block, $ -> model, MSProperties.MACHINE_TOGGLE, BlockStateProperties.POWERED);
        simpleBlockItem(block.get(), model);
    }

    /**
     * Sets up a blockstate definition with rotation based on the facing direction with all six directions.
     * Assumes that the model is facing upwards when unrotated.
     */
    private void directionalUp(DeferredBlock<?> block, Function<BlockState, ModelFile> modelProvider, Property<?>... ignored)
    {
        getVariantBuilder(block.get())
                .forAllStatesExcept(state -> {
                    Direction dir = state.getValue(BlockStateProperties.FACING);
                    return ConfiguredModel.builder()
                            .modelFile(modelProvider.apply(state))
                            .rotationX(dir == Direction.DOWN ? 180 : dir.getAxis().isHorizontal() ? 90 : 0)
                            .rotationY(dir.getAxis().isVertical() ? 0 : ((int) dir.toYRot() + 180) % 360)
                            .build();
                }, ignored);
    }

    @SuppressWarnings("SameParameterValue")
    private void directionalNorthWithItem(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider)
    {
        var model = modelProvider.apply(block.getId());
        directionalNorth(block, $ -> model, MSProperties.MACHINE_TOGGLE, BlockStateProperties.POWERED, BlockStateProperties.POWER, BlockStateProperties.WATERLOGGED);
        simpleBlockItem(block.get(), model);
    }

    /**
     * Sets up a blockstate definition with rotation based on the facing direction with all six directions.
     * Assumes that the model is facing northwards when unrotated.
     */
    private void directionalNorth(DeferredBlock<?> block, Function<BlockState, ModelFile> modelProvider, Property<?>... ignored)
    {
        getVariantBuilder(block.get())
                .forAllStatesExcept(state -> {
                    Direction dir = state.getValue(BlockStateProperties.FACING);
                    return ConfiguredModel.builder()
                            .modelFile(modelProvider.apply(state))
                            .rotationX(dir == Direction.DOWN ? 90 : dir == Direction.UP ? 270 : 0)
                            .rotationY(dir == Direction.DOWN ? 180 : dir == Direction.UP ? 0 : ((int) dir.toYRot() + 180) % 360)
                            .build();
                }, ignored);
    }

//    /**
//     * While the standard directional block (with {@link MSBlockStateProvider#directionalUp(DeferredBlock, Function, Property[])}) has the down-facing state rotated 180 degrees along the y-axis,
//     * blocks with this function are instead not rotated in both the up-facing state and the down-facing state.
//     */
    public void unflippedColumnWithItem(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider)
    {
        var model = modelProvider.apply(block.getId());
        getVariantBuilder(block.get())
                .forAllStatesExcept(state -> {
                    Direction dir = state.getValue(BlockStateProperties.FACING);
                    return ConfiguredModel.builder()
                            .modelFile(model)
                            .rotationX(dir.getAxis().isHorizontal() ? 90 : 0)
                            .rotationY(dir.getAxis().isVertical() ? 0 : (((int) dir.toYRot()) + 180) % 360)
                            .build();
                }, BlockStateProperties.WATERLOGGED);
        simpleBlockItem(block.get(), model);
    }

    void trimWithItem(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider, Function<ResourceLocation, ModelFile> flippedModelProvider)
    {
        var model = modelProvider.apply(block.getId());
        var flippedModel = flippedModelProvider.apply(block.getId());
        getVariantBuilder(block.get())
                .forAllStates(state -> {
                    Direction dir = state.getValue(BlockStateProperties.FACING);
                    return ConfiguredModel.builder()
                            .modelFile(dir == Direction.DOWN || dir == Direction.SOUTH || dir == Direction.WEST
                                    ? flippedModel : model)
                            .rotationX(dir.getAxis().isHorizontal() ? 90 : 0)
                            .rotationY(dir.getAxis().isVertical() ? 0 : (((int) dir.toYRot()) + 180) % 360)
                            .build();
                });
        simpleBlockItem(block.get(), model);
    }

    public void axisWithItem(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider)
    {
        var model = modelProvider.apply(block.getId());
        axisBlock((RotatedPillarBlock) block.get(), model, model);
        simpleBlockItem(block.get(), model);
    }

    public void stairsWithItem(Supplier<StairBlock> block, DeferredBlock<?> sourceBlock)
    {
        stairsWithItem(block, sourceBlock.getId().getPath(), texture(sourceBlock));
    }

    void stairsWithItem(Supplier<StairBlock> block, String baseName, ResourceLocation texture)
    {
        stairsWithItem(block, baseName, texture, texture, texture);
    }

    private void stairsWithItem(Supplier<StairBlock> block, String baseName, ResourceLocation side, ResourceLocation bottom, ResourceLocation top)
    {
        ModelFile stairs = models().stairs(baseName + "_stairs", side, bottom, top);
        ModelFile stairsInner = models().stairsInner(baseName + "_inner_stairs", side, bottom, top);
        ModelFile stairsOuter = models().stairsOuter(baseName + "_outer_stairs", side, bottom, top);
        stairsBlock(block.get(), stairs, stairsInner, stairsOuter);
        simpleBlockItem(block.get(), stairs);
    }

    public void slabWithItem(Supplier<SlabBlock> block, DeferredBlock<?> sourceBlock)
    {
        slabWithItem(block, sourceBlock.getId().getPath(), texture(sourceBlock));
    }

    public void slabWithItem(Supplier<SlabBlock> block, String baseName, ResourceLocation texture)
    {
        slabWithItem(block, baseName, texture, texture);
    }

    private void slabWithItem(Supplier<SlabBlock> block, String baseName, ResourceLocation side, ResourceLocation topBottom)
    {
        ModelFile slabBottom = models().slab(baseName + "_slab", side, topBottom, topBottom);
        ModelFile slabTop = models().slabTop(baseName + "_slab_top", side, topBottom, topBottom);
        ModelFile doubleSlab = models().getExistingFile(MINEBENT.id(baseName));
        slabBlock(block.get(), slabBottom, slabTop, doubleSlab);
        simpleBlockItem(block.get(), slabBottom);
    }

    void wallWithItem(Supplier<WallBlock> block, DeferredBlock<?> sourceBlock)
    {
        wallWithItem(block, sourceBlock.getId().getPath(), texture(sourceBlock));
    }

    public void wallWithItem(Supplier<WallBlock> block, String baseName, ResourceLocation texture)
    {
        wallBlock(block.get(), texture);

        ModelFile wallInventory = models().wallInventory(baseName + "_wall_inventory", texture);
        simpleBlockItem(block.get(), wallInventory);
    }

    public void fenceWithItem(Supplier<FenceBlock> block, DeferredBlock<?> sourceBlock)
    {
        fenceWithItem(block, sourceBlock.getId().getPath(), texture(sourceBlock));
    }

    private void fenceWithItem(Supplier<FenceBlock> block, String baseName, ResourceLocation texture)
    {
        ModelFile fenceInventory = models().fenceInventory(baseName + "_fence_inventory", texture);

        fenceBlock(block.get(), texture);
        simpleBlockItem(block.get(), fenceInventory);
    }

    public void fenceGateWithItem(Supplier<FenceGateBlock> block, DeferredBlock<?> sourceBlock)
    {
        fenceGateWithItem(block, sourceBlock.getId().getPath(), texture(sourceBlock));
    }

    private void fenceGateWithItem(Supplier<FenceGateBlock> block, String baseName, ResourceLocation texture)
    {
        ModelFile fenceGateInventory = models().fenceGate(baseName + "_fence_gate", texture);
        fenceGateBlock(block.get(), texture);
        simpleBlockItem(block.get(), fenceGateInventory);
    }

    public void simpleDoorBlock(DeferredBlock<DoorBlock> block)
    {
        String baseName = block.getId().getPath();
        ResourceLocation doorBottom = MINEBENT.id("block/" + baseName + "_bottom");
        ResourceLocation doorTop = MINEBENT.id("block/" + baseName + "_top");

        doorBlockWithRenderType(block.get(), doorBottom, doorTop, "cutout");
    }

    public void simpleDoorBlock(DeferredBlock<DoorBlock> block, String renderType)
    {
        String baseName = block.getId().getPath();
        ResourceLocation doorBottom = MINEBENT.id("block/" + baseName + "_bottom");
        ResourceLocation doorTop = MINEBENT.id("block/" + baseName + "_top");

        doorBlockWithRenderType(block.get(), doorBottom, doorTop, renderType);
    }

    public void trapDoorWithItem(DeferredBlock<TrapDoorBlock> block)
    {
        trapDoorWithItem(block, block.getId().getPath(), texture(block), "cutout");
    }

    public void trapDoorWithItem(DeferredBlock<TrapDoorBlock> block, String renderType)
    {
        trapDoorWithItem(block, block.getId().getPath(), texture(block), renderType);
    }

    private void trapDoorWithItem(Supplier<TrapDoorBlock> block, String baseName, ResourceLocation texture, String renderType)
    {
        ModelFile trapDoorInventory = models().trapdoorBottom(baseName + "_bottom", texture);

        trapdoorBlockWithRenderType(block.get(), texture, true, renderType);
        simpleBlockItem(block.get(), trapDoorInventory);
    }

    public void buttonWithItem(Supplier<ButtonBlock> block, DeferredBlock<?> sourceBlock)
    {
        buttonWithItem(block, sourceBlock.getId().getPath(), texture(sourceBlock));
    }

    public void buttonWithItem(Supplier<ButtonBlock> block, String baseName, ResourceLocation texture)
    {
        ModelFile buttonInventory = models().buttonInventory(baseName + "_button_inventory", texture);
        buttonBlock(block.get(), texture);
        simpleBlockItem(block.get(), buttonInventory);
    }

    public void pressurePlateWithItem(Supplier<PressurePlateBlock> block, DeferredBlock<?> sourceBlock)
    {
        pressurePlateWithItem(block, sourceBlock.getId().getPath(), texture(sourceBlock));
    }

    public void pressurePlateWithItem(Supplier<PressurePlateBlock> block, String baseName, ResourceLocation texture)
    {
        ModelFile pressurePlateInventory = models().pressurePlate(baseName + "_pressure_plate", texture);
        pressurePlateBlock(block.get(), texture);
        simpleBlockItem(block.get(), pressurePlateInventory);
    }

    private void customLampWithItem(DeferredBlock<?> block)
    {
        customLampWithItem(block, block.getId().getPath(), texture(block));
    }

    public void pottedSaplingBlock(DeferredBlock<Block> block, Supplier<? extends Block> saplingBlock) {
        simpleBlock(block.get(),
                models().withExistingParent(block.getId().getPath(), "block/flower_pot_cross")
                        .renderType("cutout").texture("plant", blockTexture(saplingBlock.get())));
    }

    private void customLampWithItem(Supplier<? extends Block> block, String baseName, ResourceLocation texture)
    {
        ModelFile lampOn = models().cubeAll(baseName + "_on", texture.withSuffix("_on"));
        ModelFile lampOff = models().cubeAll(baseName + "_off", texture.withSuffix("_off"));

        getVariantBuilder(block.get()).forAllStates(state -> {
            if(state.getValue(CustomLampBlock.CLICKED))
            {
                return ConfiguredModel.builder().modelFile(lampOn).build();
            } else
            {
                return ConfiguredModel.builder().modelFile(lampOff).build();
            }
        });

        simpleBlockItem(block.get(), models().cubeAll(baseName + "_on",
                ResourceLocation.fromNamespaceAndPath(MINEBENT.MODID, "block/" + baseName + "_on")));
    }

    private void powerVariableWithItem(DeferredBlock<?> block, ModelFile highPowerModel, ModelFile mediumPowerModel, ModelFile lowPowerModel, ModelFile unpoweredModel)
    {
        getVariantBuilder(block.get())
                .forAllStates(state -> {
                    int power = state.getValue(BlockStateProperties.POWER);
                    ModelFile model;
                    if(power > 10)
                        model = highPowerModel;
                    else if(power > 5)
                        model = mediumPowerModel;
                    else if(power > 0)
                        model = lowPowerModel;
                    else
                        model = unpoweredModel;
                    return ConfiguredModel.builder().modelFile(model).build();
                });
        simpleBlockItem(block.get(), unpoweredModel);
    }

    private ModelFile cakeModel(ResourceLocation id, int bites)
    {
        if(bites == 0)
        {
            return models().getBuilder(id.getPath() + "_uneaten")
                    .texture("particle", texture(id.withSuffix("_side")))
                    .texture("bottom", texture(id.withSuffix("_bottom")))
                    .texture("top", texture(id.withSuffix("_top")))
                    .texture("side", texture(id.withSuffix("_side")))
                    .element()
                    .from(1, 0, 1).to(15, 8, 15)
                    .allFaces((direction, faceBuilder) -> {
                        if(direction == Direction.UP)
                            faceBuilder.texture("#top");
                        else if(direction == Direction.DOWN)
                            faceBuilder.texture("#bottom").cullface(Direction.DOWN);
                        else
                            faceBuilder.texture("#side");
                    })
                    .end();
        } else
        {
            return models().getBuilder(id.getPath() + "_slice" + bites)
                    .texture("particle", texture(id.withSuffix("_side")))
                    .texture("bottom", texture(id.withSuffix("_bottom")))
                    .texture("top", texture(id.withSuffix("_top")))
                    .texture("side", texture(id.withSuffix("_side")))
                    .texture("inside", texture(id.withSuffix("_inner")))
                    .element()
                    .from(1 + 2 * bites, 0, 1).to(15, 8, 15)
                    .allFaces((direction, faceBuilder) -> {
                        if(direction == Direction.UP)
                            faceBuilder.texture("#top");
                        else if(direction == Direction.DOWN)
                            faceBuilder.texture("#bottom").cullface(Direction.DOWN);
                        else if(direction == Direction.WEST)
                            faceBuilder.texture("#inside");
                        else
                            faceBuilder.texture("#side");
                    })
                    .end();
        }
    }

    private ModelFile cakeAltModel(ResourceLocation id, int bites)
    {
        if(bites == 0)
        {
            return models().getBuilder(id.getPath() + "_uneaten")
                    .texture("particle", texture(id.withSuffix("_side")))
                    .texture("bottom", texture(id.withSuffix("_bottom")))
                    .texture("top", texture(id.withSuffix("_top")))
                    .texture("side", texture(id.withSuffix("_side")))
                    .texture("north", texture(id.withSuffix("_north")))
                    .texture("south", texture(id.withSuffix("_south")))
                    .texture("east", texture(id.withSuffix("_east")))
                    .texture("west", texture(id.withSuffix("_west")))
                    .element()
                    .from(1, 0, 1).to(15, 8, 15)
                    .allFaces((direction, faceBuilder) -> {
                        if(direction == Direction.UP) faceBuilder.texture("#top");
                        else if(direction == Direction.DOWN) faceBuilder.texture("#bottom").cullface(Direction.DOWN);
                        else if(direction == Direction.NORTH) faceBuilder.texture("#north");
                        else if(direction == Direction.SOUTH) faceBuilder.texture("#south");
                        else if(direction == Direction.EAST) faceBuilder.texture("#east");
                        else if(direction == Direction.WEST) faceBuilder.texture("#west");
                        else
                            faceBuilder.texture("#side");
                    })
                    .end();
        } else
        {
            return models().getBuilder(id.getPath() + "_slice" + bites)
                    .texture("particle", texture(id.withSuffix("_side")))
                    .texture("bottom", texture(id.withSuffix("_bottom")))
                    .texture("top", texture(id.withSuffix("_top")))
                    .texture("north", texture(id.withSuffix("_north")))
                    .texture("south", texture(id.withSuffix("_south")))
                    .texture("east", texture(id.withSuffix("_east")))
                    .texture("side", texture(id.withSuffix("_side")))
                    .texture("inside", texture(id.withSuffix("_inner")))
                    .element()
                    .from(1 + 2 * bites, 0, 1).to(15, 8, 15)
                    .allFaces((direction, faceBuilder) -> {
                        if(direction == Direction.UP) faceBuilder.texture("#top");
                        else if(direction == Direction.DOWN) faceBuilder.texture("#bottom").cullface(Direction.DOWN);
                        else if(direction == Direction.NORTH) faceBuilder.texture("#north");
                        else if(direction == Direction.SOUTH) faceBuilder.texture("#south");
                        else if(direction == Direction.EAST) faceBuilder.texture("#east");
                        else if(direction == Direction.WEST) faceBuilder.texture("#inside");
                        else faceBuilder.texture("#side");
                    })
                    .end();
        }
    }

    private void cake(DeferredBlock<?> block)
    {
        ResourceLocation id = block.getId();
        getVariantBuilder(block.get()).forAllStates(state -> {
            int bites = state.getValue(CakeBlock.BITES);
            return ConfiguredModel.builder().modelFile(cakeModel(id, bites)).build();
        });
    }

    private void cakeAlt(DeferredBlock<?> block)
    {
        ResourceLocation id = block.getId();
        getVariantBuilder(block.get()).forAllStates(state -> {
            int bites = state.getValue(CakeBlock.BITES);
            return ConfiguredModel.builder().modelFile(cakeAltModel(id, bites)).build();
        });
    }

    private void computerBlockWithExistingModels(DeferredBlock<?> block)
    {
        computerBlock(block,
                existing(block.getId().withSuffix("_off")),
                existing(block.getId().withSuffix("_on")),
                existing(block.getId().withSuffix("_game_loaded")),
                existing(block.getId().withSuffix("_bsod")));
    }

    private void computerBlock(DeferredBlock<?> block, ModelFile off, ModelFile on, ModelFile gameLoaded, ModelFile bsod)
    {
        horizontal(block, state -> switch(state.getValue(ComputerBlock.STATE))
        {
            case OFF -> off;
            case ON -> on;
            case GAME_LOADED -> gameLoaded;
            case BROKEN -> bsod;
        });
    }

    public void flatItem(DeferredItem<?> item, Function<ResourceLocation, ResourceLocation> textureProvider)
    {
        itemModels().withExistingParent(item.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated")).texture("layer0",
                textureProvider.apply(item.getId()));
    }

    public static ResourceLocation texture(DeferredBlock<?> block)
    {
        return texture(block.getId());
    }

    public static ResourceLocation texture(ResourceLocation id)
    {
        return id.withPrefix(ModelProvider.BLOCK_FOLDER + "/");
    }

    public static ResourceLocation texture(String path)
    {
        return ResourceLocation.fromNamespaceAndPath(MINEBENT.MODID, ModelProvider.BLOCK_FOLDER + "/" + path);
    }

    public static ResourceLocation itemTexture(ResourceLocation id)
    {
        return id.withPrefix(ModelProvider.ITEM_FOLDER + "/");
    }

    public static ResourceLocation vanillaTexture(String path)
    {
        return ResourceLocation.withDefaultNamespace(ModelProvider.BLOCK_FOLDER + "/" + path);
    }

    public static ResourceLocation id(String path)
    {
        return ResourceLocation.fromNamespaceAndPath(MINEBENT.MODID, path);
    }
}
