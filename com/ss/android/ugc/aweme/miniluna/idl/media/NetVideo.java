package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbumLink;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetVideo {

    @SerializedName("duration")
    public long duration;

    @SerializedName("height")
    public int height;

    @SerializedName("original_media")
    public NetMedia originalMedia;
    public String sourceQueue;

    @SerializedName("status")
    public int status;

    @SerializedName("video_tags")
    public List<NetVideoTag> videoTags;

    @SerializedName("width")
    public int width;

    @SerializedName("video_id")
    public String videoId = "";

    @SerializedName("artists")
    public ArrayList<NetArtistLink> artists = new ArrayList<>();

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description = "";

    @SerializedName("image_url")
    public UrlInfo imageUrl = new UrlInfo();

    @SerializedName("cover_url")
    public UrlInfo coverUrl = new UrlInfo();

    @SerializedName("vid")
    public String vid = "";

    @SerializedName("type")
    public String type = "";

    @SerializedName("album")
    public NetAlbumLink album = new NetAlbumLink("", "", new UrlInfo(), new UrlInfo(), 0);

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("stats")
    public NetMediaStats stats = new NetMediaStats(0, 0, 0, 0);

    @SerializedName("state")
    public NetMyMediaState state = new NetMyMediaState();

    @SerializedName("volume_info")
    public VolumeInfo volumeInfo = new VolumeInfo();

    @SerializedName("background_url")
    public UrlInfo backgroundUrl = new UrlInfo();

    @SerializedName("label_info")
    public VideoLabelInfo labelInfo = new VideoLabelInfo();

    public final NetAlbumLink getAlbum() {
        return this.album;
    }

    public final ArrayList<NetArtistLink> getArtists() {
        return this.artists;
    }

    public final UrlInfo getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public final UrlInfo getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getHeight() {
        return this.height;
    }

    public final UrlInfo getImageUrl() {
        return this.imageUrl;
    }

    public final VideoLabelInfo getLabelInfo() {
        return this.labelInfo;
    }

    public final NetMedia getOriginalMedia() {
        return this.originalMedia;
    }

    public final String getSourceQueue() {
        return this.sourceQueue;
    }

    public final NetMyMediaState getState() {
        return this.state;
    }

    public final NetMediaStats getStats() {
        return this.stats;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final List<NetVideoTag> getVideoTags() {
        return this.videoTags;
    }

    public final VolumeInfo getVolumeInfo() {
        return this.volumeInfo;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return this.videoId.hashCode();
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setOriginalMedia(NetMedia netMedia) {
        this.originalMedia = netMedia;
    }

    public final void setSourceQueue(String str) {
        this.sourceQueue = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setVideoTags(List<NetVideoTag> list) {
        this.videoTags = list;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setAlbum(NetAlbumLink netAlbumLink) {
        Intrinsics.checkNotNullParameter(netAlbumLink, "<set-?>");
        this.album = netAlbumLink;
    }

    public final void setArtists(ArrayList<NetArtistLink> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.artists = arrayList;
    }

    public final void setBackgroundUrl(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.backgroundUrl = urlInfo;
    }

    public final void setCoverUrl(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.coverUrl = urlInfo;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setImageUrl(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.imageUrl = urlInfo;
    }

    public final void setLabelInfo(VideoLabelInfo videoLabelInfo) {
        Intrinsics.checkNotNullParameter(videoLabelInfo, "<set-?>");
        this.labelInfo = videoLabelInfo;
    }

    public final void setState(NetMyMediaState netMyMediaState) {
        Intrinsics.checkNotNullParameter(netMyMediaState, "<set-?>");
        this.state = netMyMediaState;
    }

    public final void setStats(NetMediaStats netMediaStats) {
        Intrinsics.checkNotNullParameter(netMediaStats, "<set-?>");
        this.stats = netMediaStats;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void setVid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vid = str;
    }

    public final void setVideoId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoId = str;
    }

    public final void setVolumeInfo(VolumeInfo volumeInfo) {
        Intrinsics.checkNotNullParameter(volumeInfo, "<set-?>");
        this.volumeInfo = volumeInfo;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NetVideo)) {
            return false;
        }
        if (this != obj && !Intrinsics.areEqual(this.videoId, ((NetVideo) obj).videoId)) {
            return false;
        }
        return true;
    }
}
