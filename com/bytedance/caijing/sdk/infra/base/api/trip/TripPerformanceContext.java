package com.bytedance.caijing.sdk.infra.base.api.trip;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TripPerformanceContext implements IProcess {
    public long cacheTime;
    public boolean shouldReleaseAfterCacheExpiry;
    public final String tripProcessId;

    public final long getCacheTime() {
        return this.cacheTime;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.trip.IProcess
    public String getProcessId() {
        return this.tripProcessId;
    }

    public final boolean getShouldReleaseAfterCacheExpiry() {
        return this.shouldReleaseAfterCacheExpiry;
    }

    public final String getTripProcessId() {
        return this.tripProcessId;
    }

    public TripPerformanceContext() {
        this(UUID.randomUUID().toString());
    }

    public final void setCacheTime(long j) {
        this.cacheTime = j;
    }

    public final void setShouldReleaseAfterCacheExpiry(boolean z) {
        this.shouldReleaseAfterCacheExpiry = z;
    }

    public TripPerformanceContext(String tripProcessId) {
        Intrinsics.checkNotNullParameter(tripProcessId, "tripProcessId");
        this.tripProcessId = tripProcessId;
        this.cacheTime = 60000L;
        this.shouldReleaseAfterCacheExpiry = true;
    }
}
