package com.ss.android.ugc.aweme.feedliveshare.api.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;

/* loaded from: classes28.dex */
public final class FeedShareEmptyAweme extends Aweme {
    public final int showType;

    public final int getShowType() {
        return this.showType;
    }

    public FeedShareEmptyAweme() {
        this(0);
    }

    public final String getDefaultText() {
        return FeedLiveShareServiceImpl.LJIIL().LIZ().LIZLLL(this.showType);
    }

    public FeedShareEmptyAweme(int i) {
        this.showType = i;
    }
}
