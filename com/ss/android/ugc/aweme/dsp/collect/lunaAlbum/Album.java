package com.ss.android.ugc.aweme.dsp.collect.lunaAlbum;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class Album implements Serializable {

    @SerializedName("state")
    public LunaMyAlbumStateStruct albumState;

    @SerializedName("stats")
    public LunaAlbumStatsStruct albumStats;

    @SerializedName("artists")
    public List<LunaArtistLinkStruct> artists;

    @SerializedName("company")
    public String company;

    @SerializedName("url_cover")
    public LunaURLInfoStruct coverUrl;

    @SerializedName("from_feed")
    public Boolean fromFeed;

    @SerializedName("id")
    public Long id;

    @SerializedName("name")
    public String name;

    @SerializedName("pclines")
    public List<String> pcLines;

    @SerializedName("url_player_bg")
    public LunaURLInfoStruct playerBgUrl;

    @SerializedName("release_date")
    public Long releaseDate;

    @SerializedName("count_tracks")
    public int tracksCount;

    public final Album copy(Long l, String str, List<LunaArtistLinkStruct> list, String str2, int i, LunaMyAlbumStateStruct lunaMyAlbumStateStruct, LunaAlbumStatsStruct lunaAlbumStatsStruct, LunaURLInfoStruct lunaURLInfoStruct, LunaURLInfoStruct lunaURLInfoStruct2, Long l2, Boolean bool, List<String> list2) {
        return new Album(l, str, list, str2, i, lunaMyAlbumStateStruct, lunaAlbumStatsStruct, lunaURLInfoStruct, lunaURLInfoStruct2, l2, bool, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Album)) {
            return false;
        }
        Album album = (Album) obj;
        return Intrinsics.areEqual(this.id, album.id) && Intrinsics.areEqual(this.name, album.name) && Intrinsics.areEqual(this.artists, album.artists) && Intrinsics.areEqual(this.company, album.company) && this.tracksCount == album.tracksCount && Intrinsics.areEqual(this.albumState, album.albumState) && Intrinsics.areEqual(this.albumStats, album.albumStats) && Intrinsics.areEqual(this.coverUrl, album.coverUrl) && Intrinsics.areEqual(this.playerBgUrl, album.playerBgUrl) && Intrinsics.areEqual(this.releaseDate, album.releaseDate) && Intrinsics.areEqual(this.fromFeed, album.fromFeed) && Intrinsics.areEqual(this.pcLines, album.pcLines);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<LunaArtistLinkStruct> list = this.artists;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.company;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.tracksCount) * 31;
        LunaMyAlbumStateStruct lunaMyAlbumStateStruct = this.albumState;
        int iHashCode5 = (iHashCode4 + (lunaMyAlbumStateStruct == null ? 0 : lunaMyAlbumStateStruct.hashCode())) * 31;
        LunaAlbumStatsStruct lunaAlbumStatsStruct = this.albumStats;
        int iHashCode6 = (iHashCode5 + (lunaAlbumStatsStruct == null ? 0 : lunaAlbumStatsStruct.hashCode())) * 31;
        LunaURLInfoStruct lunaURLInfoStruct = this.coverUrl;
        int iHashCode7 = (iHashCode6 + (lunaURLInfoStruct == null ? 0 : lunaURLInfoStruct.hashCode())) * 31;
        LunaURLInfoStruct lunaURLInfoStruct2 = this.playerBgUrl;
        int iHashCode8 = (iHashCode7 + (lunaURLInfoStruct2 == null ? 0 : lunaURLInfoStruct2.hashCode())) * 31;
        Long l2 = this.releaseDate;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.fromFeed;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list2 = this.pcLines;
        return iHashCode10 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "Album(id=" + this.id + ", name=" + this.name + ", artists=" + this.artists + ", company=" + this.company + ", tracksCount=" + this.tracksCount + ", albumState=" + this.albumState + ", albumStats=" + this.albumStats + ", coverUrl=" + this.coverUrl + ", playerBgUrl=" + this.playerBgUrl + ", releaseDate=" + this.releaseDate + ", fromFeed=" + this.fromFeed + ", pcLines=" + this.pcLines + ')';
    }

    public final LunaMyAlbumStateStruct getAlbumState() {
        return this.albumState;
    }

    public final LunaAlbumStatsStruct getAlbumStats() {
        return this.albumStats;
    }

    public final List<LunaArtistLinkStruct> getArtists() {
        return this.artists;
    }

    public final String getCompany() {
        return this.company;
    }

    public final LunaURLInfoStruct getCoverUrl() {
        return this.coverUrl;
    }

    public final Boolean getFromFeed() {
        return this.fromFeed;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getPcLines() {
        return this.pcLines;
    }

    public final LunaURLInfoStruct getPlayerBgUrl() {
        return this.playerBgUrl;
    }

    public final Long getReleaseDate() {
        return this.releaseDate;
    }

    public final int getTracksCount() {
        return this.tracksCount;
    }

    public Album() {
        this(null, null, null, null, 0, null, null, null, null, null, null, null);
    }

    public final SongListInfo convertToSongListInfo() {
        String string;
        boolean zAreEqual;
        List<String> listArrayListOf;
        SongListInfo songListInfo = new SongListInfo(null, null, new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.arrayListOf(""), null), 0L, null, 0, null, 0L, 0, false, null, false, false, 1, 2, null, null, null, null, null, null);
        Long l = this.id;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        songListInfo.setId(string);
        songListInfo.setTitle(this.name);
        LunaMyAlbumStateStruct lunaMyAlbumStateStruct = this.albumState;
        if (lunaMyAlbumStateStruct != null) {
            zAreEqual = Intrinsics.areEqual(lunaMyAlbumStateStruct.isCollected(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        songListInfo.setCollected(zAreEqual);
        LunaURLInfoStruct lunaURLInfoStruct = this.coverUrl;
        if (lunaURLInfoStruct == null || (listArrayListOf = lunaURLInfoStruct.getUrls()) == null) {
            listArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("");
        }
        songListInfo.setPicUrl(new PlaylistPicURLStruct(listArrayListOf, null));
        songListInfo.setSongCount(this.tracksCount);
        return songListInfo;
    }

    public final void setAlbumState(LunaMyAlbumStateStruct lunaMyAlbumStateStruct) {
        this.albumState = lunaMyAlbumStateStruct;
    }

    public final void setAlbumStats(LunaAlbumStatsStruct lunaAlbumStatsStruct) {
        this.albumStats = lunaAlbumStatsStruct;
    }

    public final void setArtists(List<LunaArtistLinkStruct> list) {
        this.artists = list;
    }

    public final void setCompany(String str) {
        this.company = str;
    }

    public final void setCoverUrl(LunaURLInfoStruct lunaURLInfoStruct) {
        this.coverUrl = lunaURLInfoStruct;
    }

    public final void setFromFeed(Boolean bool) {
        this.fromFeed = bool;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPcLines(List<String> list) {
        this.pcLines = list;
    }

    public final void setPlayerBgUrl(LunaURLInfoStruct lunaURLInfoStruct) {
        this.playerBgUrl = lunaURLInfoStruct;
    }

    public final void setReleaseDate(Long l) {
        this.releaseDate = l;
    }

    public final void setTracksCount(int i) {
        this.tracksCount = i;
    }

    public Album(Long l, String str, List<LunaArtistLinkStruct> list, String str2, int i, LunaMyAlbumStateStruct lunaMyAlbumStateStruct, LunaAlbumStatsStruct lunaAlbumStatsStruct, LunaURLInfoStruct lunaURLInfoStruct, LunaURLInfoStruct lunaURLInfoStruct2, Long l2, Boolean bool, List<String> list2) {
        this.id = l;
        this.name = str;
        this.artists = list;
        this.company = str2;
        this.tracksCount = i;
        this.albumState = lunaMyAlbumStateStruct;
        this.albumStats = lunaAlbumStatsStruct;
        this.coverUrl = lunaURLInfoStruct;
        this.playerBgUrl = lunaURLInfoStruct2;
        this.releaseDate = l2;
        this.fromFeed = bool;
        this.pcLines = list2;
    }
}
