package com.ss.android.ugc.aweme.miniluna.idl.album;

import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import java.util.List;

/* loaded from: classes42.dex */
public final class AlbumDetailResponse extends LunaBaseResponse {
    public NetAlbum albumInfo;
    public String shareUrl;
    public List<NetTrack> tracks;

    public final NetAlbum getAlbumInfo() {
        return this.albumInfo;
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final List<NetTrack> getTracks() {
        return this.tracks;
    }

    public final void setAlbumInfo(NetAlbum netAlbum) {
        this.albumInfo = netAlbum;
    }

    public final void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public final void setTracks(List<NetTrack> list) {
        this.tracks = list;
    }
}
