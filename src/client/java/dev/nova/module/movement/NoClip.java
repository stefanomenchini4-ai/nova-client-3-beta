package dev.nova.module.movement;

import dev.nova.module.Category;
import dev.nova.module.Module;
import dev.nova.module.setting.NumberSetting;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;

/** Desactiva la colisión con bloques para volar a través de paredes. Solo funciona para moverte: no te deja
 * romper, abrir ni tocar nada que el servidor no te permita igual. */
public class NoClip extends Module {
	private final NumberSetting speed = add(new NumberSetting("Speed", 1.0, 0.1, 5.0, 0.1));

	public NoClip() {
		super("NoClip", "Atravesás bloques al moverte. No te da permiso para interactuar con lo que atravesás.", Category.MOVEMENT);
	}

	@Override
	protected void onEnable() {
		mc.player.noPhysics = true;
	}

	@Override
	protected void onDisable() {
		if (mc.player != null) {
			mc.player.noPhysics = false;
		}
	}

	@Override
	public void onTick() {
		LocalPlayer player = mc.player;
		double sp = speed.get();
		Vec3 horizontal = MovementUtil.horizontal(player, sp);
		double vertical = 0.0;
		if (mc.options.keyJump.isDown()) {
			vertical += sp;
		}
		if (mc.options.keyShift.isDown()) {
			vertical -= sp;
		}
		player.setDeltaMovement(horizontal.x, vertical, horizontal.z);
	}
}
