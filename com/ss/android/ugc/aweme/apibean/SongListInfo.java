package com.ss.android.ugc.aweme.apibean;

import X.C2190781Aht;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.DailyPlaylistInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackColors;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SongListInfo implements Serializable {
    public static final C2190781Aht Companion = new Object() { // from class: X.1Aht
    };

    @SerializedName("base_colors")
    public NetTrackColors baseColors;

    @SerializedName("category")
    public int category;

    @SerializedName("collect_time")
    public Integer collectTime;

    @SerializedName("collected_count")
    public long collectedCount;

    @SerializedName("create_time")
    public Integer createTime;

    @SerializedName("daily_playlist_Info")
    public DailyPlaylistInfo dailyPlaylistInfo;

    @SerializedName("desc")
    public String desc;
    public int group;

    @SerializedName("id")
    public String id;

    @SerializedName("is_collected")
    public boolean isCollected;

    @SerializedName("is_invalid")
    public boolean isInvalid;
    public boolean needInsertSongCount;

    @SerializedName("owner_info")
    public SongListOwnerInfo ownerInfo;

    @SerializedName("permission")
    public SongListPermission permission;

    @SerializedName("pic_url")
    public PlaylistPicURLStruct picUrl;

    @SerializedName("pic_url_source")
    public Integer picUrlSource;

    @SerializedName("playlist_video_button")
    public PlaylistVideoButtonStruct playlistVideoButton;

    @SerializedName("privacy_status")
    public int privacyStatus;

    @SerializedName("music_count")
    public long songCount;

    @SerializedName("status_info")
    public SongListStatusInfo statusInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("is_title_modified")
    public boolean titleModified;

    @SerializedName("playlist_type")
    public int type;

    public final SongListInfo copy(String str, String str2, PlaylistPicURLStruct picUrl, long j, SongListOwnerInfo songListOwnerInfo, int i, String str3, long j2, int i2, boolean z, SongListStatusInfo songListStatusInfo, boolean z2, boolean z3, Integer num, int i3, SongListPermission songListPermission, Integer num2, Integer num3, PlaylistVideoButtonStruct playlistVideoButtonStruct, DailyPlaylistInfo dailyPlaylistInfo, NetTrackColors netTrackColors) {
        Intrinsics.checkNotNullParameter(picUrl, "picUrl");
        return new SongListInfo(str, str2, picUrl, j, songListOwnerInfo, i, str3, j2, i2, z, songListStatusInfo, z2, z3, num, i3, songListPermission, num2, num3, playlistVideoButtonStruct, dailyPlaylistInfo, netTrackColors);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongListInfo)) {
            return false;
        }
        SongListInfo songListInfo = (SongListInfo) obj;
        return Intrinsics.areEqual(this.id, songListInfo.id) && Intrinsics.areEqual(this.title, songListInfo.title) && Intrinsics.areEqual(this.picUrl, songListInfo.picUrl) && this.songCount == songListInfo.songCount && Intrinsics.areEqual(this.ownerInfo, songListInfo.ownerInfo) && this.type == songListInfo.type && Intrinsics.areEqual(this.desc, songListInfo.desc) && this.collectedCount == songListInfo.collectedCount && this.privacyStatus == songListInfo.privacyStatus && this.isCollected == songListInfo.isCollected && Intrinsics.areEqual(this.statusInfo, songListInfo.statusInfo) && this.isInvalid == songListInfo.isInvalid && this.titleModified == songListInfo.titleModified && Intrinsics.areEqual(this.picUrlSource, songListInfo.picUrlSource) && this.category == songListInfo.category && Intrinsics.areEqual(this.permission, songListInfo.permission) && Intrinsics.areEqual(this.createTime, songListInfo.createTime) && Intrinsics.areEqual(this.collectTime, songListInfo.collectTime) && Intrinsics.areEqual(this.playlistVideoButton, songListInfo.playlistVideoButton) && Intrinsics.areEqual(this.dailyPlaylistInfo, songListInfo.dailyPlaylistInfo) && Intrinsics.areEqual(this.baseColors, songListInfo.baseColors);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.picUrl.hashCode()) * 31;
        long j = this.songCount;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        SongListOwnerInfo songListOwnerInfo = this.ownerInfo;
        int iHashCode3 = (((i + (songListOwnerInfo == null ? 0 : songListOwnerInfo.hashCode())) * 31) + this.type) * 31;
        String str3 = this.desc;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        long j2 = this.collectedCount;
        int i2 = (((((((iHashCode3 + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.privacyStatus) * 31) + (this.isCollected ? 1231 : 1237)) * 31;
        SongListStatusInfo songListStatusInfo = this.statusInfo;
        int iHashCode5 = (((((i2 + (songListStatusInfo == null ? 0 : songListStatusInfo.hashCode())) * 31) + (this.isInvalid ? 1231 : 1237)) * 31) + (this.titleModified ? 1231 : 1237)) * 31;
        Integer num = this.picUrlSource;
        int iHashCode6 = (((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + this.category) * 31;
        SongListPermission songListPermission = this.permission;
        int iHashCode7 = (iHashCode6 + (songListPermission == null ? 0 : songListPermission.hashCode())) * 31;
        Integer num2 = this.createTime;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.collectTime;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        PlaylistVideoButtonStruct playlistVideoButtonStruct = this.playlistVideoButton;
        int iHashCode10 = (iHashCode9 + (playlistVideoButtonStruct == null ? 0 : playlistVideoButtonStruct.hashCode())) * 31;
        DailyPlaylistInfo dailyPlaylistInfo = this.dailyPlaylistInfo;
        int iHashCode11 = (iHashCode10 + (dailyPlaylistInfo == null ? 0 : dailyPlaylistInfo.hashCode())) * 31;
        NetTrackColors netTrackColors = this.baseColors;
        return iHashCode11 + (netTrackColors != null ? netTrackColors.hashCode() : 0);
    }

    public String toString() {
        return "SongListInfo(id=" + this.id + ", title=" + this.title + ", picUrl=" + this.picUrl + ", songCount=" + this.songCount + ", ownerInfo=" + this.ownerInfo + ", type=" + this.type + ", desc=" + this.desc + ", collectedCount=" + this.collectedCount + ", privacyStatus=" + this.privacyStatus + ", isCollected=" + this.isCollected + ", statusInfo=" + this.statusInfo + ", isInvalid=" + this.isInvalid + ", titleModified=" + this.titleModified + ", picUrlSource=" + this.picUrlSource + ", category=" + this.category + ", permission=" + this.permission + ", createTime=" + this.createTime + ", collectTime=" + this.collectTime + ", playlistVideoButton=" + this.playlistVideoButton + ", dailyPlaylistInfo=" + this.dailyPlaylistInfo + ", baseColors=" + this.baseColors + ')';
    }

    public final NetTrackColors getBaseColors() {
        return this.baseColors;
    }

    public final int getCategory() {
        return this.category;
    }

    public final Integer getCollectTime() {
        return this.collectTime;
    }

    public final long getCollectedCount() {
        return this.collectedCount;
    }

    public final Integer getCreateTime() {
        return this.createTime;
    }

    public final DailyPlaylistInfo getDailyPlaylistInfo() {
        return this.dailyPlaylistInfo;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getGroup() {
        return this.group;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getNeedInsertSongCount() {
        return this.needInsertSongCount;
    }

    public final SongListOwnerInfo getOwnerInfo() {
        return this.ownerInfo;
    }

    public final SongListPermission getPermission() {
        return this.permission;
    }

    public final PlaylistPicURLStruct getPicUrl() {
        return this.picUrl;
    }

    public final Integer getPicUrlSource() {
        return this.picUrlSource;
    }

    public final PlaylistVideoButtonStruct getPlaylistVideoButton() {
        return this.playlistVideoButton;
    }

    public final int getPrivacyStatus() {
        return this.privacyStatus;
    }

    public final long getSongCount() {
        return this.songCount;
    }

    public final SongListStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getTitleModified() {
        return this.titleModified;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public final boolean isInvalid() {
        return this.isInvalid;
    }

    public final boolean isEmpty() {
        if (this.songCount <= 0) {
            return true;
        }
        return false;
    }

    public SongListInfo() {
        this(null, null, new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.arrayListOf(""), null), 0L, null, 0, null, 0L, 0, false, null, false, false, 1, 2, null, null, null, null, null, null);
    }

    public final void setBaseColors(NetTrackColors netTrackColors) {
        this.baseColors = netTrackColors;
    }

    public final void setCategory(int i) {
        this.category = i;
    }

    public final void setCollectTime(Integer num) {
        this.collectTime = num;
    }

    public final void setCollected(boolean z) {
        this.isCollected = z;
    }

    public final void setCollectedCount(long j) {
        this.collectedCount = j;
    }

    public final void setCreateTime(Integer num) {
        this.createTime = num;
    }

    public final void setDailyPlaylistInfo(DailyPlaylistInfo dailyPlaylistInfo) {
        this.dailyPlaylistInfo = dailyPlaylistInfo;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setGroup(int i) {
        this.group = i;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setInvalid(boolean z) {
        this.isInvalid = z;
    }

    public final void setNeedInsertSongCount(boolean z) {
        this.needInsertSongCount = z;
    }

    public final void setOwnerInfo(SongListOwnerInfo songListOwnerInfo) {
        this.ownerInfo = songListOwnerInfo;
    }

    public final void setPermission(SongListPermission songListPermission) {
        this.permission = songListPermission;
    }

    public final void setPicUrlSource(Integer num) {
        this.picUrlSource = num;
    }

    public final void setPlaylistVideoButton(PlaylistVideoButtonStruct playlistVideoButtonStruct) {
        this.playlistVideoButton = playlistVideoButtonStruct;
    }

    public final void setPrivacyStatus(int i) {
        this.privacyStatus = i;
    }

    public final void setSongCount(long j) {
        this.songCount = j;
    }

    public final void setStatusInfo(SongListStatusInfo songListStatusInfo) {
        this.statusInfo = songListStatusInfo;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleModified(boolean z) {
        this.titleModified = z;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setPicUrl(PlaylistPicURLStruct playlistPicURLStruct) {
        Intrinsics.checkNotNullParameter(playlistPicURLStruct, "<set-?>");
        this.picUrl = playlistPicURLStruct;
    }

    public SongListInfo(String str, String str2, PlaylistPicURLStruct picUrl, long j, SongListOwnerInfo songListOwnerInfo, int i, String str3, long j2, int i2, boolean z, SongListStatusInfo songListStatusInfo, boolean z2, boolean z3, Integer num, int i3, SongListPermission songListPermission, Integer num2, Integer num3, PlaylistVideoButtonStruct playlistVideoButtonStruct, DailyPlaylistInfo dailyPlaylistInfo, NetTrackColors netTrackColors) {
        Intrinsics.checkNotNullParameter(picUrl, "picUrl");
        this.id = str;
        this.title = str2;
        this.picUrl = picUrl;
        this.songCount = j;
        this.ownerInfo = songListOwnerInfo;
        this.type = i;
        this.desc = str3;
        this.collectedCount = j2;
        this.privacyStatus = i2;
        this.isCollected = z;
        this.statusInfo = songListStatusInfo;
        this.isInvalid = z2;
        this.titleModified = z3;
        this.picUrlSource = num;
        this.category = i3;
        this.permission = songListPermission;
        this.createTime = num2;
        this.collectTime = num3;
        this.playlistVideoButton = playlistVideoButtonStruct;
        this.dailyPlaylistInfo = dailyPlaylistInfo;
        this.baseColors = netTrackColors;
    }
}
