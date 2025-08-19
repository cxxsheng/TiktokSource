package com.ss.android.ugc.aweme.infini.utils;

/* loaded from: classes11.dex */
public final class RatioUtils {
    public static final RatioUtils INSTANCE = new RatioUtils();

    public final boolean is9to16(float f) {
        if (Math.abs(0.5625f - f) <= 0.001f) {
            return true;
        }
        return false;
    }

    public final boolean is9to16(int i, int i2) {
        return is9to16(i / i2);
    }
}
