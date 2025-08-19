package com.bytedance.ies.tools.prefetch;

import com.bytedance.ies.tools.prefetch.PrefetchProcess;

/* loaded from: classes.dex */
public interface IMonitor {
    void onConfigLoaded(boolean z, String str);

    void onDataFetched(PrefetchRequest prefetchRequest, long j, boolean z, PrefetchProcess.HitState hitState);
}
