package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes42.dex */
public final class PlayListSearchInfo implements Serializable {

    @SerializedName("playlist_collect_count")
    public Integer playListCollectCount = 0;

    @SerializedName("playlist_music_count")
    public String playListMusicCount = "";

    @SerializedName("playlist_page_schema")
    public String playListPageSchema = "";

    @SerializedName("playlist_title")
    public String playListTitle = "";

    @SerializedName("playlist_button_color")
    public String playListButtonColor = "";

    @SerializedName("playlist_id")
    public String playListId = "";

    @SerializedName("playlist_cover_url")
    public String playListCoverUrl = "";

    @SerializedName("playlist_author_name")
    public String playListAuthorName = "";

    public final String getPlayListAuthorName() {
        return this.playListAuthorName;
    }

    public final String getPlayListButtonColor() {
        return this.playListButtonColor;
    }

    public final Integer getPlayListCollectCount() {
        return this.playListCollectCount;
    }

    public final String getPlayListCoverUrl() {
        return this.playListCoverUrl;
    }

    public final String getPlayListId() {
        return this.playListId;
    }

    public final String getPlayListMusicCount() {
        return this.playListMusicCount;
    }

    public final String getPlayListPageSchema() {
        return this.playListPageSchema;
    }

    public final String getPlayListTitle() {
        return this.playListTitle;
    }

    public final void setPlayListAuthorName(String str) {
        this.playListAuthorName = str;
    }

    public final void setPlayListButtonColor(String str) {
        this.playListButtonColor = str;
    }

    public final void setPlayListCollectCount(Integer num) {
        this.playListCollectCount = num;
    }

    public final void setPlayListCoverUrl(String str) {
        this.playListCoverUrl = str;
    }

    public final void setPlayListId(String str) {
        this.playListId = str;
    }

    public final void setPlayListMusicCount(String str) {
        this.playListMusicCount = str;
    }

    public final void setPlayListPageSchema(String str) {
        this.playListPageSchema = str;
    }

    public final void setPlayListTitle(String str) {
        this.playListTitle = str;
    }
}
