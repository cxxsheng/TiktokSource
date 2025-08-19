package com.ss.android.ugc.aweme.feed.model.longvideo;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes45.dex */
public final class WatchHistory {

    @SerializedName("episode_id")
    public String episodeId;

    @SerializedName("msec")
    public Integer msec;

    @SerializedName("seq")
    public Integer seq;

    public final Integer LIZ() {
        return this.msec;
    }
}
