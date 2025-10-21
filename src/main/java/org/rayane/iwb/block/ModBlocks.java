package org.rayane.iwb.block;

import org.rayane.iwb.IwbMod;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.rayane.iwb.block.InteractiveWorkbenchBlock;

public class ModBlocks {
    public static final Block INTERACTIVE_WORKBENCH = registerBlock("interactive_workbench",
            new InteractiveWorkbenchBlock(FabricBlockSettings.create().strength(2.5f)));

    private static Block registerBlock(String name, Block block) {
        Registry.register(Registries.BLOCK, new Identifier(IwbMod.MOD_ID, name), block);
        Registry.register(Registries.ITEM, new Identifier(IwbMod.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
        return block;
    }

    public static void registerModBlocks() {
        IwbMod.LOGGER.info("Registered mod blocks for " + IwbMod.MOD_ID);
    }
}
