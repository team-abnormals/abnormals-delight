package com.teamabnormals.abnormals_delight.core.data.server.tags;

import com.teamabnormals.abnormals_delight.core.AbnormalsDelight;
import com.teamabnormals.abnormals_delight.core.other.ADConstants;
import com.teamabnormals.abnormals_delight.core.other.tags.ADBlockTags;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.concurrent.CompletableFuture;

public class ADBlockTagsProvider extends BlockTagsProvider {

	public ADBlockTagsProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper helper) {
		super(output, lookupProvider, AbnormalsDelight.MOD_ID, helper);
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void addTags(Provider provider) {
		this.tag(ModTags.Blocks.MINEABLE_WITH_KNIFE).addTags(ADBlockTags.DROPS_FLAVORED_CAKE_SLICE, ADBlockTags.DROPS_YUCCA_GATEAU_SLICE);

		this.tag(ModTags.Blocks.DROPS_CAKE_SLICE).addOptional(ADConstants.SOUL_CANDLE_CAKE).addOptional(ADConstants.CUPRIC_CANDLE_CAKE);
		this.tag(ADBlockTags.DROPS_FLAVORED_CAKE_SLICE).addTags(ADBlockTags.DROPS_VANILLA_CAKE_SLICE, ADBlockTags.DROPS_CHOCOLATE_CAKE_SLICE, ADBlockTags.DROPS_STRAWBERRY_CAKE_SLICE, ADBlockTags.DROPS_BANANA_CAKE_SLICE, ADBlockTags.DROPS_MINT_CAKE_SLICE, ADBlockTags.DROPS_ADZUKI_CAKE_SLICE);
		this.tag(ADBlockTags.DROPS_VANILLA_CAKE_SLICE);
		this.tag(ADBlockTags.DROPS_CHOCOLATE_CAKE_SLICE);
		this.tag(ADBlockTags.DROPS_STRAWBERRY_CAKE_SLICE);
		this.tag(ADBlockTags.DROPS_BANANA_CAKE_SLICE);
		this.tag(ADBlockTags.DROPS_MINT_CAKE_SLICE);
		this.tag(ADBlockTags.DROPS_ADZUKI_CAKE_SLICE);
		this.tag(ADBlockTags.DROPS_YUCCA_GATEAU_SLICE);

		this.tag(ModTags.Blocks.UNAFFECTED_BY_RICH_SOIL).addOptional(ADConstants.CRUSTOSE).addOptional(ADConstants.CRUSTOSE_LOG).addOptional(ADConstants.CRUSTOSE_WOOD).addOptional(ADConstants.POISMOSS).addOptional(ADConstants.EUMUS_POISMOSS);

	}
}