package com.bytedance.android.xr.xrsdk_api.business;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RtcAckResponse {

    @SerializedName("interval")
    public long interval;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.interval)};
    }

    public final RtcAckResponse copy(long j) {
        return new RtcAckResponse(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RtcAckResponse) {
            return CheckNpe.checkEqual(((RtcAckResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RtcAckResponse:%s", getObjects());
    }

    public final long getInterval() {
        return this.interval;
    }

    public RtcAckResponse() {
        this(0L);
    }

    public final void setInterval(long j) {
        this.interval = j;
    }

    public RtcAckResponse(long j) {
        this.interval = j;
    }
}
