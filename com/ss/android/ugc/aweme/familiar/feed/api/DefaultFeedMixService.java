package com.ss.android.ugc.aweme.familiar.feed.api;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes18.dex */
public final class DefaultFeedMixService implements IFeedMixService {
    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedMixService
    public int getMixGroupStructOffset(String str, Aweme aweme) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedMixService
    public Aweme handleInfiniteMixData(Fragment fragment, String str, Aweme aweme, boolean z) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedMixService
    public boolean isFeedMixAggregatedEnabled(Aweme aweme, String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedMixService
    public boolean isSpeedContinuationEnabled(String str, Aweme aweme) {
        return false;
    }
}
