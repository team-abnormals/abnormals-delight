package com.teamabnormals.abnormals_delight.core.data.server;

import com.teamabnormals.abnormals_delight.core.AbnormalsDelight;
import com.teamabnormals.abnormals_delight.core.other.ADConditions;
import com.teamabnormals.abnormals_delight.core.other.ADConstants;
import com.teamabnormals.abnormals_delight.core.other.tags.ADItemTags;
import com.teamabnormals.atmospheric.core.other.tags.AtmosphericItemTags;
import com.teamabnormals.atmospheric.core.registry.AtmosphericItems;
import com.teamabnormals.autumnity.core.registry.AutumnityBlocks;
import com.teamabnormals.autumnity.core.registry.AutumnityItems;
import com.teamabnormals.blueprint.core.data.server.BlueprintRecipeProvider;
import com.teamabnormals.boatload.core.api.BoatloadBoatType;
import com.teamabnormals.buzzier_bees.core.registry.BBBlocks;
import com.teamabnormals.environmental.core.other.tags.EnvironmentalItemTags;
import com.teamabnormals.environmental.core.registry.EnvironmentalBlocks;
import com.teamabnormals.environmental.core.registry.EnvironmentalItems;
import com.teamabnormals.incubation.core.registry.IncubationItems;
import com.teamabnormals.neapolitan.core.other.tags.NeapolitanItemTags;
import com.teamabnormals.neapolitan.core.registry.NeapolitanItems;
import com.teamabnormals.upgrade_aquatic.core.other.tags.UAItemTags;
import com.teamabnormals.upgrade_aquatic.core.registry.UABlocks;
import com.teamabnormals.upgrade_aquatic.core.registry.UAItems;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.apache.commons.lang3.ArrayUtils;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;
import vectorwing.farmersdelight.data.recipe.CookingRecipes;
import vectorwing.farmersdelight.data.recipe.CuttingRecipes;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.abnormals_delight.core.registry.ADItems.*;
import static net.minecraft.data.recipes.RecipeCategory.*;

public class ADRecipeProvider extends BlueprintRecipeProvider implements ADConditions {

	public ADRecipeProvider(PackOutput output, CompletableFuture<Provider> provider) {
		super(AbnormalsDelight.MOD_ID, output, provider);
	}

	@Override
	public void buildRecipes(RecipeOutput output) {
		this.buildMixedRecipes(output);
		this.buildAtmosphericRecipes(output, ATMOSPHERIC_LOADED);
		this.buildAutumnityRecipes(output, AUTUMNITY_LOADED);
		this.buildBoatloadRecipes(output, BOATLOADED);
		this.buildBuzzierBeesRecipes(output, BUZZIER_BEES_LOADED);
		this.buildEnvironmentalRecipes(output, ENVIRONMENTAL_LOADED);
		this.buildIncubationRecipes(output, INCUBATION_LOADED);
		this.buildNeapolitanRecipes(output, NEAPOLITAN_LOADED);
		this.buildUpgradeAquaticRecipes(output, UPGRADE_AQUATIC_LOADED);
	}

