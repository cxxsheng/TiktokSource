package com.ss.android.ugc.aweme.util;

import androidx.core.view.ViewCompat;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class ColorUtil {
    static {
        new ColorUtil();
    }

    @JvmStatic
    public static final int getColorWithAlpha(float f, int i) {
        return (RangesKt___RangesKt.coerceAtMost(255, RangesKt___RangesKt.coerceAtLeast(0, (int) (f * 255))) << 24) + (i & ViewCompat.MEASURED_SIZE_MASK);
    }
}
