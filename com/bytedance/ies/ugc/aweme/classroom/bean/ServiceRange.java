package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class ServiceRange implements Serializable {

    @SerializedName("from")
    public final long from;

    @SerializedName("to")
    public final long to;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.from), Long.valueOf(this.to)};
    }

    public final ServiceRange copy(long j, long j2) {
        return new ServiceRange(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ServiceRange) {
            return CheckNpe.checkEqual(((ServiceRange) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ServiceRange:%s,%s", getObjects());
    }

    public final long getFrom() {
        return this.from;
    }

    public final long getTo() {
        return this.to;
    }

    public ServiceRange() {
        this(0L, 0L);
    }

    public ServiceRange(long j, long j2) {
        this.from = j;
        this.to = j2;
    }
}
