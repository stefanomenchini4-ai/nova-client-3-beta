package dev.nova.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;

/**
 * Dibuja líneas en el mundo con el test de profundidad desactivado, para que se vean a través de paredes.
 * Pensado para ESP, tracers, trails y marcadores del buscador de bloques.
 */
public final class RenderUtil {
	private RenderUtil() {
	}

	/** Agrega las 12 aristas de una caja a la lista de segmentos (cada segmento: x1,y1,z1,x2,y2,z2). */
	public static void addBox(List<double[]> segments, AABB box) {
		double x0 = box.minX, y0 = box.minY, z0 = box.minZ;
		double x1 = box.maxX, y1 = box.maxY, z1 = box.maxZ;

		segments.add(new double[]{x0, y0, z0, x1, y0, z0});
		segments.add(new double[]{x1, y0, z0, x1, y0, z1});
		segments.add(new double[]{x1, y0, z1, x0, y0, z1});
		segments.add(new double[]{x0, y0, z1, x0, y0, z0});

		segments.add(new double[]{x0, y1, z0, x1, y1, z0});
		segments.add(new double[]{x1, y1, z0, x1, y1, z1});
		segments.add(new double[]{x1, y1, z1, x0, y1, z1});
		segments.add(new double[]{x0, y1, z1, x0, y1, z0});

		segments.add(new double[]{x0, y0, z0, x0, y1, z0});
		segments.add(new double[]{x1, y0, z0, x1, y1, z0});
		segments.add(new double[]{x1, y0, z1, x1, y1, z1});
		segments.add(new double[]{x0, y0, z1, x0, y1, z1});
	}

	public static List<double[]> newSegmentList() {
		return new ArrayList<>();
	}

	/** Dibuja todos los segmentos cargados en una sola tanda, ignorando qué hay delante. */
	public static void drawLines(WorldRenderContext context, List<double[]> segments, float r, float g, float b, float a) {
		if (segments.isEmpty()) {
			return;
		}
		PoseStack poseStack = context.matrixStack();
		Vec3 cam = context.camera().getPosition();

		poseStack.pushPose();
		poseStack.translate(-cam.x, -cam.y, -cam.z);
		Matrix4f matrix = poseStack.last().pose();

		RenderSystem.disableDepthTest();
		RenderSystem.disableCull();
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		RenderSystem.lineWidth(2.0F);
		RenderSystem.setShader(GameRenderer::getPositionColorShader);

		Tesselator tesselator = Tesselator.getInstance();
		BufferBuilder buffer = tesselator.getBuilder();
		buffer.begin(VertexFormat.Mode.LINES, DefaultVertexFormat.POSITION_COLOR);
		for (double[] seg : segments) {
			buffer.vertex(matrix, (float) seg[0], (float) seg[1], (float) seg[2]).color(r, g, b, a).endVertex();
			buffer.vertex(matrix, (float) seg[3], (float) seg[4], (float) seg[5]).color(r, g, b, a).endVertex();
		}
		BufferUploader.drawWithShader(buffer.end());

		RenderSystem.lineWidth(1.0F);
		RenderSystem.disableBlend();
		RenderSystem.enableCull();
		RenderSystem.enableDepthTest();
		poseStack.popPose();
	}
}
