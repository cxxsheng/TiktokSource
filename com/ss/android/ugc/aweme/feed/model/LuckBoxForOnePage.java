package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.mannor_data.utils.JsonToStringAdapter;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class LuckBoxForOnePage implements Serializable {

    @SerializedName("feed_ad_preload_data")
    public FeedAdPreloadData feedAdPreloadData;

    @SerializedName("host_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String hostData;

    @SerializedName("loki_scene")
    public String lokiScene;

    public final FeedAdPreloadData getFeedAdPreloadData() {
        return this.feedAdPreloadData;
    }

    public final String getHostData() {
        return this.hostData;
    }

    public final String getLokiScene() {
        return this.lokiScene;
    }

    public final void setFeedAdPreloadData(FeedAdPreloadData feedAdPreloadData) {
        this.feedAdPreloadData = feedAdPreloadData;
    }

    public final void setHostData(String str) {
        this.hostData = str;
    }

    public final void setLokiScene(String str) {
        this.lokiScene = str;
    }
}
