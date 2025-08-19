package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes26.dex */
public final class ConfigDataLikeEgg implements Serializable {

    @SerializedName("feed_ad_preload_data")
    public FeedAdPreloadData feedAdPreloadData;

    @SerializedName("loki_components")
    public List<String> lokiComponent;

    @SerializedName("lynx_resource_preload")
    public LynxResourcePreload lynxResourcePreload;

    public final FeedAdPreloadData getFeedAdPreloadData() {
        return this.feedAdPreloadData;
    }

    public final List<String> getLokiComponent() {
        return this.lokiComponent;
    }

    public final LynxResourcePreload getLynxResourcePreload() {
        return this.lynxResourcePreload;
    }

    public final void setFeedAdPreloadData(FeedAdPreloadData feedAdPreloadData) {
        this.feedAdPreloadData = feedAdPreloadData;
    }

    public final void setLokiComponent(List<String> list) {
        this.lokiComponent = list;
    }

    public final void setLynxResourcePreload(LynxResourcePreload lynxResourcePreload) {
        this.lynxResourcePreload = lynxResourcePreload;
    }
}
