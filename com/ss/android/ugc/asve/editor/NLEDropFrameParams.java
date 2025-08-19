package com.ss.android.ugc.asve.editor;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class NLEDropFrameParams implements Serializable {

    @SerializedName("delay_time")
    public final long delayTime;

    @SerializedName("is_set_params")
    public final boolean isSetParams;

    @SerializedName("max_drop_count")
    public final int maxDropCount;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isSetParams), Long.valueOf(this.delayTime), Integer.valueOf(this.maxDropCount)};
    }

    public final NLEDropFrameParams copy(boolean z, long j, int i) {
        return new NLEDropFrameParams(z, j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NLEDropFrameParams) {
            return CheckNpe.checkEqual(((NLEDropFrameParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NLEDropFrameParams:%s,%s,%s", LIZ());
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final int getMaxDropCount() {
        return this.maxDropCount;
    }

    public final boolean isSetParams() {
        return this.isSetParams;
    }

    public NLEDropFrameParams() {
        this(false, 33333L, 2);
    }

    public NLEDropFrameParams(boolean z, long j, int i) {
        this.isSetParams = z;
        this.delayTime = j;
        this.maxDropCount = i;
    }
}
