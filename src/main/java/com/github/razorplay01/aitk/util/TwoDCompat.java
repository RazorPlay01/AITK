package com.github.razorplay01.aitk.util;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class TwoDCompat {

	private static final boolean LOADED;
	private static Object CONFIG = null;

	static {
		boolean loaded = false;
		try {
			Class<?> clazz = Class.forName("com.gaura.twod_projectiles.TwoDProjectiles");
			CONFIG = clazz.getField("CONFIG").get(null);
			loaded = true;
		} catch (Throwable ignored) {}
		LOADED = loaded;
	}

	public static boolean isLoaded() {
		return LOADED;
	}

	public static boolean shouldRenderTwoDArrow() {
		if (!LOADED || CONFIG == null) return false;
		try {
			return (boolean) CONFIG.getClass().getField("renderTwoDArrow").get(CONFIG);
		} catch (Throwable t) {
			return false;
		}
	}

	public static float getArrowScale() {
		try {
			return (float) CONFIG.getClass().getField("arrowScale").get(CONFIG);
		} catch (Throwable t) {
			return 1.0F;
		}
	}

	public static float getArrowOffset() {
		try {
			return (float) CONFIG.getClass().getField("arrowOffset").get(CONFIG);
		} catch (Throwable t) {
			return 0.0F;
		}
	}

	public static float getArrowAngle() {
		try {
			Class<?> clazz = Class.forName("com.gaura.twod_projectiles.TwoDProjectiles");
			return (float) clazz.getMethod("getArrowAngle", ItemStack.class)
					.invoke(null, Items.ARROW.getDefaultInstance());
		} catch (Throwable t) {
			return 0.0F;
		}
	}

	private TwoDCompat() {}
}
