package org.rayane.iwb.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;
import org.rayane.iwb.blockentity.InteractiveWorkbenchEntity;


public class InteractiveWorkbenchRenderer implements BlockEntityRenderer<InteractiveWorkbenchEntity> {
    @Override
    public void render(InteractiveWorkbenchEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay) {
        ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();

        for (int i = 0; i < 9; i++) {
            ItemStack stack = entity.getItems().get(i);
            if (stack == null || stack.isEmpty()) continue;

            matrices.push();
            int x = i % 3;
            int z = i / 3;
            double tx = 0.2 + x * 0.3;
            double tz = 0.2 + z * 0.3;
            matrices.translate(tx, 1.02, tz);
            matrices.scale(0.5f, 0.5f, 0.5f);

            var model = itemRenderer.getModel(stack, entity.getWorld(), null, 0);
            itemRenderer.renderItem(
                    stack,
                    ModelTransformationMode.FIXED,
                    false,
                    matrices,
                    vertexConsumers,
                    light,
                    overlay,
                    model
            );

            matrices.pop();
        }
    }

}
