package com.ss.android.ugc.aweme.feed.model.longvideo;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes23.dex */
public final class TheaterGuideFrequencyControl {

    @SerializedName("day_interval")
    public final int dayInterval;

    @SerializedName("max_count_in_day_interval")
    public final int maxCountInDayInterval;

    @SerializedName("max_count_in_install")
    public final int maxCountInInstall;

    public final int getDayInterval() {
        return this.dayInterval;
    }

    public final int getMaxCountInDayInterval() {
        return this.maxCountInDayInterval;
    }

    public final int getMaxCountInInstall() {
        return this.maxCountInInstall;
    }
}
