package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes54.dex */
public final class SongInfo {

    @SerializedName("album")
    public String album;

    @SerializedName("artist_names")
    public List<String> artists;

    @SerializedName("cover_urls")
    public List<String> coverUrls;

    @SerializedName("id")
    public String songId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getAlbum() {
        return this.album;
    }

    public final List<String> getArtists() {
        return this.artists;
    }

    public final List<String> getCoverUrls() {
        return this.coverUrls;
    }

    public final String getSongId() {
        return this.songId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAlbum(String str) {
        this.album = str;
    }

    public final void setArtists(List<String> list) {
        this.artists = list;
    }

    public final void setCoverUrls(List<String> list) {
        this.coverUrls = list;
    }

    public final void setSongId(String str) {
        this.songId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
