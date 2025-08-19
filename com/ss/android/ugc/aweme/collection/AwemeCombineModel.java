package com.ss.android.ugc.aweme.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;

/* loaded from: classes.dex */
public final class AwemeCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public FeedItemList feedList;

    public final FeedItemList getFeedList() {
        return this.feedList;
    }

    public final void setFeedList(FeedItemList feedItemList) {
        this.feedList = feedItemList;
    }

    public AwemeCombineModel(FeedItemList feedItemList) {
        this.feedList = feedItemList;
    }
}
