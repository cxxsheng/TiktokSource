package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2195151Aow;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbumLink;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.base.DigitalAssetInfo;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetTrack {

    @SerializedName("bit_rates")
    public List<BitRateInfo> bitRates;

    @SerializedName("chorus")
    public NetChorus chorus;

    @SerializedName("colors")
    public NetTrackColors colors;

    @SerializedName("digital_track_info")
    public DigitalAssetInfo digitalTrackInfo;

    @SerializedName("duration")
    public long duration;

    @SerializedName("explicit")
    public boolean explicit;

    @SerializedName("from_feed")
    public Boolean fromFeed;

    @SerializedName("highlight")
    public NetTrackHighlight highlight;

    @SerializedName("label_info")
    public NetLabelInfo labelInfo;

    @SerializedName("limited_free_info")
    public NetLimitedFreeInfo limitedFreeInfo;

    @SerializedName("media_type")
    public String mediaType;

    @SerializedName("mini_luna_feature")
    public C2195151Aow miniLunaFeature;

    @SerializedName("relation_media")
    public String relationMedia;
    public String requestId;

    @SerializedName("share_status")
    public int shareStatus;

    @SerializedName("song_maker_team")
    public NetSongMakerTeam songMakerTeam;
    public String sourceQueue;

    @SerializedName("status")
    public int status;

    @SerializedName("time_published")
    public long timePublished;

    @SerializedName("vocal")
    public Integer vocal;

    @SerializedName("id")
    public String id = "";

    @SerializedName("album")
    public NetAlbumLink album = new NetAlbumLink("", "", new UrlInfo(), new UrlInfo(), 0);

    @SerializedName("artists")
    public ArrayList<NetArtistLink> artists = new ArrayList<>();

    @SerializedName("name")
    public String name = "";

    @SerializedName("sub_name")
    public String subName = "";

    @SerializedName("preview")
    public NetTrackPreview preview = new NetTrackPreview();

    @SerializedName("state")
    public NetMyTrackState state = new NetMyTrackState();

    @SerializedName("stats")
    public NetMediaStats stats = new NetMediaStats(0, 0, 0, 0);

    @SerializedName("vid")
    public String vid = "";

    public final NetAlbumLink getAlbum() {
        return this.album;
    }

    public final ArrayList<NetArtistLink> getArtists() {
        return this.artists;
    }

    public final List<BitRateInfo> getBitRates() {
        return this.bitRates;
    }

    public final NetChorus getChorus() {
        return this.chorus;
    }

    public final NetTrackColors getColors() {
        return this.colors;
    }

    public final DigitalAssetInfo getDigitalTrackInfo() {
        return this.digitalTrackInfo;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean getExplicit() {
        return this.explicit;
    }

    public final Boolean getFromFeed() {
        return this.fromFeed;
    }

    public final NetTrackHighlight getHighlight() {
        return this.highlight;
    }

    public final String getId() {
        return this.id;
    }

    public final NetLabelInfo getLabelInfo() {
        return this.labelInfo;
    }

    public final NetLimitedFreeInfo getLimitedFreeInfo() {
        return this.limitedFreeInfo;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final C2195151Aow getMiniLunaFeature() {
        return this.miniLunaFeature;
    }

    public final String getName() {
        return this.name;
    }

    public final NetTrackPreview getPreview() {
        return this.preview;
    }

    public final String getRelationMedia() {
        return this.relationMedia;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    public final NetSongMakerTeam getSongMakerTeam() {
        return this.songMakerTeam;
    }

    public final String getSourceQueue() {
        return this.sourceQueue;
    }

    public final NetMyTrackState getState() {
        return this.state;
    }

    public final NetMediaStats getStats() {
        return this.stats;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubName() {
        return this.subName;
    }

    public final long getTimePublished() {
        return this.timePublished;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Integer getVocal() {
        return this.vocal;
    }

    public int hashCode() {
        String str = this.id;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setAlbum(NetAlbumLink netAlbumLink) {
        this.album = netAlbumLink;
    }

    public final void setArtists(ArrayList<NetArtistLink> arrayList) {
        this.artists = arrayList;
    }

    public final void setBitRates(List<BitRateInfo> list) {
        this.bitRates = list;
    }

    public final void setChorus(NetChorus netChorus) {
        this.chorus = netChorus;
    }

    public final void setColors(NetTrackColors netTrackColors) {
        this.colors = netTrackColors;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setExplicit(boolean z) {
        this.explicit = z;
    }

    public final void setFromFeed(Boolean bool) {
        this.fromFeed = bool;
    }

    public final void setHighlight(NetTrackHighlight netTrackHighlight) {
        this.highlight = netTrackHighlight;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLabelInfo(NetLabelInfo netLabelInfo) {
        this.labelInfo = netLabelInfo;
    }

    public final void setLimitedFreeInfo(NetLimitedFreeInfo netLimitedFreeInfo) {
        this.limitedFreeInfo = netLimitedFreeInfo;
    }

    public final void setMediaType(String str) {
        this.mediaType = str;
    }

    public final void setMiniLunaFeature(C2195151Aow c2195151Aow) {
        this.miniLunaFeature = c2195151Aow;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPreview(NetTrackPreview netTrackPreview) {
        this.preview = netTrackPreview;
    }

    public final void setRelationMedia(String str) {
        this.relationMedia = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setShareStatus(int i) {
        this.shareStatus = i;
    }

    public final void setSongMakerTeam(NetSongMakerTeam netSongMakerTeam) {
        this.songMakerTeam = netSongMakerTeam;
    }

    public final void setSourceQueue(String str) {
        this.sourceQueue = str;
    }

    public final void setState(NetMyTrackState netMyTrackState) {
        this.state = netMyTrackState;
    }

    public final void setStats(NetMediaStats netMediaStats) {
        this.stats = netMediaStats;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setSubName(String str) {
        this.subName = str;
    }

    public final void setTimePublished(long j) {
        this.timePublished = j;
    }

    public final void setVid(String str) {
        this.vid = str;
    }

    public final void setVocal(Integer num) {
        this.vocal = num;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NetTrack)) {
            return false;
        }
        if (this != obj && !Intrinsics.areEqual(this.id, ((NetTrack) obj).id)) {
            return false;
        }
        return true;
    }
}
