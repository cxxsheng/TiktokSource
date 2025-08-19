package com.ss.android.ugc.aweme.feedliveshare.operators;

import com.ss.android.ugc.aweme.feedliveshare.api.FeedLiveShareConstants$FeedShareRequestActionType;

/* loaded from: classes36.dex */
public final class FeedShareExtRequestParams {
    public final Object ext;
    public int queryType;

    public final Object getExt() {
        return this.ext;
    }

    public final int getQueryType() {
        return this.queryType;
    }

    public FeedShareExtRequestParams() {
        this(FeedLiveShareConstants$FeedShareRequestActionType.INSERT.getValue(), null);
    }

    public final void setQueryType(int i) {
        this.queryType = i;
    }

    public FeedShareExtRequestParams(int i, Object obj) {
        this.queryType = i;
        this.ext = obj;
    }
}
