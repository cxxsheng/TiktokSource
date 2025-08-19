package com.ss.android.ugc.aweme.miniluna.idl.album;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetAlbumLink {

    @SerializedName("id")
    public String id;

    @SerializedName("name")
    public String name;

    @SerializedName("release_date")
    public long releaseDate;

    @SerializedName("url_cover")
    public UrlInfo urlCover;

    @SerializedName("url_player_bg")
    public UrlInfo urlPlayerBg;

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final long getReleaseDate() {
        return this.releaseDate;
    }

    public final UrlInfo getUrlCover() {
        return this.urlCover;
    }

    public final UrlInfo getUrlPlayerBg() {
        return this.urlPlayerBg;
    }

    public NetAlbumLink() {
        this("", "", new UrlInfo(), new UrlInfo(), 0L);
    }

    public final void setReleaseDate(long j) {
        this.releaseDate = j;
    }

    public final void setUrlCover(UrlInfo urlInfo) {
        this.urlCover = urlInfo;
    }

    public final void setUrlPlayerBg(UrlInfo urlInfo) {
        this.urlPlayerBg = urlInfo;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void update(NetAlbumLink album) {
        Intrinsics.checkNotNullParameter(album, "album");
        this.id = album.id;
        this.name = album.name;
        this.urlCover = album.urlCover;
        this.urlPlayerBg = album.urlPlayerBg;
        this.releaseDate = album.releaseDate;
    }

    public NetAlbumLink(String id, String name, UrlInfo urlInfo, UrlInfo urlInfo2, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.urlCover = urlInfo;
        this.urlPlayerBg = urlInfo2;
        this.releaseDate = j;
    }
}
