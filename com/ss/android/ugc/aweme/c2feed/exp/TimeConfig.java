package com.ss.android.ugc.aweme.c2feed.exp;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class TimeConfig {

    @SerializedName("homepage_hangout")
    public final int hangout;

    @SerializedName("homepage_video_hotsoon")
    public final int hotsoon;

    @SerializedName("homepage_square")
    public final int rec;

    public final int getHangout() {
        return this.hangout;
    }

    public final int getHotsoon() {
        return this.hotsoon;
    }

    public final int getRec() {
        return this.rec;
    }
}
