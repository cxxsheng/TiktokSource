package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class LiveBackgroundOptConfig {

    @SerializedName("is_turn_on")
    public boolean LIZ;

    @SerializedName("timeout_duration")
    public long LIZIZ = 30;

    @SerializedName("link_with_timing_closed")
    public boolean LIZJ;

    public final boolean getLinkWithTimingClosed() {
        return this.LIZJ;
    }

    public final long getTimeoutDuration() {
        return this.LIZIZ;
    }

    public final boolean isTurnon() {
        return this.LIZ;
    }
}
