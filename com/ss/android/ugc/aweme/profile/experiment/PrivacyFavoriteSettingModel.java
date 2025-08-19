package com.ss.android.ugc.aweme.profile.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class PrivacyFavoriteSettingModel {

    @SerializedName("privacy_favorite_styleA1_text")
    public String privacyFavoriteStyleA1Text;

    @SerializedName("privacy_favorite_styleA2_text")
    public String privacyFavoriteStyleA2Text;

    @SerializedName("privacy_favorite_styleB_text")
    public String privacyFavoriteStyleBText;

    @SerializedName("privacy_favorite_max_show_times")
    public Integer privacyFavoriteMaxShowTimes = 0;

    @SerializedName("privacy_favorite_interval_days")
    public Integer privacyFavoriteIntervalDays = 0;

    public final Integer getPrivacyFavoriteIntervalDays() {
        return this.privacyFavoriteIntervalDays;
    }

    public final Integer getPrivacyFavoriteMaxShowTimes() {
        return this.privacyFavoriteMaxShowTimes;
    }

    public final String getPrivacyFavoriteStyleA1Text() {
        return this.privacyFavoriteStyleA1Text;
    }

    public final String getPrivacyFavoriteStyleA2Text() {
        return this.privacyFavoriteStyleA2Text;
    }

    public final String getPrivacyFavoriteStyleBText() {
        return this.privacyFavoriteStyleBText;
    }

    public final void setPrivacyFavoriteIntervalDays(Integer num) {
        this.privacyFavoriteIntervalDays = num;
    }

    public final void setPrivacyFavoriteMaxShowTimes(Integer num) {
        this.privacyFavoriteMaxShowTimes = num;
    }

    public final void setPrivacyFavoriteStyleA1Text(String str) {
        this.privacyFavoriteStyleA1Text = str;
    }

    public final void setPrivacyFavoriteStyleA2Text(String str) {
        this.privacyFavoriteStyleA2Text = str;
    }

    public final void setPrivacyFavoriteStyleBText(String str) {
        this.privacyFavoriteStyleBText = str;
    }
}
