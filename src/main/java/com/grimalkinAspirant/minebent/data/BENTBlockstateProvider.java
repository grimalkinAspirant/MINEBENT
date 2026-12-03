package com.grimalkinAspirant.minebent.data;

import com.grimalkinAspirant.minebent.MINEBENT;

import static com.grimalkinAspirant.minebent.MINEBENT.BLOCKS;
import static com.grimalkinAspirant.minebent.items.MINEBENTBlocks.*;

import com.mraof.minestuck.block.MSBlocks;
import com.mraof.minestuck.block.MSProperties;
import net.minecraft.core.Direction;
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

import java.util.Optional;
import java.util.function.Function;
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

//        simpleBlock(COBALT_WOOD.get());
//        simpleBlock(STRIPPED_COBALT_WOOD.get());
//        simpleBlock(COBALT_PLANKS.get());
//        simpleBlock(COBALT_LEAVES.get());
//        stairsWithItem(COBALT_PLANKS_STAIRS, COBALT_PLANKS);
//        slabWithItem(COBALT_PLANKS_SLAB, COBALT_PLANKS);
//        logBlock(COBALT_LOG.get());
//        logBlock(STRIPPED_COBALT_LOG.get());
//        fenceWithItem(COBALT_PLANKS_FENCE, COBALT_PLANKS);
//        fenceGateWithItem(COBALT_PLANKS_FENCE_GATE, COBALT_PLANKS);
//        simpleBlock(COBALT_SAPLING,
//                id -> models().cross(id.getPath(), texture(id)).renderType("cutout"));
//        flatItem(COBALT_SAPLING, MSBlockStateProvider::texture);
//        pottedSaplingBlock(POTTED_COBALT_SAPLING, COBALT_SAPLING);
//        simpleDoorBlock(COBALT_PLANKS_DOOR);
//        flatItem(COBALT_PLANKS_DOOR, MSBlockStateProvider::itemTexture);
//        trapDoorWithItem(COBALT_PLANKS_TRAPDOOR);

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
        logBlock(RED_STONE_BRICK_TRIM.get());
        simpleBlock(CHISELED_RED_STONE_BRICKS.get());

        simpleBlock(HORIZONTAL_RED_STONE_BRICKS.get());
        stairsWithItem(HORIZONTAL_RED_STONE_BRICK_STAIRS, HORIZONTAL_RED_STONE_BRICKS);
        slabWithItem(HORIZONTAL_RED_STONE_BRICK_SLAB, HORIZONTAL_RED_STONE_BRICKS);
        wallWithItem(HORIZONTAL_RED_STONE_BRICK_WALL, HORIZONTAL_RED_STONE_BRICKS);

        simpleBlock(VERTICAL_RED_STONE_BRICKS.get());
        stairsWithItem(VERTICAL_RED_STONE_BRICK_STAIRS, VERTICAL_RED_STONE_BRICKS);
        slabWithItem(VERTICAL_RED_STONE_BRICK_SLAB, VERTICAL_RED_STONE_BRICKS);
        wallWithItem(VERTICAL_RED_STONE_BRICK_WALL, VERTICAL_RED_STONE_BRICKS);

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
        logBlock(BLUE_STONE_BRICK_TRIM.get());
        simpleBlock(CHISELED_BLUE_STONE_BRICKS.get());

        simpleBlock(HORIZONTAL_BLUE_STONE_BRICKS.get());
        stairsWithItem(HORIZONTAL_BLUE_STONE_BRICK_STAIRS, HORIZONTAL_BLUE_STONE_BRICKS);
        slabWithItem(HORIZONTAL_BLUE_STONE_BRICK_SLAB, HORIZONTAL_BLUE_STONE_BRICKS);
        wallWithItem(HORIZONTAL_BLUE_STONE_BRICK_WALL, HORIZONTAL_BLUE_STONE_BRICKS);

        simpleBlock(VERTICAL_BLUE_STONE_BRICKS.get());
        stairsWithItem(VERTICAL_BLUE_STONE_BRICK_STAIRS, VERTICAL_BLUE_STONE_BRICKS);
        slabWithItem(VERTICAL_BLUE_STONE_BRICK_SLAB, VERTICAL_BLUE_STONE_BRICKS);
        wallWithItem(VERTICAL_BLUE_STONE_BRICK_WALL, VERTICAL_BLUE_STONE_BRICKS);

