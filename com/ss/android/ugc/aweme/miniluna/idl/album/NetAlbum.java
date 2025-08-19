package com.ss.android.ugc.aweme.miniluna.idl.album;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.base.DigitalAssetInfo;
import com.ss.android.ugc.aweme.miniluna.idl.base.NetColour;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetAlbum {

    @SerializedName("count_tracks")
    public int countTracks;

    @SerializedName("cover_gradient_effect_color")
    public List<NetColour> coverGradientEffectColor;

    @SerializedName("digital_album_info")
    public DigitalAssetInfo digitalAlbumInfo;

    @SerializedName("explicit")
    public boolean explicit;

    @SerializedName("from_feed")
    public Boolean fromFeed;

    @SerializedName("pclines")
    public List<String> pclines;

    @SerializedName("relation_media")
    public String relationMedia;

    @SerializedName("release_date")
    public long releaseDate;

    @SerializedName("state")
    public NetMyAlbumState state;

    @SerializedName("id")
    public String id = "";

    @SerializedName("name")
    public String name = "";

    @SerializedName("artists")
    public ArrayList<NetArtistLink> artists = new ArrayList<>();

    @SerializedName("company")
    public String company = "";

    @SerializedName("stats")
    public NetAlbumStats stats = new NetAlbumStats();

    @SerializedName("url_cover")
    public UrlInfo urlCover = new UrlInfo();

    @SerializedName("url_player_bg")
    public UrlInfo urlPlayerBg = new UrlInfo();

    @SerializedName("intro")
    public String intro = "";

    @SerializedName("status")
    public Integer status = 0;

    public final ArrayList<NetArtistLink> getArtists() {
        return this.artists;
    }

    public final String getCompany() {
        return this.company;
    }

    public final int getCountTracks() {
        return this.countTracks;
    }

    public final List<NetColour> getCoverGradientEffectColor() {
        return this.coverGradientEffectColor;
    }

    public final DigitalAssetInfo getDigitalAlbumInfo() {
        return this.digitalAlbumInfo;
    }

    public final boolean getExplicit() {
        return this.explicit;
    }

    public final Boolean getFromFeed() {
        return this.fromFeed;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIntro() {
        return this.intro;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getPclines() {
        return this.pclines;
    }

    public final String getRelationMedia() {
        return this.relationMedia;
    }

    public final long getReleaseDate() {
        return this.releaseDate;
    }

    public final NetMyAlbumState getState() {
        return this.state;
    }

    public final NetAlbumStats getStats() {
        return this.stats;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final UrlInfo getUrlCover() {
        return this.urlCover;
    }

    public final UrlInfo getUrlPlayerBg() {
        return this.urlPlayerBg;
    }

    public final void setCountTracks(int i) {
        this.countTracks = i;
    }

    public final void setCoverGradientEffectColor(List<NetColour> list) {
        this.coverGradientEffectColor = list;
    }

    public final void setDigitalAlbumInfo(DigitalAssetInfo digitalAssetInfo) {
        this.digitalAlbumInfo = digitalAssetInfo;
    }

    public final void setExplicit(boolean z) {
        this.explicit = z;
    }

    public final void setFromFeed(Boolean bool) {
        this.fromFeed = bool;
    }

    public final void setPclines(List<String> list) {
        this.pclines = list;
    }

    public final void setRelationMedia(String str) {
        this.relationMedia = str;
    }

    public final void setReleaseDate(long j) {
        this.releaseDate = j;
    }

    public final void setState(NetMyAlbumState netMyAlbumState) {
        this.state = netMyAlbumState;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setArtists(ArrayList<NetArtistLink> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.artists = arrayList;
    }

    public final void setCompany(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.company = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setIntro(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.intro = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setStats(NetAlbumStats netAlbumStats) {
        Intrinsics.checkNotNullParameter(netAlbumStats, "<set-?>");
        this.stats = netAlbumStats;
    }

    public final void setUrlCover(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.urlCover = urlInfo;
    }

    public final void setUrlPlayerBg(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.urlPlayerBg = urlInfo;
    }

    public final String getAllArtistName(String separate) {
        Intrinsics.checkNotNullParameter(separate, "separate");
        if (this.artists.isEmpty()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<NetArtistLink> it = this.artists.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            NetArtistLink next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            NetArtistLink netArtistLink = next;
            if (stringBuffer.length() > 0) {
                stringBuffer.append(separate);
            }
            Intrinsics.checkNotNullParameter(netArtistLink, "<this>");
            stringBuffer.append(netArtistLink.getName());
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
