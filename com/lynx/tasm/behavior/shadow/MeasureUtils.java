package com.lynx.tasm.behavior.shadow;

/* loaded from: classes32.dex */
public class MeasureUtils {
    public static boolean isUndefined(float f) {
        if (Float.compare(f, 1.0E9f) < 0 && Float.compare(f, -1.0E9f) > 0) {
            return false;
        }
        return true;
    }
}
