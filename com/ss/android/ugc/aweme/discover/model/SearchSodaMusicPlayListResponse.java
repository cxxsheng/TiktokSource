package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchSodaMusicPlayListResponse {

    @SerializedName("playlist_collect")
    public List<SearchMusicAladdinPlayList> playListCollection;

    public final List<SearchMusicAladdinPlayList> LIZ() {
        return this.playListCollection;
    }
}
