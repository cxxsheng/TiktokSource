package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes42.dex */
public final class SearchMusicAladdinPlayList implements Serializable {

    @SerializedName("media_list")
    public List<MDMediaStruct> mediaList;

    @SerializedName("playlist_info")
    public SongListInfo playListInfo;

    @SerializedName("playlist_search_info")
    public PlayListSearchInfo playListSearchInfo;

    @SerializedName("search_background_configs")
    public List<SearchBackgroundConfig> searchBackgroundConfigs;

    public final List<MDMediaStruct> getMediaList() {
        return this.mediaList;
    }

    public final SongListInfo getPlayListInfo() {
        return this.playListInfo;
    }

    public final PlayListSearchInfo getPlayListSearchInfo() {
        return this.playListSearchInfo;
    }

    public final List<SearchBackgroundConfig> getSearchBackgroundConfigs() {
        return this.searchBackgroundConfigs;
    }

    public final void setMediaList(List<MDMediaStruct> list) {
        this.mediaList = list;
    }

    public final void setPlayListInfo(SongListInfo songListInfo) {
        this.playListInfo = songListInfo;
    }

    public final void setPlayListSearchInfo(PlayListSearchInfo playListSearchInfo) {
        this.playListSearchInfo = playListSearchInfo;
    }

    public final void setSearchBackgroundConfigs(List<SearchBackgroundConfig> list) {
        this.searchBackgroundConfigs = list;
    }
}
