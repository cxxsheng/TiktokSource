package com.ss.android.ugc.aweme.teen.base.utils;

/* loaded from: classes10.dex */
public class FloatUtils {
    public static boolean floatsEqual(float f, float f2) {
        if (!Float.isNaN(f) && !Float.isNaN(f2)) {
            if (Math.abs(f2 - f) < 1.0E-5f) {
                return true;
            }
            return false;
        }
        if (Float.isNaN(f) && Float.isNaN(f2)) {
            return true;
        }
        return false;
    }
}
