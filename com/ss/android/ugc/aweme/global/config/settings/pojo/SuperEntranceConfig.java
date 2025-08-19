package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes47.dex */
public class SuperEntranceConfig {

    @SerializedName("valid_times")
    public List<ValidTimesConfig> validTimes = new ArrayList();

    @SerializedName("video_url")
    public String videoUrl = "";

    @SerializedName("video_md5")
    public String videoMd5 = "";

    @SerializedName("loop_video_url")
    public String loopVideoUrl = "";

    @SerializedName("loop_video_md5")
    public String loopVideoMd5 = "";

    @SerializedName("effect_id")
    public String effectId = "";

    @SerializedName("plus_icon_url")
    public String plusIconUrl = "";

    @SerializedName("plus_icon_md5")
    public String plusIconMd5 = "";

    @SerializedName("effect_ids")
    public List<String> effectIds = new ArrayList();

    @SerializedName("video_back_img_url")
    public String videoBackImgUrl = "";

    @SerializedName("video_back_img_md5")
    public String videoBackImgMd5 = "";

    @SerializedName("try_tip")
    public String tryTip = "";

    @SerializedName("effect_tip")
    public String effectTip = "";

    public String getEffectId() {
        return this.effectId;
    }

    public List<String> getEffectIds() {
        return this.effectIds;
    }

    public String getEffectTip() {
        return this.effectTip;
    }

    public String getLoopVideoMd5() {
        return this.loopVideoMd5;
    }

    public String getLoopVideoUrl() {
        return this.loopVideoUrl;
    }

    public String getPlusIconMd5() {
        return this.plusIconMd5;
    }

    public String getPlusIconUrl() {
        return this.plusIconUrl;
    }

    public String getTryTip() {
        return this.tryTip;
    }

    public List<ValidTimesConfig> getValidTimes() {
        return this.validTimes;
    }

    public String getVideoBackImgMd5() {
        return this.videoBackImgMd5;
    }

    public String getVideoBackImgUrl() {
        return this.videoBackImgUrl;
    }

    public String getVideoMd5() {
        return this.videoMd5;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }
}
