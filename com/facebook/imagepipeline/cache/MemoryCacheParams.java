package com.facebook.imagepipeline.cache;

import X.AbstractC1890700zBx;

/* loaded from: classes32.dex */
public class MemoryCacheParams {
    public int mCacheType;
    public AbstractC1890700zBx mImageDynamicCacheStrategy;
    public final boolean mMemoryCacheOpt;
    public final boolean mOptReuseMemoryCache;
    public final int maxCacheEntries;
    public final int maxCacheEntrySize;
    public int maxCacheSize;
    public final int maxEvictionQueueEntries;
    public final int maxEvictionQueueSize;
    public final int maxOptEntrySize;

    public int getMaxCacheSize() {
        if (this.mImageDynamicCacheStrategy == null) {
            this.mImageDynamicCacheStrategy = AbstractC1890700zBx.getStrategy();
        }
        if (this.mImageDynamicCacheStrategy != null) {
            int i = this.mCacheType;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return this.maxCacheSize;
                            }
                            return AbstractC1890700zBx.getStrategy().AdjustPrefetchBitmapMemoryCacheSize(this.maxCacheSize);
                        }
                        return AbstractC1890700zBx.getStrategy().AdjustBigBitmapMemoryCacheSize(this.maxCacheSize);
                    }
                    return AbstractC1890700zBx.getStrategy().AdjustAnimBitmapMemoryCacheSize(this.maxCacheSize);
                }
                return AbstractC1890700zBx.getStrategy().AdjustNormalBitmapMemoryCacheSize(this.maxCacheSize);
            }
            return AbstractC1890700zBx.getStrategy().AdjustEncodeMemoryCacheSize(this.maxCacheSize);
        }
        return this.maxCacheSize;
    }

    public MemoryCacheParams(int i, int i2, int i3, int i4, int i5) {
        this(0, i, i2, i3, i4, i5, false, 0, false);
    }

    public MemoryCacheParams(int i, int i2, int i3, int i4, int i5, boolean z, int i6) {
        this(0, i, i2, i3, i4, i5, z, i6, false);
    }

    public MemoryCacheParams(int i, int i2, int i3, int i4, int i5, boolean z, int i6, boolean z2) {
        this(0, i, i2, i3, i4, i5, z, i6, z2);
    }

    public MemoryCacheParams(int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, boolean z2) {
        this.mCacheType = i;
        this.maxCacheSize = i2;
        this.maxCacheEntries = i3;
        this.maxEvictionQueueSize = i4;
        this.maxEvictionQueueEntries = i5;
        this.maxCacheEntrySize = i6;
        this.mMemoryCacheOpt = z;
        this.maxOptEntrySize = i7;
        this.mOptReuseMemoryCache = z2;
    }
}
