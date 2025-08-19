package com.bytedance.common.jato.shrinker;

import android.os.Build;

/* loaded from: classes49.dex */
public class Shrinker {
    public static Shrinker sInstance;

    public int shrinkWebviewNative() {
        return ShrinkerNativeHolder.shrinkWebviewNative();
    }

    public int doShrink() {
        return doShrink(512, 2048);
    }

    public static synchronized Shrinker getInstance() {
        if (sInstance == null) {
            sInstance = new Shrinker();
        }
        return sInstance;
    }

    public int doShrink(int i) {
        return doShrink(i, 2048);
    }

    public int doShrinkRegion(int i) {
        if (Build.VERSION.SDK_INT >= 26 && ShrinkerNativeHolder.ensureInited()) {
            return ShrinkerNativeHolder.shrinkRegionNative(i);
        }
        return 0;
    }

    public int doShrink(int i, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 23 && i3 <= 29 && ShrinkerNativeHolder.ensureInited()) {
            ShrinkerNativeHolder.shrinkMallocNative(2, 16);
        }
        if (ShrinkerNativeHolder.ensureInited()) {
            if (i3 < 26) {
                return ShrinkerNativeHolder.shrinkHeapNative(i);
            }
            return ShrinkerNativeHolder.shrinkRegionNative(i2);
        }
        return -1;
    }
}
