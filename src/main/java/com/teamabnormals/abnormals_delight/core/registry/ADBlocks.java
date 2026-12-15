package com.teamabnormals.abnormals_delight.core.registry;

import com.teamabnormals.abnormals_delight.core.AbnormalsDelight;
import com.teamabnormals.abnormals_delight.core.other.ADConstants;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import net.minecraft.resources.ResourceLocation;

public class ADBlocks {
	public static final BlockSubRegistryHelper BLOCKS = AbnormalsDelight.REGISTRY_HELPER.getBlockSubHelper();

	static {
		addCabinetAlias(ADConstants.ATMOSPHERIC, "rosewood");
		addCabinetAlias(ADConstants.ATMOSPHERIC, "morado");
		addCabinetAlias(ADConstants.ATMOSPHERIC, "yucca");
		addCabinetAlias(ADConstants.ATMOSPHERIC, "kousa");
		addCabinetAlias(ADConstants.ATMOSPHERIC, "aspen");
		addCabinetAlias(ADConstants.ATMOSPHERIC, "laurel");
		addCabinetAlias(ADConstants.ATMOSPHERIC, "grimwood");
		addCabinetAlias(ADConstants.AUTUMNITY, "maple");
		addCabinetAlias(ADConstants.CAVERNS_AND_CHASMS, "azalea");
		addCabinetAlias(ADConstants.ENVIRONMENTAL, "willow");
		addCabinetAlias(ADConstants.ENVIRONMENTAL, "wisteria");
		addCabinetAlias(ADConstants.ENVIRONMENTAL, "plum");
		addCabinetAlias(ADConstants.ENVIRONMENTAL, "pine");
		addCabinetAlias(ADConstants.UPGRADE_AQUATIC, "driftwood");
		addCabinetAlias(ADConstants.UPGRADE_AQUATIC, "river");

		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "copper_knife");
		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "exposed_copper_knife");
		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "weathered_copper_knife");
		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "oxidized_copper_knife");
		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "waxed_copper_knife");
		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "waxed_exposed_copper_knife");
		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "waxed_weathered_copper_knife");
		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "waxed_oxidized_copper_knife");
		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "silver_knife");
		addItemAlias(ADConstants.CAVERNS_AND_CHASMS, "necromium_knife");
	}

	private static void addCabinetAlias(String modId, String wood) {
		String name = wood + "_cabinet";
		BLOCKS.getDeferredRegister().addAlias(location(name), location(modId, name));
		addItemAlias(modId, name);
	}

	private static void addItemAlias(String modId, String name) {
		ADItems.ITEMS.getDeferredRegister().addAlias(location(name), location(modId, name));
	}

	private static ResourceLocation location(String path) {
		return AbnormalsDelight.location(path);
	}

	private static ResourceLocation location(String modId, String path) {
		return ResourceLocation.fromNamespaceAndPath(modId, path);
	}
}