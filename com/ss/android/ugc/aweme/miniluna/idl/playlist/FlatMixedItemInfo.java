package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbum;

/* loaded from: classes42.dex */
public final class FlatMixedItemInfo {

    @SerializedName("album")
    public NetAlbum album;

    @SerializedName("item_type")
    public String itemType;

    @SerializedName("playlist")
    public NetPlaylist playlist;

    public final NetAlbum getAlbum() {
        return this.album;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final NetPlaylist getPlaylist() {
        return this.playlist;
    }

    public final void setAlbum(NetAlbum netAlbum) {
        this.album = netAlbum;
    }

    public final void setItemType(String str) {
        this.itemType = str;
    }

    public final void setPlaylist(NetPlaylist netPlaylist) {
        this.playlist = netPlaylist;
    }
}
