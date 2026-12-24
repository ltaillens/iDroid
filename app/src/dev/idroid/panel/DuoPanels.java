// SPDX-License-Identifier: GPL-3.0-or-later
package dev.idroid.panel;

/**
 * The sizes an iPhone Duo's two panels are given: the Duo's own in points at 3x or 2x, or with
 * the shapes of an Oppo Find N6's screens (1140 x 2616 outside, 2248 x 2480 inside, held like a
 * book with the inner panel a quarter turn from it). There the side SpringBoard counts columns
 * along keeps the Duo's points, and the other follows the screen's shape.
 */
final class DuoPanels {
    /** Points, the way up the device tree has the panels: outer, inner. */
    static final int[] OUTER = {466, 678}, INNER = {669, 951};
    static final int[] SCREEN_OUTER = {1140, 2616}, SCREEN_INNER = {2248, 2480};

    static int[][] of(boolean fill, int scale) {
        int[] outer = OUTER, inner = INNER;
        if (fill) {
            outer = new int[] {OUTER[0], Math.round(OUTER[0] * (float) SCREEN_OUTER[1] / SCREEN_OUTER[0])};
            // Its long side lies across the open screen's width.
            inner = new int[] {Math.round(INNER[1] * (float) SCREEN_INNER[1] / SCREEN_INNER[0]), INNER[1]};
        }
        return new int[][] {{outer[0] * scale, outer[1] * scale}, {inner[0] * scale, inner[1] * scale}};
    }

    private DuoPanels() { }
}
