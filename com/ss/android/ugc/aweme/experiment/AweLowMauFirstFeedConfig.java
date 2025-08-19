package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class AweLowMauFirstFeedConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("config")
    public final FeedConfig feedConfig;

    public final boolean getEnable() {
        return this.enable;
    }

    public final FeedConfig getFeedConfig() {
        return this.feedConfig;
    }
}
