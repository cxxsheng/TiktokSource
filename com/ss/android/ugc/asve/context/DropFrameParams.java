package com.ss.android.ugc.asve.context;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DropFrameParams implements Serializable {

    @SerializedName("delay_time")
    public final long delayTime;

    @SerializedName("is_set_params")
    public final boolean isSetParams;

    @SerializedName("max_drop_count")
    public final long maxDropCount;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isSetParams), Long.valueOf(this.delayTime), Long.valueOf(this.maxDropCount)};
    }

    public final DropFrameParams copy(boolean z, long j, long j2) {
        return new DropFrameParams(z, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DropFrameParams) {
            return CheckNpe.checkEqual(((DropFrameParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DropFrameParams:%s,%s,%s", getObjects());
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final long getMaxDropCount() {
        return this.maxDropCount;
    }

    public final boolean isSetParams() {
        return this.isSetParams;
    }

    public DropFrameParams() {
        this(false, 33333L, 16L);
    }

    public DropFrameParams(boolean z, long j, long j2) {
        this.isSetParams = z;
        this.delayTime = j;
        this.maxDropCount = j2;
    }
}
