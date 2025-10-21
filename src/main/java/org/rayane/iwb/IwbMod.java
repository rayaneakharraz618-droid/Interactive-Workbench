package org.rayane.iwb;

import net.fabricmc.api.ModInitializer;
import org.rayane.iwb.block.ModBlocks;
import org.rayane.iwb.blockentity.ModBlockEntities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IwbMod implements ModInitializer {
    public static final String MOD_ID = "iwb";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Interactive Workbench Mod...");

        ModBlocks.registerModBlocks();
        ModBlockEntities.registerAll();
    }
}
