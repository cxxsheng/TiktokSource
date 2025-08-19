package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class FeedLayer implements Serializable {

    @SerializedName("sections")
    public List<FeedSection> feedSections;

    public final List<FeedSection> getFeedSections() {
        return this.feedSections;
    }

    public final void setFeedSections(List<FeedSection> list) {
        this.feedSections = list;
    }
}
