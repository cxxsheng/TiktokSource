package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes11.dex */
public final class SlidesDurationInfo {

    @SerializedName("auto_slide_duration")
    public double imageDefaultPlayDuration;

    @SerializedName("total_duration")
    public double totalDuration;

    public final double getImageDefaultPlayDuration() {
        return this.imageDefaultPlayDuration;
    }

    public final double getTotalDuration() {
        return this.totalDuration;
    }

    public final void setImageDefaultPlayDuration(double d) {
        this.imageDefaultPlayDuration = d;
    }

    public final void setTotalDuration(double d) {
        this.totalDuration = d;
    }

    public SlidesDurationInfo(double d, double d2) {
        this.totalDuration = d;
        this.imageDefaultPlayDuration = d2;
    }
}
