package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedTryPreRenderParam extends FeedPlayBaseParam {
    public final Aweme nextAweme;
    public final IFeedViewHolder nextHolder;

    public final Aweme LIZJ() {
        return this.nextAweme;
    }

    public final IFeedViewHolder LIZLLL() {
        return this.nextHolder;
    }

    public FeedTryPreRenderParam(IFeedViewHolder nextHolder, Aweme nextAweme, String str) {
        Intrinsics.checkNotNullParameter(nextAweme, "nextAweme");
        Intrinsics.checkNotNullParameter(nextHolder, "nextHolder");
        this.nextAweme = nextAweme;
        this.nextHolder = nextHolder;
        LIZIZ(str);
    }
}
