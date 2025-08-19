package com.ss.android.ugc.aweme.ad.feed;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class UnshowAdMobABModel {

    @SerializedName("enable_unshow_detail_report")
    public final boolean enableUnshowDetailReport;

    @SerializedName("enable_unshow_mob")
    public final boolean enableUnshowMob = true;

    @SerializedName("enable_auto_update")
    public final boolean enableAutoUpdate = true;

    @SerializedName("auto_update_delay")
    public final long autoUpdateDelay = 1000;

    @SerializedName("enabel_new_unshow_mob")
    public final boolean enableNewUnshowMob = true;

    @SerializedName("shortShowThreshold")
    public final long shortShowThreshold = -1;

    @SerializedName("preShowReportThreshold")
    public final long preShowReportThreshold = 1200000;

    public final long getAutoUpdateDelay() {
        return this.autoUpdateDelay;
    }

    public final boolean getEnableAutoUpdate() {
        return this.enableAutoUpdate;
    }

    public final boolean getEnableNewUnshowMob() {
        return this.enableNewUnshowMob;
    }

    public final boolean getEnableUnshowDetailReport() {
        return this.enableUnshowDetailReport;
    }

    public final boolean getEnableUnshowMob() {
        return this.enableUnshowMob;
    }

    public final long getPreShowReportThreshold() {
        return this.preShowReportThreshold;
    }

    public final long getShortShowThreshold() {
        return this.shortShowThreshold;
    }
}