	public void buildAtmosphericRecipes(RecipeOutput output, ICondition... conditions) {
		ShapelessRecipeBuilder.shapeless(FOOD, DUNE_PLATTER)
				.requires(Items.COOKED_RABBIT).requires(AtmosphericItems.ALOE_LEAVES).requires(Items.BOWL).requires(AtmosphericItems.ROASTED_YUCCA_FRUIT).requires(AtmosphericItems.YELLOW_BLOSSOMS).requires(AtmosphericItems.BARREL_CACTUS)
				.unlockedBy(getHasName(AtmosphericItems.ALOE_LEAVES), has(AtmosphericItems.ALOE_LEAVES)).unlockedBy(getHasName(AtmosphericItems.ROASTED_YUCCA_FRUIT), has(AtmosphericItems.ROASTED_YUCCA_FRUIT)).unlockedBy(getHasName(AtmosphericItems.BARREL_CACTUS), has(AtmosphericItems.BARREL_CACTUS))
				.save(output.withConditions(conditions));

		CookingPotRecipeBuilder.cookingPotRecipe(PASSION_ALOE_NECTAR, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(Items.HONEY_BOTTLE).addIngredient(AtmosphericItems.ALOE_LEAVES).addIngredient(AtmosphericItemTags.FOODS_PASSION_FRUIT).addIngredient(AtmosphericItemTags.FOODS_PASSION_FRUIT)
				.unlockedBy("has_passion_fruit", has(AtmosphericItemTags.FOODS_PASSION_FRUIT)).unlockedByAnyIngredient(AtmosphericItems.ALOE_LEAVES)
				.setRecipeBookTab(CookingPotRecipeBookTab.DRINKS).save(output.withConditions(conditions));

		cuttingRecipe(output, AtmosphericItems.YUCCA_GATEAU, YUCCA_GATEAU_SLICE, 10, conditions);
	}

	public void buildAutumnityRecipes(RecipeOutput output, ICondition... conditions) {
		ShapelessRecipeBuilder.shapeless(FOOD, AutumnityItems.PUMPKIN_BREAD, 2)
				.requires(AutumnityItems.SYRUP_BOTTLE).requires(ModItems.PUMPKIN_SLICE.get())
				.requires(Items.WHEAT, 2).unlockedBy(getHasName(AutumnityItems.SYRUP_BOTTLE), has(AutumnityItems.SYRUP_BOTTLE))
				.save(output.withConditions(AUTUMNITY_LOADED), wrapRecipeID(AutumnityItems.PUMPKIN_BREAD));

		ShapelessRecipeBuilder.shapeless(FOOD, MAPLE_GLAZED_BACON)
				.requires(ModItems.COOKED_BACON.get()).requires(AutumnityItems.SYRUP_BOTTLE)
				.unlockedBy(getHasName(ModItems.COOKED_BACON.get()), has(ModItems.COOKED_BACON.get()))
				.unlockedBy(getHasName(AutumnityItems.SYRUP_BOTTLE), has(AutumnityItems.SYRUP_BOTTLE))
				.save(output.withConditions(conditions));

		ShapelessRecipeBuilder.shapeless(FOOD, MAPLE_COOKIE, 8)
				.requires(AutumnityItems.SYRUP_BOTTLE).requires(Items.WHEAT).requires(Items.WHEAT)
				.unlockedBy(getHasName(AutumnityItems.SYRUP_BOTTLE), has(AutumnityItems.SYRUP_BOTTLE)).save(output.withConditions(conditions));

		CookingPotRecipeBuilder.cookingPotRecipe(ESCARGOT, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP, AutumnityItems.SNAIL_SHELL_PIECE)
				.addIngredient(AutumnityBlocks.SNAIL_GOO, 2).addIngredient(CommonTags.Items.CROPS_ONION).addIngredient(Tags.Items.DRINKS_MILK)
				.unlockedByAnyIngredient(AutumnityBlocks.SNAIL_GOO, AutumnityItems.SNAIL_SHELL_PIECE)
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(output.withConditions(conditions));
	}

	public void buildBoatloadRecipes(RecipeOutput output, ICondition... conditions) {
		salvageBlockFromVehicle(output, BoatloadBoatType.OAK, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.BIRCH, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.SPRUCE, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.JUNGLE, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.ACACIA, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.DARK_OAK, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.MANGROVE, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.CHERRY, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.BAMBOO, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.CRIMSON, conditions);
		salvageBlockFromVehicle(output, BoatloadBoatType.WARPED, conditions);
	}

	public void buildBuzzierBeesRecipes(RecipeOutput output, ICondition... conditions) {
		cuttingRecipe(output, BBBlocks.BUTTERCUP, Items.YELLOW_DYE, 2, conditions);
		cuttingRecipe(output, BBBlocks.PINK_CLOVER, Items.PINK_DYE, 2, conditions);
		cuttingRecipe(output, BBBlocks.WHITE_CLOVER, Items.WHITE_DYE, 2, conditions);
	}

	public void buildEnvironmentalRecipes(RecipeOutput output, ICondition... conditions) {
		ShapelessRecipeBuilder.shapeless(FOOD, SEARED_VENISON)
				.requires(EnvironmentalItemTags.FOODS_COOKED_VENISON).requires(EnvironmentalItemTags.FOODS_CHERRY).requires(Items.BOWL).requires(EnvironmentalItemTags.FOODS_CHERRY).requires(Items.CARROT)
				.unlockedBy("has_cooked_venison", has(EnvironmentalItemTags.FOODS_COOKED_VENISON)).unlockedBy("has_cherries", has(EnvironmentalItemTags.FOODS_CHERRY))
				.save(output.withConditions(ENVIRONMENTAL_LOADED));

		CookingPotRecipeBuilder.cookingPotRecipe(VENISON_WITH_BAMBOO_SHOOTS, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(EnvironmentalItemTags.FOODS_RAW_VENISON).addIngredient(Items.KELP).addIngredient(Items.BAMBOO).addIngredient(Items.BAMBOO).addIngredient(Tags.Items.FOODS_VEGETABLE)
				.unlockedBy("has_raw_venison", has(EnvironmentalItemTags.FOODS_RAW_VENISON)).unlockedByAnyIngredient(Items.KELP, Items.BAMBOO)
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(output.withConditions(conditions));

		CookingPotRecipeBuilder.cookingPotRecipe(DUCK_NOODLES, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(EnvironmentalItemTags.FOODS_RAW_DUCK).addIngredient(CommonTags.Items.FOODS_PASTA).addIngredient(Items.CARROT).addIngredient(Tags.Items.FOODS_VEGETABLE)
				.unlockedBy("has_raw_duck", has(EnvironmentalItemTags.FOODS_RAW_DUCK)).unlockedByAnyIngredient(ModItems.RAW_PASTA.get())
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(output.withConditions(conditions));

		CookingPotRecipeBuilder.cookingPotRecipe(SLABDISH, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(Tags.Items.FOODS_RAW_FISH).addIngredient(EnvironmentalBlocks.DIANTHUS).addIngredient(Items.BONE_MEAL).addIngredient(ADItemTags.SLABDISH_INGREDIENTS).addIngredient(ADItemTags.SLABDISH_INGREDIENTS)
				.unlockedBy("has_slabdish_ingredients", has(ADItemTags.SLABDISH_INGREDIENTS)).unlockedByAnyIngredient(Items.BONE_MEAL)
				.setRecipeBookTab(CookingPotRecipeBookTab.MISC).save(output.withConditions(conditions));

		ShapelessRecipeBuilder.shapeless(FOOD, CHERRY_COOKIE, 8)
				.requires(EnvironmentalItemTags.FOODS_CHERRY).requires(Items.WHEAT).requires(Items.WHEAT)
				.unlockedBy("has_cherries", has(EnvironmentalItemTags.FOODS_CHERRY)).save(output.withConditions(conditions));

		cuttingRecipe(output, EnvironmentalItems.DUCK, DUCK_FILLET, 2, conditions);
		cuttingRecipe(output, EnvironmentalItems.COOKED_DUCK, COOKED_DUCK_FILLET, 2, conditions);
		conditionalFoodCookingRecipes(output, DUCK_FILLET, COOKED_DUCK_FILLET, conditions);

		cuttingRecipe(output, EnvironmentalItems.VENISON, VENISON_SHANKS, 2, conditions);
		cuttingRecipe(output, EnvironmentalItems.COOKED_VENISON, COOKED_VENISON_SHANKS, 2, conditions);
		conditionalFoodCookingRecipes(output, VENISON_SHANKS, COOKED_VENISON_SHANKS, conditions);
	}

	public void buildIncubationRecipes(RecipeOutput output, ICondition... conditions) {
		conditionalFoodCookingRecipes(output, Items.EGG, ModItems.FRIED_EGG.get(), INCUBATION_NOT_LOADED);

		CookingPotRecipeBuilder.cookingPotRecipe(IncubationItems.SCRAMBLED_EGGS, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(Tags.Items.EGGS).addIngredient(Tags.Items.EGGS).addIngredient(Tags.Items.DRINKS_MILK)
				.unlockedBy("has_eggs", has(Tags.Items.EGGS))
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(output.withConditions(conditions));
	}

	public void buildNeapolitanRecipes(RecipeOutput output, ICondition... conditions) {
		ShapedRecipeBuilder.shaped(FOOD, ModItems.MELON_POPSICLE.get(), 1)
				.pattern(" mm").pattern("imm").pattern("-i ").define('m', Items.MELON_SLICE).define('i', Items.ICE).define('-', Items.STICK)
				.unlockedBy(getHasName(Items.MELON_SLICE), has(Items.MELON_SLICE)).save(output.withConditions(NEAPOLITAN_NOT_LOADED));

		ShapedRecipeBuilder.shaped(FOOD, ModItems.MELON_POPSICLE.get(), 1)
				.pattern(" mm").pattern("imm").pattern("-i ").define('m', Items.MELON_SLICE).define('i', NeapolitanItems.ICE_CUBES).define('-', Items.STICK)
				.unlockedBy(getHasName(Items.MELON_SLICE), has(Items.MELON_SLICE)).save(output.withConditions(NEAPOLITAN_LOADED), wrapRecipeID(ModItems.MELON_POPSICLE.get()));

		ShapelessRecipeBuilder.shapeless(FOOD, NeapolitanItems.ADZUKI_CURRY)
				.requires(NeapolitanItems.ROASTED_ADZUKI_BEANS)
				.requires(NeapolitanItems.DRIED_BANANA)
				.requires(Items.CARROT).requires(ModItems.PUMPKIN_SLICE.get())
				.requires(Items.BOWL)
				.unlockedBy(getHasName(NeapolitanItems.ROASTED_ADZUKI_BEANS.get()), has(NeapolitanItems.ROASTED_ADZUKI_BEANS.get()))
				.save(output.withConditions(conditions), wrapRecipeID(NeapolitanItems.ADZUKI_CURRY));

		CookingPotRecipeBuilder.cookingPotRecipe(NeapolitanItems.ADZUKI_CURRY, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(NeapolitanItems.ADZUKI_BEANS).addIngredient(NeapolitanItemTags.FOODS_BANANA).addIngredient(Tags.Items.CROPS_CARROT).addIngredient(ModItems.PUMPKIN_SLICE.get())
				.unlockedBy(getHasName(NeapolitanItems.ADZUKI_BEANS.get()), has(NeapolitanItems.ADZUKI_BEANS.get()))
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(output.withConditions(conditions));

		CookingPotRecipeBuilder.cookingPotRecipe(NeapolitanItems.ADZUKI_STEW, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(NeapolitanItems.ADZUKI_BEANS, 2).addIngredient(Tags.Items.CROPS_BEETROOT).addIngredient(CommonTags.Items.CROPS_TOMATO).addIngredient(Items.BROWN_MUSHROOM)
				.unlockedBy(getHasName(NeapolitanItems.ADZUKI_BEANS.get()), has(NeapolitanItems.ADZUKI_BEANS.get()))
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(output.withConditions(conditions));

		ShapelessRecipeBuilder.shapeless(FOOD, ModItems.MILK_BOTTLE.get(), 4).requires(Items.MILK_BUCKET).requires(Items.GLASS_BOTTLE, 4).unlockedBy("has_milk_bucket", has(Items.MILK_BUCKET)).save(output.withConditions(NEAPOLITAN_NOT_LOADED));
		ShapelessRecipeBuilder.shapeless(MISC, Items.MILK_BUCKET).requires(Items.BUCKET).requires(ModItems.MILK_BOTTLE.get(), 4).unlockedBy(getHasName(ModItems.MILK_BOTTLE.get()), has(ModItems.MILK_BOTTLE.get())).save(output.withConditions(NEAPOLITAN_NOT_LOADED), ResourceLocation.fromNamespaceAndPath(FarmersDelight.MODID, "milk_bucket_from_bottles"));

		cuttingRecipe(output, NeapolitanItems.ADZUKI_CAKE, ADZUKI_CAKE_SLICE, 7, conditions);
		cuttingRecipe(output, NeapolitanItems.BANANA_CAKE, BANANA_CAKE_SLICE, 7, conditions);
		cuttingRecipe(output, NeapolitanItems.CHOCOLATE_CAKE, CHOCOLATE_CAKE_SLICE, 7, conditions);
		cuttingRecipe(output, NeapolitanItems.MINT_CAKE, MINT_CAKE_SLICE, 7, conditions);
		cuttingRecipe(output, NeapolitanItems.STRAWBERRY_CAKE, STRAWBERRY_CAKE_SLICE, 7, conditions);
		cuttingRecipe(output, NeapolitanItems.VANILLA_CAKE, VANILLA_CAKE_SLICE, 7, conditions);

		cakeRecipe(output, NeapolitanItems.ADZUKI_CAKE, ADZUKI_CAKE_SLICE, conditions);
		cakeRecipe(output, NeapolitanItems.BANANA_CAKE, BANANA_CAKE_SLICE, conditions);
		cakeRecipe(output, NeapolitanItems.CHOCOLATE_CAKE, CHOCOLATE_CAKE_SLICE, conditions);
		cakeRecipe(output, NeapolitanItems.MINT_CAKE, MINT_CAKE_SLICE, conditions);
		cakeRecipe(output, NeapolitanItems.STRAWBERRY_CAKE, STRAWBERRY_CAKE_SLICE, conditions);
		cakeRecipe(output, NeapolitanItems.VANILLA_CAKE, VANILLA_CAKE_SLICE, conditions);
	}

	public void buildUpgradeAquaticRecipes(RecipeOutput output, ICondition... conditions) {
		CookingPotRecipeBuilder.cookingPotRecipe(PICKERELWEED_JUICE, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(UABlocks.PICKERELWEED).addIngredient(UABlocks.PICKERELWEED).addIngredient(Items.SUGAR)
				.unlockedByAnyIngredient(UABlocks.PICKERELWEED)
				.setRecipeBookTab(CookingPotRecipeBookTab.DRINKS).save(output.withConditions(conditions));

		CookingPotRecipeBuilder.cookingPotRecipe(PERCH_WITH_MUSHROOMS, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(UAItemTags.FOODS_RAW_PERCH).addIngredient(ModItems.RED_MUSHROOM_COLONY.get()).addIngredient(CommonTags.Items.CROPS_RICE).addIngredient(CommonTags.Items.CROPS_TOMATO)
				.unlockedByAnyIngredient(UAItems.PERCH, ModItems.RED_MUSHROOM_COLONY.get(), ModItems.RICE.get(), ModItems.TOMATO.get())
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(output.withConditions(conditions));

		CookingPotRecipeBuilder.cookingPotRecipe(PIKE_WITH_BEETROOT, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(UAItemTags.FOODS_RAW_PIKE).addIngredient(UABlocks.PICKERELWEED).addIngredient(UABlocks.PICKERELWEED).addIngredient(Tags.Items.CROPS_BEETROOT)
				.unlockedByAnyIngredient(UAItems.PERCH, UABlocks.PICKERELWEED, Items.BEETROOT)
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(output.withConditions(conditions));

		ShapelessRecipeBuilder.shapeless(FOOD, MULBERRY_COOKIE, 8)
				.requires(UAItems.MULBERRY).requires(Items.WHEAT).requires(Items.WHEAT)
				.unlockedBy(getHasName(UAItems.MULBERRY), has(UAItems.MULBERRY)).save(output.withConditions(conditions));

		cuttingFish(output, UAItems.PIKE, PIKE_SLICE, 2, conditions);
		cuttingFish(output, UAItems.COOKED_PIKE, COOKED_PIKE_SLICE, 2, conditions);
		conditionalFoodCookingRecipes(output, PIKE_SLICE, COOKED_PIKE_SLICE, conditions);

		cuttingFish(output, UAItems.PERCH, PERCH_SLICE, 2, conditions);
		cuttingFish(output, UAItems.COOKED_PERCH, COOKED_PERCH_SLICE, 2, conditions);
		conditionalFoodCookingRecipes(output, PERCH_SLICE, COOKED_PERCH_SLICE, conditions);
	}

	public void buildMixedRecipes(RecipeOutput output) {
		CookingPotRecipeBuilder.cookingPotRecipe(CHERRY_CREAM_SODA, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(Tags.Items.DRINKS_MILK).addIngredient(Items.SUGAR).addIngredient(EnvironmentalItemTags.FOODS_CHERRY).addIngredient(EnvironmentalItemTags.FOODS_CHERRY).addIngredient(NeapolitanItems.DRIED_VANILLA_PODS)
				.unlockedBy("has_cherries", has(EnvironmentalItemTags.FOODS_CHERRY)).unlockedByAnyIngredient(NeapolitanItems.DRIED_VANILLA_PODS)
				.setRecipeBookTab(CookingPotRecipeBookTab.DRINKS).save(output.withConditions(ENVIRONMENTAL_LOADED, NEAPOLITAN_LOADED));

		ShapelessRecipeBuilder.shapeless(FOOD, PASSION_FRUIT_GLAZED_DUCK)
				.requires(EnvironmentalItemTags.FOODS_COOKED_DUCK).requires(AtmosphericItemTags.FOODS_PASSION_FRUIT).requires(Items.BOWL).requires(Items.BAKED_POTATO).requires(CommonTags.Items.CROPS_ONION)
				.unlockedBy("has_cooked_duck", has(EnvironmentalItemTags.FOODS_COOKED_DUCK)).unlockedBy("has_passion_fruit", has(AtmosphericItemTags.FOODS_PASSION_FRUIT))
				.save(output.withConditions(ATMOSPHERIC_LOADED, ENVIRONMENTAL_LOADED));
	}

	public static void cabinetRecipe(RecipeOutput output, ItemLike block, ItemLike slab, ItemLike trapdoor, ICondition... conditions) {
		ShapedRecipeBuilder.shaped(DECORATIONS, block)
				.pattern("___").pattern("D D").pattern("___").define('_', slab).define('D', trapdoor)
				.unlockedBy(getHasName(trapdoor), has(trapdoor))
				.group("fd_cabinet").save(output.withConditions(conditions));
	}

	private static void salvagePlankFromFurniture(RecipeOutput output, WoodType woodType, ItemLike plank, List<? extends ItemLike> furniture, ICondition... conditions) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(furniture.stream().map(ItemStack::new)), CuttingRecipes.AXES, plank, 1, 0.75F).salvaging().save(output.withConditions(conditions), ResourceLocation.parse(woodType.name()).withPrefix("salvaging/").withSuffix("_furniture"));
	}

	private static void salvageBlockFromVehicle(RecipeOutput output, BoatloadBoatType boatType, ICondition... conditions) {
		if (!boatType.registryName().getNamespace().equals(ADConstants.BOATLOAD) || boatType.fireproof()) {
			CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.chestBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.CHEST).salvaging().save(output.withConditions(conditions));
		}

		ICondition[] boatloadConditions = Arrays.stream(conditions).anyMatch(condition -> condition == BOATLOADED) ? conditions : ArrayUtils.add(conditions, BOATLOADED);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.furnaceBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.FURNACE).salvaging().save(output.withConditions(boatloadConditions));
	}

	private static void cuttingRecipe(RecipeOutput output, ItemLike input, ItemLike cut, int count, ICondition... conditions) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(input), CuttingRecipes.KNIVES, cut, count).save(output.withConditions(conditions));
	}

	private static void cuttingFish(RecipeOutput output, ItemLike input, ItemLike cut, int count, ICondition... conditions) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(input), CuttingRecipes.KNIVES, cut, count).addResult(Items.BONE_MEAL).save(output.withConditions(conditions));
	}

	private void cakeRecipe(RecipeOutput output, ItemLike cake, ItemLike slice, ICondition... conditions) {
		ShapelessRecipeBuilder.shapeless(FOOD, cake)
				.requires(slice).requires(slice).requires(slice).requires(slice).requires(slice).requires(slice).requires(slice)
				.unlockedBy(getHasName(slice), has(slice))
				.group("cake").save(output.withConditions(conditions), this.getModConversionRecipeName(cake, slice));
	}

	public static void conditionalFoodCookingRecipes(RecipeOutput recipeOutput, ItemLike input, ItemLike output, ICondition... conditions) {
		conditionalFoodCookingRecipes(recipeOutput, input, output, 0.35F, 200, conditions);
	}

	public static void conditionalFoodCookingRecipes(RecipeOutput recipeOutput, ItemLike input, ItemLike output, float xp, int baseCookTime, ICondition... conditions) {
		SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), FOOD, output, xp, baseCookTime).unlockedBy(getHasName(input), has(input)).save(recipeOutput.withConditions(conditions));
		SimpleCookingRecipeBuilder.smoking(Ingredient.of(input), FOOD, output, xp, baseCookTime / 2).unlockedBy(getHasName(input), has(input)).save(recipeOutput.withConditions(conditions), RecipeBuilder.getDefaultRecipeId(output) + "_from_smoking");
		SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(input), FOOD, output, xp, baseCookTime * 3).unlockedBy(getHasName(input), has(input)).save(recipeOutput.withConditions(conditions), RecipeBuilder.getDefaultRecipeId(output) + "_from_campfire_cooking");
	}

	public static ResourceLocation wrapRecipeID(ItemLike itemLike) {
		return AbnormalsDelight.location(RecipeBuilder.getDefaultRecipeId(itemLike).getPath());
	}
}