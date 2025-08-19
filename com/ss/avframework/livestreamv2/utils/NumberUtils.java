package com.ss.avframework.livestreamv2.utils;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public final class NumberUtils {
    public static final double setPrecision(double d, int i) {
        if (i >= 0 && 10 >= i) {
            return Math.rint(d * ((int) r4)) / ((float) Math.pow(10.0f, i));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("point ");
        sb.append(i);
        sb.append(" is not supported");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
