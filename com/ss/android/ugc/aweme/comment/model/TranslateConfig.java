package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class TranslateConfig implements Serializable {

    @SerializedName("close_label")
    public String closeLabel;

    @SerializedName("fail_label")
    public String failLabel;

    @SerializedName("go_setting")
    public String goSetting;

    @SerializedName("open_label")
    public String openLabel;

    @SerializedName("put_away_label")
    public String putAwayLabel;

    @SerializedName("setting_guide")
    public String settingGuide;

    @SerializedName("unfold_label")
    public String unfoldLabel;

    @SerializedName("waiting_label")
    public String waitingLabel;

    public final String getCloseLabel() {
        return this.closeLabel;
    }

    public final String getFailLabel() {
        return this.failLabel;
    }

    public final String getGoSetting() {
        return this.goSetting;
    }

    public final String getOpenLabel() {
        return this.openLabel;
    }

    public final String getPutAwayLabel() {
        return this.putAwayLabel;
    }

    public final String getSettingGuide() {
        return this.settingGuide;
    }

    public final String getUnfoldLabel() {
        return this.unfoldLabel;
    }

    public final String getWaitingLabel() {
        return this.waitingLabel;
    }

    public final void setCloseLabel(String str) {
        this.closeLabel = str;
    }

    public final void setFailLabel(String str) {
        this.failLabel = str;
    }

    public final void setGoSetting(String str) {
        this.goSetting = str;
    }

    public final void setOpenLabel(String str) {
        this.openLabel = str;
    }

    public final void setPutAwayLabel(String str) {
        this.putAwayLabel = str;
    }

    public final void setSettingGuide(String str) {
        this.settingGuide = str;
    }

    public final void setUnfoldLabel(String str) {
        this.unfoldLabel = str;
    }

    public final void setWaitingLabel(String str) {
        this.waitingLabel = str;
    }
}
