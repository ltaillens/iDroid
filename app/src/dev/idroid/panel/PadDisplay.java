// SPDX-License-Identifier: GPL-3.0-or-later
package dev.idroid.panel;

/**
 * The iPad's screen shaped for a near-square display (a foldable's inner one), fixed for one
 * boot. iPadOS draws at 2x. A width is the short side in points; the long side follows the
 * display's own shape, so the panel fills it without bars.
 */
final class PadDisplay {
    static final String PREF = "pad_display";
    /** The firmware's own panel, and a panel of the display's own pixels. */
    static final int STOCK = 0, NATIVE = -1;
    /** iPad mini's width, then the 10.9-inch iPad's. */
    static final int[] CHOICES = {STOCK, 744, 820, NATIVE};
    private static final int SCALE = 2, MIN_POINTS = 744, MAX_PIXELS = 4096;

    /** Whether the display is near enough to square for iPadOS: an unfolded screen or a tablet. */
    static boolean fits(int shortSide, int longSide) {
        return shortSide > 0 && longSide >= shortSide && longSide <= shortSide * 1.6f;
    }

    /** "WxH" in backing pixels, or null for the firmware's own panel. */
    static String mode(int choice, int shortSide, int longSide) {
        if (choice != 744 && choice != 820 && choice != NATIVE) return null;
        if (!fits(shortSide, longSide)) return null;
        int points = choice == NATIVE ? shortSide / SCALE : choice;
        if (points < MIN_POINTS) return null;
        // Even points on both sides, so halves of the screen fall on whole pixels.
        points = points / 2 * 2;
        int height = 2 * Math.round(points * ((float) longSide / shortSide) / 2);
        if (height * SCALE > MAX_PIXELS) return null;
        return points * SCALE + "x" + height * SCALE;
    }

    private PadDisplay() { }
}
