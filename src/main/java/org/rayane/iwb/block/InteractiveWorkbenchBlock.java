package org.rayane.iwb.block;

import org.rayane.iwb.blockentity.InteractiveWorkbenchEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class InteractiveWorkbenchBlock extends BlockWithEntity {
    public InteractiveWorkbenchBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos,
                              PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (world.isClient) return ActionResult.SUCCESS;

        BlockEntity be = world.getBlockEntity(pos);
        if (!(be instanceof InteractiveWorkbenchEntity entity)) return ActionResult.CONSUME;

        ItemStack held = player.getStackInHand(hand);

        if (player.isSneaking()) {
            if (player instanceof ServerPlayerEntity serverPlayer)
                serverPlayer.openHandledScreen(state.createScreenHandlerFactory(world, pos));
            return ActionResult.SUCCESS;
        }

        double lx = hit.getPos().x - Math.floor(hit.getPos().x);
        double lz = hit.getPos().z - Math.floor(hit.getPos().z);
        int sx = (int)(lx * 3);
        int sz = (int)(lz * 3);
        int slot = Math.max(0, Math.min(8, sz * 3 + sx));

        if (!held.isEmpty() && entity.getStack(slot).isEmpty()) {
            ItemStack one = held.copy(); one.setCount(1);
            held.decrement(1);
            entity.setStack(slot, one);
            world.playSound(null, pos, SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.BLOCKS, 0.5f, 1f);
            entity.markDirty();
            return ActionResult.SUCCESS;
        } else if (held.isEmpty() && !entity.getStack(slot).isEmpty()) {
            player.getInventory().offerOrDrop(entity.getStack(slot));
            entity.setStack(slot, ItemStack.EMPTY);
            world.playSound(null, pos, SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.BLOCKS, 0.5f, 0.8f);
            entity.markDirty();
            return ActionResult.SUCCESS;
        }

        return ActionResult.CONSUME;
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new InteractiveWorkbenchEntity(pos, state);
    }
}
