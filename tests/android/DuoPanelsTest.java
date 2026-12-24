// SPDX-License-Identifier: GPL-3.0-or-later
package dev.idroid.panel;

import java.util.Arrays;

public class DuoPanelsTest {
    static void expect(boolean fill, int scale, int[] outer, int[] inner) {
        int[][] p = DuoPanels.of(fill, scale);
        if (!Arrays.equals(p[0], outer) || !Arrays.equals(p[1], inner))
            throw new AssertionError(Arrays.deepToString(p));
    }
    static double filled(int w, int h, int sw, int sh) {
        double k = Math.min((double) sw / w, (double) sh / h);
        return w * k * h * k / ((double) sw * sh);
    }
    public static void main(String[] args) {
        expect(false, 3, new int[] {1398, 2034}, new int[] {2007, 2853});  // the Duo's own
        expect(false, 2, new int[] {932, 1356}, new int[] {1338, 1902});
        expect(true, 2, new int[] {932, 2138}, new int[] {2098, 1902});
        for (int scale = 2; scale <= 3; scale++) {
            int[][] p = DuoPanels.of(true, scale);
            // Both screens filled to within a percent, the inner panel on its side.
            if (filled(p[0][0], p[0][1], 1140, 2616) < .99 || filled(p[1][1], p[1][0], 2248, 2480) < .99)
                throw new AssertionError();
        }
        System.out.println("DuoPanels: ok");
    }
}
