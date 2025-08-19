package com.ss.android.ugc.aweme.teen.homepage.bottomview.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes22.dex */
public final class NavConfig {

    @SerializedName("bubble")
    public final String bubble;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("show_yellow_dot")
    public final boolean shouldShowYellowDot;

    @SerializedName("show_seconds")
    public final int showSeconds = 300;

    public final String getBubble() {
        return this.bubble;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final boolean getShouldShowYellowDot() {
        return this.shouldShowYellowDot;
    }

    public final int getShowSeconds() {
        return this.showSeconds;
    }
}
