package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CheckAliveRequset {

    @SerializedName("room_id")
    public final long roomId;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.roomId)};
    }

    public final CheckAliveRequset copy(long j) {
        return new CheckAliveRequset(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckAliveRequset) {
            return CheckNpe.checkEqual(((CheckAliveRequset) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CheckAliveRequset:%s", getObjects());
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public CheckAliveRequset() {
        this(0L);
    }

    public CheckAliveRequset(long j) {
        this.roomId = j;
    }
}
