package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes33.dex */
public final class DiversionMusicianDetailResponse extends BaseResponse {

    @SerializedName("artist_id")
    public String artistId;

    @SerializedName("artist_intro")
    public String artistIntro;

    @SerializedName("artist_name")
    public String artistName;

    @SerializedName("count")
    public int count;

    @SerializedName("guide_content")
    public String guideContent;

    @SerializedName("songs")
    public List<DiversionSongInfo> songs;

    public final String getArtistId() {
        return this.artistId;
    }

    public final String getArtistIntro() {
        return this.artistIntro;
    }

    public final String getArtistName() {
        return this.artistName;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getGuideContent() {
        return this.guideContent;
    }

    public final List<DiversionSongInfo> getSongs() {
        return this.songs;
    }

    public final void setArtistId(String str) {
        this.artistId = str;
    }

    public final void setArtistIntro(String str) {
        this.artistIntro = str;
    }

    public final void setArtistName(String str) {
        this.artistName = str;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setGuideContent(String str) {
        this.guideContent = str;
    }

    public final void setSongs(List<DiversionSongInfo> list) {
        this.songs = list;
    }
}
