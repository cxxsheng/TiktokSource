package com.ss.android.ugc.aweme.c2recommend.service;

import Y.ACallableS1S1100000_4;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.api.IC2FeedPreloadCacheService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class C2FeedPreloadCacheService implements IC2FeedPreloadCacheService {
    public static volatile C2FeedPreloadCacheService LIZIZ;
    public volatile boolean LIZ;

    public static C2FeedPreloadCacheService LIZ() {
        if (LIZIZ == null) {
            synchronized (C2FeedPreloadCacheService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2FeedPreloadCacheService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IC2FeedPreloadCacheService
    public final void preload(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        Task.callInBackground(new ACallableS1S1100000_4(this, eventType, 2));
    }
}
