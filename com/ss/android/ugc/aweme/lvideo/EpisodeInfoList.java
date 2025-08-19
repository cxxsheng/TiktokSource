package com.ss.android.ugc.aweme.lvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.List;

/* loaded from: classes14.dex */
public final class EpisodeInfoList extends PageResponse {

    @SerializedName("episode_list")
    public List<EpisodeInfoStructNew> episodeList;

    public final List<EpisodeInfoStructNew> getEpisodeList() {
        return this.episodeList;
    }

    public final void setEpisodeList(List<EpisodeInfoStructNew> list) {
        this.episodeList = list;
    }
}
