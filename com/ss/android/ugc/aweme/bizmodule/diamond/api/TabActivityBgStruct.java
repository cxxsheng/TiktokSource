package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class TabActivityBgStruct implements Serializable {

    @SerializedName("activity_expire_time")
    public Long activityExpireTime;

    @SerializedName("atmosphere_intensity")
    public int atmosphereIntensity;

    @SerializedName("bg_disappear_radio")
    public float bgDisappearRadio;

    @SerializedName("dark")
    public UrlStruct darkActivityBgUrl;

    @SerializedName("light")
    public UrlStruct lightActivityBgUrl;

    @SerializedName("bg_text_color")
    public String skylightTextColorTheme;

    @SerializedName("bg_text_color_light")
    public String skylightTextColorThemeLight;

    @SerializedName("track_param")
    public String trackParam;

    public static /* synthetic */ void getDarkActivityBgUrl$annotations() {
    }

    public static /* synthetic */ void getLightActivityBgUrl$annotations() {
    }

    public static /* synthetic */ void getTrackParam$annotations() {
    }

    public final Long getActivityExpireTime() {
        return this.activityExpireTime;
    }

    public final int getAtmosphereIntensity() {
        return this.atmosphereIntensity;
    }

    public final float getBgDisappearRadio() {
        return this.bgDisappearRadio;
    }

    public final UrlStruct getDarkActivityBgUrl() {
        return this.darkActivityBgUrl;
    }

    public final UrlStruct getLightActivityBgUrl() {
        return this.lightActivityBgUrl;
    }

    public final String getSkylightTextColorTheme() {
        return this.skylightTextColorTheme;
    }

    public final String getSkylightTextColorThemeLight() {
        return this.skylightTextColorThemeLight;
    }

    public final String getTrackParam() {
        return this.trackParam;
    }

    public final void setActivityExpireTime(Long l) {
        this.activityExpireTime = l;
    }

    public final void setAtmosphereIntensity(int i) {
        this.atmosphereIntensity = i;
    }

    public final void setBgDisappearRadio(float f) {
        this.bgDisappearRadio = f;
    }

    public final void setDarkActivityBgUrl(UrlStruct urlStruct) {
        this.darkActivityBgUrl = urlStruct;
    }

    public final void setLightActivityBgUrl(UrlStruct urlStruct) {
        this.lightActivityBgUrl = urlStruct;
    }

    public final void setSkylightTextColorTheme(String str) {
        this.skylightTextColorTheme = str;
    }

    public final void setSkylightTextColorThemeLight(String str) {
        this.skylightTextColorThemeLight = str;
    }

    public final void setTrackParam(String str) {
        this.trackParam = str;
    }
}
