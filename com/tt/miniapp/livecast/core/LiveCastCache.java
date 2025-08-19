package com.tt.miniapp.livecast.core;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LiveCastCache {
    public static final LiveCastCache INSTANCE = new LiveCastCache();
    public static final SimpleLruBitmapPool lruCache = new SimpleLruBitmapPool(Runtime.getRuntime().maxMemory() / 8);

    public final void clear() {
        lruCache.clearMemory();
    }

    public final void put(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        lruCache.put(bitmap);
    }

    public final Bitmap get(int i, int i2, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return lruCache.get(i, i2, config);
    }
}
