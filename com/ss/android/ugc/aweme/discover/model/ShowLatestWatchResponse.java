package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class ShowLatestWatchResponse implements Serializable {

    @SerializedName("data")
    public Data data;

    public static final class Data implements Serializable {

        @SerializedName("episode")
        public Episode episode;

        public final Episode getEpisode() {
            return this.episode;
        }

        public final void setEpisode(Episode episode) {
            this.episode = episode;
        }
    }

    public final Data getData() {
        return this.data;
    }

    public final void setData(Data data) {
        this.data = data;
    }
}
