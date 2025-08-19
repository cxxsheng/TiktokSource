package com.ss.android.ugc.aweme.ad.feed.monitor;

import X.C938320aPr;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;

/* loaded from: classes21.dex */
public class AdTraceState implements IAdFeedTraceMonitor {
    public static volatile AdTraceState LIZ;

    public static AdTraceState LIZJ() {
        if (LIZ == null) {
            synchronized (AdTraceState.class) {
                if (LIZ == null) {
                    LIZ = new AdTraceState();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IAdFeedTraceMonitor
    public final void LIZIZ(Throwable th) {
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IAdFeedTraceMonitor
    public final void LIZ(FeedItemList feedItemList) {
        C938320aPr.LIZIZ.LIZIZ(feedItemList, 0);
    }
}
