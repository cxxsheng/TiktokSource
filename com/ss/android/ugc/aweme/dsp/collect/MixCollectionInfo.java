package com.ss.android.ugc.aweme.dsp.collect;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.collect.lunaAlbum.Album;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MixCollectionInfo implements Serializable {

    @SerializedName("album")
    public Album album;

    @SerializedName("item_type")
    public String itemType;

    @SerializedName("playlist_info")
    public SongListInfo playlist;

    public final MixCollectionInfo copy(String str, Album album, SongListInfo songListInfo) {
        return new MixCollectionInfo(str, album, songListInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MixCollectionInfo)) {
            return false;
        }
        MixCollectionInfo mixCollectionInfo = (MixCollectionInfo) obj;
        return Intrinsics.areEqual(this.itemType, mixCollectionInfo.itemType) && Intrinsics.areEqual(this.album, mixCollectionInfo.album) && Intrinsics.areEqual(this.playlist, mixCollectionInfo.playlist);
    }

    public int hashCode() {
        String str = this.itemType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Album album = this.album;
        int iHashCode2 = (iHashCode + (album == null ? 0 : album.hashCode())) * 31;
        SongListInfo songListInfo = this.playlist;
        return iHashCode2 + (songListInfo != null ? songListInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixCollectionInfo(itemType=");
        sb.append(this.itemType);
        sb.append(", album=");
        sb.append(this.album);
        sb.append(", playlist=");
        sb.append(this.playlist);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Album getAlbum() {
        return this.album;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final SongListInfo getPlaylist() {
        return this.playlist;
    }

    public MixCollectionInfo() {
        this(null, null, null);
    }

    public final SongListInfo getRealPlayListInfo() {
        String str = this.itemType;
        if (Intrinsics.areEqual(str, "album")) {
            Album album = this.album;
            if (album != null) {
                return album.convertToSongListInfo();
            }
            return null;
        }
        if (Intrinsics.areEqual(str, "playlist")) {
            return this.playlist;
        }
        return this.playlist;
    }

    public final void setAlbum(Album album) {
        this.album = album;
    }

    public final void setItemType(String str) {
        this.itemType = str;
    }

    public final void setPlaylist(SongListInfo songListInfo) {
        this.playlist = songListInfo;
    }

    public MixCollectionInfo(String str, Album album, SongListInfo songListInfo) {
        this.itemType = str;
        this.album = album;
        this.playlist = songListInfo;
    }
}
