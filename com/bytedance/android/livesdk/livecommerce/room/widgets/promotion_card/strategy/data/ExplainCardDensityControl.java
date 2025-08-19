package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class ExplainCardDensityControl implements Serializable {

    @SerializedName("exposure_time")
    public final long exposureTimeThreshold;

    @SerializedName("judgement_cycle")
    public final long timeCycleDuration;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.timeCycleDuration), Long.valueOf(this.exposureTimeThreshold)};
    }

    public final ExplainCardDensityControl copy(long j, long j2) {
        return new ExplainCardDensityControl(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExplainCardDensityControl) {
            return CheckNpe.checkEqual(((ExplainCardDensityControl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ExplainCardDensityControl:%s,%s", LIZ());
    }

    public final long getExposureTimeThreshold() {
        return this.exposureTimeThreshold;
    }

    public final long getTimeCycleDuration() {
        return this.timeCycleDuration;
    }

    public ExplainCardDensityControl() {
        this(0L, 0L);
    }

    public ExplainCardDensityControl(long j, long j2) {
        this.timeCycleDuration = j;
        this.exposureTimeThreshold = j2;
    }
}
