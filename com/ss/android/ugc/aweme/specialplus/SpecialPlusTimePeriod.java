package com.ss.android.ugc.aweme.specialplus;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class SpecialPlusTimePeriod {

    @SerializedName("start_time")
    public long start = -1;

    @SerializedName("end_time")
    public long end = -1;

    public final long getEnd() {
        return this.end;
    }

    public final long getStart() {
        return this.start;
    }

    public final void setEnd(long j) {
        this.end = j;
    }

    public final void setStart(long j) {
        this.start = j;
    }
}
