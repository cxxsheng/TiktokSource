package com.ss.android.ugc.awemepushapi;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class BannerStruct implements Serializable {

    @SerializedName("setting_actions")
    public List<SettingAction> settingActions;

    @SerializedName("banner_title")
    public String bannerTitle = "";

    @SerializedName("banner_content")
    public String bannerContent = "";

    @SerializedName("negative_btn_text")
    public String leftBtnText = "";

    @SerializedName("positive_btn_text")
    public String rightBtnText = "";

    @SerializedName("icon_url")
    public String iconUrl = "";

    @SerializedName("incentive_task_expire_time")
    public Long incentiveTaskExpireTime = 0L;

    @SerializedName("incentive_task_token")
    public String incentiveTaskToken = "";

    @SerializedName("incentive_type")
    public String incentiveType = "";

    @SerializedName("incentive_show_remain")
    public Integer incentiveShowRemain = 0;

    public final String getBannerContent() {
        return this.bannerContent;
    }

    public final String getBannerTitle() {
        return this.bannerTitle;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Integer getIncentiveShowRemain() {
        return this.incentiveShowRemain;
    }

    public final Long getIncentiveTaskExpireTime() {
        return this.incentiveTaskExpireTime;
    }

    public final String getIncentiveTaskToken() {
        return this.incentiveTaskToken;
    }

    public final String getIncentiveType() {
        return this.incentiveType;
    }

    public final String getLeftBtnText() {
        return this.leftBtnText;
    }

    public final String getRightBtnText() {
        return this.rightBtnText;
    }

    public final List<SettingAction> getSettingActions() {
        return this.settingActions;
    }

    public final void setBannerContent(String str) {
        this.bannerContent = str;
    }

    public final void setBannerTitle(String str) {
        this.bannerTitle = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setIncentiveShowRemain(Integer num) {
        this.incentiveShowRemain = num;
    }

    public final void setIncentiveTaskExpireTime(Long l) {
        this.incentiveTaskExpireTime = l;
    }

    public final void setIncentiveTaskToken(String str) {
        this.incentiveTaskToken = str;
    }

    public final void setIncentiveType(String str) {
        this.incentiveType = str;
    }

    public final void setLeftBtnText(String str) {
        this.leftBtnText = str;
    }

    public final void setRightBtnText(String str) {
        this.rightBtnText = str;
    }

    public final void setSettingActions(List<SettingAction> list) {
        this.settingActions = list;
    }
}
