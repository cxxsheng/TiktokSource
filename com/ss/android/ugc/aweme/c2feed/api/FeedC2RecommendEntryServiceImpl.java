package com.ss.android.ugc.aweme.c2feed.api;

import com.ss.android.ugc.aweme.feed.c2service.IFeedC2RecommendEntryService;

/* loaded from: classes12.dex */
public final class FeedC2RecommendEntryServiceImpl implements IFeedC2RecommendEntryService {
    public static volatile FeedC2RecommendEntryServiceImpl LIZIZ;
    public boolean LIZ = true;

    public static FeedC2RecommendEntryServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (FeedC2RecommendEntryServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedC2RecommendEntryServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.c2service.IFeedC2RecommendEntryService
    public final boolean LIZIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.c2service.IFeedC2RecommendEntryService
    public final void LIZ(boolean z) {
        this.LIZ = z;
    }
}
