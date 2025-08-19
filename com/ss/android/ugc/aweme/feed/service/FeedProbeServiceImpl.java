package com.ss.android.ugc.aweme.feed.service;

/* loaded from: classes12.dex */
public final class FeedProbeServiceImpl implements IFeedProbeService {
    public static volatile FeedProbeServiceImpl LIZ;

    public static FeedProbeServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FeedProbeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedProbeServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
