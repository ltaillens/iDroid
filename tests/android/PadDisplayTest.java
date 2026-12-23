// SPDX-License-Identifier: GPL-3.0-or-later
package dev.idroid.panel;

public class PadDisplayTest {
    private static void expect(String want, int choice, int s, int l) {
        String got = PadDisplay.mode(choice, s, l);
        if (!java.util.Objects.equals(want, got)) throw new AssertionError(choice + " " + s + "x" + l + ": " + got);
    }

    public static void main(String[] args) {
        // Oppo Find N6, unfolded.
        expect("1488x1640", 744, 2248, 2480);
        expect("1640x1808", 820, 2248, 2480);
        expect("2248x2480", PadDisplay.NATIVE, 2248, 2480);
        expect(null, PadDisplay.STOCK, 2248, 2480);
        // Folded, and unknown displays, keep the firmware's panel.
        for (int choice : PadDisplay.CHOICES) {
            expect(null, choice, 1140, 2616);
            expect(null, choice, 0, 0);
        }
        // Too few pixels for an iPad's width at 2x.
        expect(null, PadDisplay.NATIVE, 1080, 1200);
        expect(null, 123, 2248, 2480);
        // ikernel takes at most 4096 a side, and an even point is a multiple of 4 pixels.
        for (int s = 1200; s < 4200; s += 7) for (int l = s; l < s * 1.7; l += 13)
            for (int choice : PadDisplay.CHOICES) {
                String mode = PadDisplay.mode(choice, s, l);
                if (mode == null) continue;
                String[] wh = mode.split("x");
                int w = Integer.parseInt(wh[0]), h = Integer.parseInt(wh[1]);
                if (w % 4 != 0 || h % 4 != 0 || w > 4096 || h > 4096 || h < w) throw new AssertionError(mode);
            }
        System.out.println("PadDisplay: ok");
    }
}
