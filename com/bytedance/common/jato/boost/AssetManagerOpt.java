package com.bytedance.common.jato.boost;

import android.os.Build;

/* loaded from: classes49.dex */
public class AssetManagerOpt {
    public static native void nativeCacheReference();

    public static native void nativeCacheStringPool();

    public static void cacheReference() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && i <= 30) {
            nativeCacheReference();
        }
    }

    public static void cacheStringPool() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && i <= 34) {
            nativeCacheStringPool();
        }
    }
}
