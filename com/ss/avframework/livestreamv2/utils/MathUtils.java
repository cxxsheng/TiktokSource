package com.ss.avframework.livestreamv2.utils;

/* loaded from: classes8.dex */
public class MathUtils {
    public static boolean equals(double d, double d2) {
        if (Double.doubleToLongBits(d) == Double.doubleToLongBits(d2)) {
            return true;
        }
        return false;
    }

    public static boolean equals(float f, float f2) {
        if (Math.abs(f - f2) < 1.0E-6d) {
            return true;
        }
        return false;
    }
}
