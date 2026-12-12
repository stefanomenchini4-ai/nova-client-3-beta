package dev.nova.module.render;

import dev.nova.module.Category;
import dev.nova.module.Module;
import dev.nova.module.setting.BooleanSetting;
import dev.nova.render.RenderUtil;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class Esp extends Module {
	public static Esp INSTANCE;

	private final BooleanSetting players = add(new BooleanSetting("Players", true));
	private final BooleanSetting hostile = add(new BooleanSetting("Hostile", true));
	private final BooleanSetting animals = add(new BooleanSetting("Animals", false));
	private final BooleanSetting glow = add(new BooleanSetting("Glow", true));
	private final BooleanSetting box = add(new BooleanSetting("Box", false));
	private final BooleanSetting tracers = add(new BooleanSetting("Tracers", false));
	private final BooleanSetting beacon = add(new BooleanSetting("Beacon (antena)", false));

	public Esp() {
		super("ESP", "Marca entidades a través de paredes: contorno, caja, tracers o antena.", Category.RENDER);
		INSTANCE = this;
	}

	private boolean matches(Entity entity) {
		if (entity == mc.player) {
			return false;
		}
		if (entity instanceof Player) {
			return players.get();
		}
		if (entity instanceof Enemy) {
			return hostile.get();
		}
		if (entity instanceof Animal) {
			return animals.get();
		}
		return false;
	}

	/** Usado por el mixin de glowing; sigue activo aunque "Glow" esté apagado para no romper el toggle en caliente. */
	public boolean shouldGlow(Entity entity) {
		return glow.get() && matches(entity);
	}

	@Override
	public void renderWorld(WorldRenderContext context) {
		if (mc.level == null) {
			return;
		}
		boolean needBox = box.get();
		boolean needTracers = tracers.get();
		boolean needBeacon = beacon.get();
		if (!needBox && !needTracers && !needBeacon) {
			return;
		}

		List<double[]> boxLines = needBox ? RenderUtil.newSegmentList() : null;
		List<double[]> tracerLines = needTracers ? RenderUtil.newSegmentList() : null;
		List<double[]> beaconLines = needBeacon ? RenderUtil.newSegmentList() : null;
		Vec3 eyes = mc.player.getEyePosition(context.tickDelta());

		for (Entity entity : mc.level.entitiesForRendering()) {
			if (!matches(entity)) {
				continue;
			}
			if (needBox) {
				AABB box3d = entity.getBoundingBox().inflate(0.05);
				RenderUtil.addBox(boxLines, box3d);
			}
			if (needTracers) {
				Vec3 target = entity.position().add(0, entity.getBbHeight() * 0.5, 0);
				tracerLines.add(new double[]{eyes.x, eyes.y, eyes.z, target.x, target.y, target.z});
			}
			if (needBeacon) {
				Vec3 base = entity.position();
				beaconLines.add(new double[]{base.x, base.y, base.z, base.x, base.y + 250.0, base.z});
			}
		}

		if (needBox) {
			RenderUtil.drawLines(context, boxLines, 1.0F, 0.35F, 0.95F, 0.9F);
		}
		if (needTracers) {
			RenderUtil.drawLines(context, tracerLines, 1.0F, 0.85F, 0.2F, 0.6F);
		}
		if (needBeacon) {
			RenderUtil.drawLines(context, beaconLines, 0.95F, 0.2F, 0.3F, 0.5F);
		}
	}
}
