package com.bytedance.android.shopping.feed.model;

import com.bytedance.android.shopping.data.api.AddCartListener;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class InflowFeedPageParams implements Serializable {
    public final AddCartListener addCartListener;
    public final boolean isFromGuessULike;
    public final Long tag;
    public final String transitionTrackerData;

    public final AddCartListener getAddCartListener() {
        return this.addCartListener;
    }

    public final Long getTag() {
        return this.tag;
    }

    public final String getTransitionTrackerData() {
        return this.transitionTrackerData;
    }

    public final boolean isFromGuessULike() {
        return this.isFromGuessULike;
    }

    public InflowFeedPageParams() {
        this(null, false, null, null);
    }

    public InflowFeedPageParams(Long l, boolean z, AddCartListener addCartListener, String str) {
        this.tag = l;
        this.isFromGuessULike = z;
        this.addCartListener = addCartListener;
        this.transitionTrackerData = str;
    }
}
