package com.googlecode.mp4parser.h264;

import java.nio.ShortBuffer;

/* loaded from: classes41.dex */
public class Debug {
    public static void print(int i) {
    }

    public static void print(String str) {
    }

    public static void println(String str) {
    }

    public static void trace(String str, Object... objArr) {
    }

    public static void print(short[] sArr) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = 0;
            do {
                System.out.printf("%3d, ", Short.valueOf(sArr[i]));
                i++;
                i3++;
            } while (i3 < 8);
            System.out.println();
        }
    }

    public static final void print8x8(short[] sArr) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = 0;
            do {
                System.out.printf("%3d, ", Short.valueOf(sArr[i]));
                i++;
                i3++;
            } while (i3 < 8);
            System.out.println();
        }
    }

    public static final void print8x8(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = 0;
            do {
                System.out.printf("%3d, ", Integer.valueOf(iArr[i]));
                i++;
                i3++;
            } while (i3 < 8);
            System.out.println();
        }
    }

    public static final void print8x8(ShortBuffer shortBuffer) {
        for (int i = 0; i < 8; i++) {
            int i2 = 0;
            do {
                System.out.printf("%3d, ", Short.valueOf(shortBuffer.get()));
                i2++;
            } while (i2 < 8);
            System.out.println();
        }
    }
}
