package com.ss.android.ugc.aweme.trends.network;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.IDetailActivityResource;
import com.ss.android.ugc.aweme.music.model.MusicActivityResourceInfo;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.List;

/* loaded from: classes22.dex */
public final class TrendsDetail extends BaseResponse implements IDetailActivityResource {

    @SerializedName("trends_activity_resource_infos")
    public List<MusicActivityResourceInfo> activityResourceInfos;

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName("common_track")
    public final String commonTrack;

    @SerializedName("disable_trends_activity_setting")
    public Boolean disableActivitySetting = Boolean.TRUE;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("msg")
    public final String msg;

    @SerializedName("one_key_action")
    public final String oneClickFilmAction;

    @SerializedName("trends_infos")
    public final List<TrendsInfo> trendsInfos;

    @SerializedName("use_same_action")
    public final String useSameAction;

    @Override // com.ss.android.ugc.aweme.music.model.IDetailActivityResource
    public List<MusicActivityResourceInfo> getActivityResourceInfos() {
        return this.activityResourceInfos;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getCommonTrack() {
        return this.commonTrack;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IDetailActivityResource
    public Boolean getDisableActivitySetting() {
        return this.disableActivitySetting;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getOneClickFilmAction() {
        return this.oneClickFilmAction;
    }

    public final List<TrendsInfo> getTrendsInfos() {
        return this.trendsInfos;
    }

    public final String getUseSameAction() {
        return this.useSameAction;
    }

    public void setActivityResourceInfos(List<MusicActivityResourceInfo> list) {
        this.activityResourceInfos = list;
    }

    public void setDisableActivitySetting(Boolean bool) {
        this.disableActivitySetting = bool;
    }
}
