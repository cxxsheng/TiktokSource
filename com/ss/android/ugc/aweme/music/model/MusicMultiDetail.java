package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicMultiDetail extends BaseResponse {

    @SerializedName("music_activity_resource_infos")
    public final List<MusicActivityResourceInfo> activityResourceInfos;

    @SerializedName("disable_music_activity_setting")
    public final boolean disableMusicActivitySetting;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("music_list")
    public List<? extends MusicDetail> musicList;

    public final MusicMultiDetail copy(List<? extends MusicDetail> list, boolean z, List<MusicActivityResourceInfo> list2, LogPbBean logPbBean) {
        return new MusicMultiDetail(list, z, list2, logPbBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicMultiDetail)) {
            return false;
        }
        MusicMultiDetail musicMultiDetail = (MusicMultiDetail) obj;
        return Intrinsics.areEqual(this.musicList, musicMultiDetail.musicList) && this.disableMusicActivitySetting == musicMultiDetail.disableMusicActivitySetting && Intrinsics.areEqual(this.activityResourceInfos, musicMultiDetail.activityResourceInfos) && Intrinsics.areEqual(this.logPb, musicMultiDetail.logPb);
    }

    public int hashCode() {
        List<? extends MusicDetail> list = this.musicList;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + (this.disableMusicActivitySetting ? 1231 : 1237)) * 31;
        List<MusicActivityResourceInfo> list2 = this.activityResourceInfos;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        LogPbBean logPbBean = this.logPb;
        return iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicMultiDetail(musicList=");
        sb.append(this.musicList);
        sb.append(", disableMusicActivitySetting=");
        sb.append(this.disableMusicActivitySetting);
        sb.append(", activityResourceInfos=");
        sb.append(this.activityResourceInfos);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MusicActivityResourceInfo> getActivityResourceInfos() {
        return this.activityResourceInfos;
    }

    public final boolean getDisableMusicActivitySetting() {
        return this.disableMusicActivitySetting;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final List<MusicDetail> getMusicList() {
        return this.musicList;
    }

    public MusicMultiDetail() {
        this(null, false, null, null);
    }

    public final void setMusicList(List<? extends MusicDetail> list) {
        this.musicList = list;
    }

    public MusicMultiDetail(List<? extends MusicDetail> list, boolean z, List<MusicActivityResourceInfo> list2, LogPbBean logPbBean) {
        this.musicList = list;
        this.disableMusicActivitySetting = z;
        this.activityResourceInfos = list2;
        this.logPb = logPbBean;
    }
}
