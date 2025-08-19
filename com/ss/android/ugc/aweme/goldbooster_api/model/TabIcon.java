package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class TabIcon {

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("light_icon_url")
    public final String lightIconUrl;

    @SerializedName("top_right_icon_url")
    public final String topRightIconUrl;

    @SerializedName("trigger")
    public final Trigger trigger;

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getLightIconUrl() {
        return this.lightIconUrl;
    }

    public final String getTopRightIconUrl() {
        return this.topRightIconUrl;
    }

    public final Trigger getTrigger() {
        return this.trigger;
    }

    public TabIcon() {
        this(null, null, null, null);
    }

    public TabIcon(String str, String str2, String str3, Trigger trigger) {
        this.iconUrl = str;
        this.topRightIconUrl = str2;
        this.lightIconUrl = str3;
        this.trigger = trigger;
    }
}
