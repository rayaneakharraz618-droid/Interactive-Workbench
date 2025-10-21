package org.rayane.iwb.blockentity;

import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.rayane.iwb.block.ModBlocks;

public class ModBlockEntities {
    public static BlockEntityType<InteractiveWorkbenchEntity> INTERACTIVE_WORKBENCH_ENTITY;

    public static void registerAll() {
        INTERACTIVE_WORKBENCH_ENTITY = Registry.register(
                Registries.BLOCK_ENTITY_TYPE,
                new Identifier("iwb", "interactive_workbench_entity"),
                BlockEntityType.Builder.create(
                        InteractiveWorkbenchEntity::new,
                        ModBlocks.INTERACTIVE_WORKBENCH
                ).build(null)
        );
    }
}
