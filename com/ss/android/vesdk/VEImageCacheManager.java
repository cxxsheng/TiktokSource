package com.ss.android.vesdk;

import X.C0SDV;
import com.ss.android.ttve.nativePort.TEImageCacheManagerInterface;

/* loaded from: classes10.dex */
public final class VEImageCacheManager {
    public final TEImageCacheManagerInterface LIZ;

    public enum VEImageCacheType {
        NoCache,
        GPUCache,
        CPUCache,
        DiskCache
    }

    public final synchronized long LIZ() {
        return this.LIZ.getNativeHandle();
    }

    public final synchronized void LIZIZ(C0SDV[] c0sdvArr) {
        this.LIZ.replacePathList(c0sdvArr);
    }

    public VEImageCacheManager(String str, int i, int i2, VEImageCacheType vEImageCacheType, VEImageCacheType vEImageCacheType2) {
        this.LIZ = TEImageCacheManagerInterface.createImageCacheManager(str, true, false, i, i2, vEImageCacheType.ordinal(), vEImageCacheType2.ordinal());
    }
}
