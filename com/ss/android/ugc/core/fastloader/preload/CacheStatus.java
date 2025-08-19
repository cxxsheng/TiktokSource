package com.ss.android.ugc.core.fastloader.preload;

/* loaded from: classes36.dex */
public enum CacheStatus {
    NO_CACHE(0),
    WAIT_REQUEST_END(1),
    AVAILABLE_MEMORY_CACHE(2),
    AVAILABLE_DISK_CACHE(3);

    public final int status;

    public final int getStatus() {
        return this.status;
    }

    CacheStatus(int i) {
        this.status = i;
    }
}
