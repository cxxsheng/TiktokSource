package com.ss.android.ugc.aweme.aspect.utils;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes23.dex */
public class NoDoubleClickUtils {
    public static final WeakHashMap<View, Long> LIZ = new WeakHashMap<>();

    static {
        new WeakHashMap();
    }

    public static boolean isDoubleClick(View view) {
        return LIZ(view, 1200L);
    }

    public static boolean LIZ(View view, long j) {
        if (view == null) {
            return false;
        }
        WeakHashMap<View, Long> weakHashMap = LIZ;
        Long l = weakHashMap.get(view);
        long jNanoTime = System.nanoTime() / 1000000;
        if (l == null) {
            weakHashMap.put(view, Long.valueOf(jNanoTime));
            return false;
        }
        if (jNanoTime - l.longValue() <= j) {
            return true;
        }
        weakHashMap.put(view, Long.valueOf(jNanoTime));
        return false;
    }
}
