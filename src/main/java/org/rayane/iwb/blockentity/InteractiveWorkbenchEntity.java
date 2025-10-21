package org.rayane.iwb.blockentity;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;

public class InteractiveWorkbenchEntity extends BlockEntity {
    public final DefaultedList<ItemStack> items = DefaultedList.ofSize(9, ItemStack.EMPTY);

    public InteractiveWorkbenchEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.INTERACTIVE_WORKBENCH_ENTITY, pos, state);

    }

    public ItemStack getStack(int slot) { return items.get(slot); }

    public DefaultedList<ItemStack> getItems() {
        return items;
    }

    public void setStack(int slot, ItemStack stack) {
        items.set(slot, stack);
        markDirty();
    }

    @Override
    protected void writeNbt(NbtCompound nbt) {
        // save stuff
        super.writeNbt(nbt);
    }

    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);
        // load stuff
    }

}
