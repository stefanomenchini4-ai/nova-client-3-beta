package dev.nova.module;

import com.mojang.blaze3d.platform.InputConstants;
import dev.nova.module.combat.Aimbot;
import dev.nova.module.combat.AntiKnockback;
import dev.nova.module.combat.AutoArmor;
import dev.nova.module.combat.AutoClicker;
import dev.nova.module.combat.AutoPot;
import dev.nova.module.combat.AutoShield;
import dev.nova.module.combat.AutoTotem;
import dev.nova.module.combat.Criticals;
import dev.nova.module.combat.FastPlace;
import dev.nova.module.combat.Hitbox;
import dev.nova.module.combat.KeepSprint;
import dev.nova.module.combat.KillAura;
import dev.nova.module.combat.Surround;
import dev.nova.module.combat.TriggerBot;
import dev.nova.module.movement.AutoSprint;
import dev.nova.module.movement.Fly;
import dev.nova.module.movement.NoClip;
import dev.nova.module.movement.NoFall;
import dev.nova.module.movement.Speed;
import dev.nova.module.movement.WaterWalk;
import dev.nova.module.player.AutoRespawn;
import dev.nova.module.player.Creative;
import dev.nova.module.render.Esp;
import dev.nova.module.render.Finder;
import dev.nova.module.render.Fullbright;
import dev.nova.module.render.Trails;
import dev.nova.module.render.XRay;
import dev.nova.module.render.Zoom;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
	private static final List<Module> MODULES = new ArrayList<>();

	private ModuleManager() {
	}

	public static void init() {
		// Combat
		add(new KillAura());
		add(new TriggerBot());
		add(new AutoTotem());
		add(new Hitbox());
		add(new AutoClicker());
		add(new Criticals());
		add(new AntiKnockback());
		add(new Aimbot());
		add(new AutoArmor());
		add(new AutoShield());
		add(new FastPlace());
		add(new AutoPot());
		add(new Surround());
		add(new KeepSprint());
		// Movement
		add(new Fly());
		add(new Speed());
		add(new AutoSprint());
		add(new NoFall());
		add(new WaterWalk());
		add(new NoClip());
		// Render
		add(new Esp());
		add(new XRay());
		add(new Fullbright());
		add(new Zoom());
		add(new Trails());
		add(new Finder());
		// Player
		add(new Creative());
		add(new AutoRespawn());
	}

	private static void add(Module module) {
		MODULES.add(module);
	}

	public static List<Module> all() {
		return MODULES;
	}

	public static List<Module> byCategory(Category category) {
		List<Module> result = new ArrayList<>();
		for (Module m : MODULES) {
			if (m.getCategory() == category) {
				result.add(m);
			}
		}
		return result;
	}

	@SuppressWarnings("unchecked")
	public static <T extends Module> T get(Class<T> type) {
		for (Module m : MODULES) {
			if (m.getClass() == type) {
				return (T) m;
			}
		}
		return null;
	}

	public static void tick(Minecraft mc) {
		pollKeys(mc);
		if (mc.player == null || mc.level == null) {
			return;
		}
		for (Module m : MODULES) {
			if (m.isEnabled()) {
				m.onTick();
			}
		}
	}

	private static void pollKeys(Minecraft mc) {
		long window = mc.getWindow().getWindow();
		for (Module m : MODULES) {
			int key = m.getKey();
			if (key == GLFW.GLFW_KEY_UNKNOWN) {
				continue;
			}
			boolean down = InputConstants.isKeyDown(window, key);
			if (down && !m.wasKeyDown() && mc.screen == null && mc.player != null) {
				m.toggle();
			}
			m.setKeyDown(down);
		}
	}
}
