package com.ss.android.ugc.aweme.feedliveshare.screen.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;

/* loaded from: classes2.dex */
public final class ActivityFeedItemList extends FeedItemList {

    @SerializedName("event")
    public final List<TogetherFeedEvent> event;

    public final List<TogetherFeedEvent> getEvent() {
        return this.event;
    }
}
