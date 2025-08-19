package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class FeedConfig {

    @SerializedName("awe_low_mau_feed_count")
    public final Integer feedCount;

    @SerializedName("awe_low_mau_feed_no_pack")
    public final String noPack;

    @SerializedName("awe_low_mau_feed_pull_type")
    public final Integer pullType;

    public final Integer getFeedCount() {
        return this.feedCount;
    }

    public final String getNoPack() {
        return this.noPack;
    }

    public final Integer getPullType() {
        return this.pullType;
    }
}
