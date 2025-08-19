package com.ss.android.ugc.aweme.tools.external.hometab.homeshot;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public final class HomeShotDynmaicIconConfig {

    @SerializedName("dark_mode_icon_url")
    public String darkModelIconUrl;

    @SerializedName("dark_mode_icon_md5")
    public String drakModelIconMd5;

    @SerializedName("light_mode_icon_md5")
    public String lightModeIconMd5;

    @SerializedName("light_mode_icon_url")
    public String lightModeIconUrl;

    @SerializedName("version")
    public int version;

    public final String getDarkModelIconUrl() {
        return this.darkModelIconUrl;
    }

    public final String getDrakModelIconMd5() {
        return this.drakModelIconMd5;
    }

    public final String getLightModeIconMd5() {
        return this.lightModeIconMd5;
    }

    public final String getLightModeIconUrl() {
        return this.lightModeIconUrl;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setDarkModelIconUrl(String str) {
        this.darkModelIconUrl = str;
    }

    public final void setDrakModelIconMd5(String str) {
        this.drakModelIconMd5 = str;
    }

    public final void setLightModeIconMd5(String str) {
        this.lightModeIconMd5 = str;
    }

    public final void setLightModeIconUrl(String str) {
        this.lightModeIconUrl = str;
    }

    public final void setVersion(int i) {
        this.version = i;
    }
}
