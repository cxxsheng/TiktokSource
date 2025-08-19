package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class KeepAliveResponse {

    @SerializedName("Interval")
    public final long Interval;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.Interval)};
    }

    public final KeepAliveResponse copy(long j) {
        return new KeepAliveResponse(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KeepAliveResponse) {
            return CheckNpe.checkEqual(((KeepAliveResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("KeepAliveResponse:%s", getObjects());
    }

    public final long getInterval() {
        return this.Interval;
    }

    public KeepAliveResponse() {
        this(5L);
    }

    public KeepAliveResponse(long j) {
        this.Interval = j;
    }
}
