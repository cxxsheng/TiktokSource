package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes20.dex */
public class SearchEpisodeDataList extends SearchApiResult {

    @SerializedName("data")
    public List<EpisodeData> episodeDataList;

    @SerializedName("offset")
    public int offset;

    @SerializedName("total")
    public int total;

    public final List<EpisodeData> LJJLJLI() {
        return this.episodeDataList;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final boolean getHasMore() {
        if (this.offset < this.total) {
            return true;
        }
        return false;
    }
}
