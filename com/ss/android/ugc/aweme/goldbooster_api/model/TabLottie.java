package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class TabLottie {

    @SerializedName("play_duration")
    public final long duration;

    @SerializedName("lottie_url")
    public final String lottieUrl;

    @SerializedName("repeat")
    public final boolean repeat;

    @SerializedName("stop_when_tapped")
    public final boolean stopWhenTapped;

    @SerializedName("trigger")
    public final Trigger trigger;

    public final long getDuration() {
        return this.duration;
    }

    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    public final boolean getRepeat() {
        return this.repeat;
    }

    public final boolean getStopWhenTapped() {
        return this.stopWhenTapped;
    }

    public final Trigger getTrigger() {
        return this.trigger;
    }

    public TabLottie() {
        this(false, 0L, null, null, false);
    }

    public TabLottie(boolean z, long j, String str, Trigger trigger, boolean z2) {
        this.repeat = z;
        this.duration = j;
        this.lottieUrl = str;
        this.trigger = trigger;
        this.stopWhenTapped = z2;
    }
}