//        simpleHorizontalWithItem(BLUE_STONE_BRICK_EMBEDDED_LADDER,
//                id -> models().getExistingFile(id));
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
//        hangingSignBlock(COBALT_PLANKS_HANGING_SIGN.get(), COBALT_PLANKS_WALL_HANGING_SIGN.get(),
//                blockTexture(COBALT_PLANKS.get()));
    }

    private ModelFile existing(ResourceLocation id)
    {
        return this.models().getExistingFile(id);
    }

    public void pressurePlateWithItem(Supplier<PressurePlateBlock> block, DeferredBlock<?> sourceBlock)
    {
        pressurePlateWithItem(block, sourceBlock.getId().getPath(), blockTexture(sourceBlock.get()));
    }

    public void pressurePlateWithItem(Supplier<PressurePlateBlock> block, String baseName, ResourceLocation texture)
    {
        ModelFile pressurePlateInventory = models().pressurePlate(baseName + "_pressure_plate", texture);
        pressurePlateBlock(block.get(), texture);
        simpleBlockItem(block.get(), pressurePlateInventory);
    }

    public void buttonWithItem(Supplier<ButtonBlock> block, DeferredBlock<?> sourceBlock)
    {
        buttonWithItem(block, sourceBlock.getId().getPath(), blockTexture(sourceBlock.get()));
    }

    public void buttonWithItem(Supplier<ButtonBlock> block, String baseName, ResourceLocation texture)
    {
        ModelFile buttonInventory = models().buttonInventory(baseName + "_button_inventory", texture);
        buttonBlock(block.get(), texture);
        simpleBlockItem(block.get(), buttonInventory);
    }

    public void wallWithItem(Supplier<WallBlock> block, DeferredBlock<?> sourceBlock){
        wallWithItem(block, sourceBlock.getId().getPath(), blockTexture(sourceBlock.get()));
    }

    public void wallWithItem(Supplier<WallBlock> block, String baseName, ResourceLocation texture){
        wallBlock(block.get(), texture);
        ModelFile wallInventory = models().wallInventory(baseName + "_wall_inventory", texture);
        simpleBlockItem(block.get(), wallInventory);
    }

    public void slabWithItem(Supplier<SlabBlock> block, DeferredBlock<?> sourceBlock){
        slabWithItem(block, sourceBlock.getId().getPath(), blockTexture(sourceBlock.get()));
    }

    void slabWithItem(Supplier<SlabBlock> block, String baseName, ResourceLocation texture){
        slabWithItem(block, baseName, texture, texture);
    }

    void slabWithItem(Supplier<SlabBlock> block, String baseName, ResourceLocation side, ResourceLocation topBottom){
        ModelFile slabBottom = models().slab(baseName + "_slab",side, topBottom, topBottom);
        ModelFile slabTop = models().slabTop(baseName + "_slab_top",side, topBottom, topBottom);
        ModelFile doubleSlab = models().getExistingFile(id(baseName));
        slabBlock(block.get(), slabBottom, slabTop, doubleSlab);
        simpleBlockItem(block.get(), slabBottom);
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

    public void stairsWithItem(Supplier<StairBlock> block, DeferredBlock<?> sourceBlock){
        stairsWithItem(block, sourceBlock.getId().getPath(), blockTexture(sourceBlock.get()));
    }

    void stairsWithItem(Supplier<StairBlock> block, String baseName, ResourceLocation texture){
        stairsWithItem(block, baseName, texture, texture, texture);
    }

    private void stairsWithItem(Supplier<StairBlock> block, String baseName, ResourceLocation side, ResourceLocation bottom, ResourceLocation top){
        ModelFile stairs = models().stairs(baseName +"_stairs", side, bottom, top);
        ModelFile stairsInner = models().stairsInner(baseName +"_inner_stairs", side, bottom, top);
        ModelFile stairsOuter = models().stairsOuter(baseName +"_outer_stairs", side, bottom, top);
        stairsBlock(block.get(), stairs, stairsInner, stairsOuter);
        simpleBlockItem(block.get(), stairs);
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
    public void pottedSaplingBlock(DeferredBlock<Block> block, Supplier<? extends Block> saplingBlock) {
        simpleBlock(block.get(),
                models().withExistingParent(block.getId().getPath(), "block/flower_pot_cross")
                        .renderType("cutout").texture("plant", blockTexture(saplingBlock.get())));
    }
    private void trapDoorWithItem(Supplier<TrapDoorBlock> block, String baseName, ResourceLocation texture, String renderType)
    {
        ModelFile trapDoorInventory = models().trapdoorBottom(baseName + "_bottom", texture);

        trapdoorBlockWithRenderType(block.get(), texture, true, renderType);
        simpleBlockItem(block.get(), trapDoorInventory);
    }
    public void flatItem(DeferredItem<?> item, Function<ResourceLocation, ResourceLocation> textureProvider)
    {
        itemModels().withExistingParent(item.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated")).texture("layer0",
                textureProvider.apply(item.getId()));
    }
    public static ResourceLocation itemTexture(ResourceLocation id)
    {
        return id.withPrefix(ModelProvider.ITEM_FOLDER + "/");
    }
    public void axisWithItem(DeferredBlock<?> block, Function<ResourceLocation, ModelFile> modelProvider)
    {
        var model = modelProvider.apply(block.getId());
        axisBlock((RotatedPillarBlock) block.get(), model, model);
        simpleBlockItem(block.get(), model);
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
    public String getPath() {
        return this.path;
    }
    @SuppressWarnings("SameParameterValue")

    public static ResourceLocation id(String path)
    {
        return ResourceLocation.fromNamespaceAndPath(MINEBENT.MODID, path);
    }
}
