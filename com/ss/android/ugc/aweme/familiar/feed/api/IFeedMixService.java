package com.ss.android.ugc.aweme.familiar.feed.api;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes28.dex */
public interface IFeedMixService {
    int getMixGroupStructOffset(String str, Aweme aweme);

    Aweme handleInfiniteMixData(Fragment fragment, String str, Aweme aweme, boolean z);

    boolean isFeedMixAggregatedEnabled(Aweme aweme, String str);

    boolean isSpeedContinuationEnabled(String str, Aweme aweme);
}
