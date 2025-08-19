package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class Countdown {

    @SerializedName("current_time")
    public final long currentTme;

    @SerializedName("end_time")
    public final long endTime;

    public final long getCurrentTme() {
        return this.currentTme;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public Countdown() {
        this(0L, 0L);
    }

    public Countdown(long j, long j2) {
        this.currentTme = j;
        this.endTime = j2;
    }
}
