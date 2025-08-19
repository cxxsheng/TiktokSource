package com.lynx.tasm.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;

/* loaded from: classes14.dex */
public class FloatUtils {
    public static boolean isContainOnlyZero(float[] fArr) {
        if (fArr != null) {
            for (float f : fArr) {
                if (f != 0.0f) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static float getValue(String str) {
        if (str == null) {
            return Float.NaN;
        }
        String strTrim = str.trim();
        if (strTrim.endsWith("%")) {
            if (strTrim.length() < 2) {
                return Float.NaN;
            }
            try {
                return Float.parseFloat(strTrim.substring(0, strTrim.length() - 1)) / 100.0f;
            } catch (Exception unused) {
                return Float.NaN;
            }
        }
        try {
            return Float.parseFloat(strTrim);
        } catch (Exception unused2) {
            return Float.NaN;
        }
    }

    public static float sanitizeFloatPropertyValue(float f) {
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            return f;
        }
        if (f < -3.4028235E38f || f == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f > Float.MAX_VALUE || f == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid float property value: ");
        sb.append(f);
        LLog.w("lynx", StringBuilderCache.release(sb));
        return 0.0f;
    }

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
