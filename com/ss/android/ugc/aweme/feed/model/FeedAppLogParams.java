package com.ss.android.ugc.aweme.feed.model;

import java.util.List;

/* loaded from: classes36.dex */
public class FeedAppLogParams {
    public int mCurrentFeedAdResponseCount;
    public int mCurrentFeedResponseCount;
    public FeedItemList mData;
    public List<Aweme> mItems;
    public FeedItemList mLastFeedItemList;

    public final int LIZ() {
        return this.mCurrentFeedAdResponseCount;
    }

    public final int LIZIZ() {
        return this.mCurrentFeedResponseCount;
    }

    public final FeedItemList LIZJ() {
        return this.mLastFeedItemList;
    }

    public final List<Aweme> LIZLLL() {
        return this.mItems;
    }

    public FeedAppLogParams(FeedItemList feedItemList, FeedItemList feedItemList2, List<Aweme> list) {
        this.mData = feedItemList;
        this.mLastFeedItemList = feedItemList2;
        this.mItems = list;
    }

    public FeedAppLogParams(FeedItemList feedItemList, FeedItemList feedItemList2, List<Aweme> list, int i, int i2) {
        this.mData = feedItemList;
        this.mLastFeedItemList = feedItemList2;
        this.mItems = list;
        this.mCurrentFeedResponseCount = i;
        this.mCurrentFeedAdResponseCount = i2;
    }
}
