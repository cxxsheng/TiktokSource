package com.bytedance.ies.bullet.service.base;

/* loaded from: classes50.dex */
public final class PreloadMemoryCacheConfig {
    public static final PreloadMemoryCacheConfig INSTANCE = new PreloadMemoryCacheConfig();
    public static int maxSize = 4194304;

    public final int getMaxSize() {
        return maxSize;
    }

    public final void setMaxSize(int i) {
        maxSize = i;
    }
}
