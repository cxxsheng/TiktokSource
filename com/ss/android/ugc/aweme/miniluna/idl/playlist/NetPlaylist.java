package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import X.C0A1O;
import X.C2190791Ahu;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.DailyPlaylistInfo;
import com.ss.android.ugc.aweme.miniluna.idl.base.NetColour;
import com.ss.android.ugc.aweme.miniluna.idl.base.NetResourceCnt;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackColors;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import com.ss.android.ugc.aweme.miniluna.idl.userartist.UserArtistBrief;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetPlaylist {
    public static final C2190791Ahu Companion = new Object() { // from class: X.1Ahu
    };

    @SerializedName("base_colors")
    public NetTrackColors colors;

    @SerializedName("count_tracks")
    public int countTracks;

    @SerializedName("cover_gradient_effect_color")
    public List<NetColour> coverGradientEffectColor;

    @SerializedName("cover_shadow_color")
    public NetColour coverShadowColor;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("daily_playlist_info")
    public final DailyPlaylistInfo dailyPlaylist;

    @SerializedName("is_private")
    public boolean isPrivate;

    @SerializedName("resource_cnt")
    public NetResourceCnt resourceCnt;

    @SerializedName("update_time")
    public long updateTime;

    @SerializedName("playlist_video_button")
    public C0A1O videoButton;

    @SerializedName("id")
    public String id = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("url_cover")
    public UrlInfo urlCover = new UrlInfo();

    @SerializedName("desc")
    public String desc = "";

    @SerializedName("owner")
    public UserBrief owner = new UserBrief();

    @SerializedName("state")
    public NetMyPlaylistState state = new NetMyPlaylistState();

    @SerializedName("stats")
    public NetPlaylistState stats = new NetPlaylistState();

    @SerializedName("review_status")
    public String reviewStatus = "";

    @SerializedName("prev_title")
    public String prevTitle = "";

    @SerializedName("prev_desc")
    public String prevDesc = "";

    @SerializedName("prev_img")
    public UrlInfo prevImg = new UrlInfo();

    @SerializedName("type")
    public int type = 2;

    @SerializedName("user_artist_info")
    public UserArtistBrief userArtistInfo = new UserArtistBrief();

    public final NetTrackColors getColors() {
        return this.colors;
    }

    public final int getCountTracks() {
        return this.countTracks;
    }

    public final List<NetColour> getCoverGradientEffectColor() {
        return this.coverGradientEffectColor;
    }

    public final NetColour getCoverShadowColor() {
        return this.coverShadowColor;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final DailyPlaylistInfo getDailyPlaylist() {
        return this.dailyPlaylist;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getId() {
        return this.id;
    }

    public final UserBrief getOwner() {
        return this.owner;
    }

    public final String getPrevDesc() {
        return this.prevDesc;
    }

    public final UrlInfo getPrevImg() {
        return this.prevImg;
    }

    public final String getPrevTitle() {
        return this.prevTitle;
    }

    public final NetResourceCnt getResourceCnt() {
        return this.resourceCnt;
    }

    public final String getReviewStatus() {
        return this.reviewStatus;
    }

    public final NetMyPlaylistState getState() {
        return this.state;
    }

    public final NetPlaylistState getStats() {
        return this.stats;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final UrlInfo getUrlCover() {
        return this.urlCover;
    }

    public final UserArtistBrief getUserArtistInfo() {
        return this.userArtistInfo;
    }

    public final C0A1O getVideoButton() {
        return this.videoButton;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final void setColors(NetTrackColors netTrackColors) {
        this.colors = netTrackColors;
    }

    public final void setCountTracks(int i) {
        this.countTracks = i;
    }

    public final void setCoverGradientEffectColor(List<NetColour> list) {
        this.coverGradientEffectColor = list;
    }

    public final void setCoverShadowColor(NetColour netColour) {
        this.coverShadowColor = netColour;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setPrivate(boolean z) {
        this.isPrivate = z;
    }

    public final void setResourceCnt(NetResourceCnt netResourceCnt) {
        this.resourceCnt = netResourceCnt;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setVideoButton(C0A1O c0a1o) {
        this.videoButton = c0a1o;
    }

    public final void setDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.desc = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setOwner(UserBrief userBrief) {
        Intrinsics.checkNotNullParameter(userBrief, "<set-?>");
        this.owner = userBrief;
    }

    public final void setPrevDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prevDesc = str;
    }

    public final void setPrevImg(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.prevImg = urlInfo;
    }

    public final void setPrevTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prevTitle = str;
    }

    public final void setReviewStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reviewStatus = str;
    }

    public final void setState(NetMyPlaylistState netMyPlaylistState) {
        Intrinsics.checkNotNullParameter(netMyPlaylistState, "<set-?>");
        this.state = netMyPlaylistState;
    }

    public final void setStats(NetPlaylistState netPlaylistState) {
        Intrinsics.checkNotNullParameter(netPlaylistState, "<set-?>");
        this.stats = netPlaylistState;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setUrlCover(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.urlCover = urlInfo;
    }

    public final void setUserArtistInfo(UserArtistBrief userArtistBrief) {
        Intrinsics.checkNotNullParameter(userArtistBrief, "<set-?>");
        this.userArtistInfo = userArtistBrief;
    }
}
