package com.ss.android.ugc.aweme.services.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes19.dex */
public final class EffectPathCameraWidgetGuideFrequencySettings {

    @SerializedName("interval_days")
    public final int intervalDays;

    @SerializedName("max_count")
    public final int maxCount;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.intervalDays), Integer.valueOf(this.maxCount)};
    }

    public final EffectPathCameraWidgetGuideFrequencySettings copy(int i, int i2) {
        return new EffectPathCameraWidgetGuideFrequencySettings(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EffectPathCameraWidgetGuideFrequencySettings) {
            return CheckNpe.checkEqual(((EffectPathCameraWidgetGuideFrequencySettings) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EffectPathCameraWidgetGuideFrequencySettings:%s,%s", getObjects());
    }

    public final int getIntervalDays() {
        return this.intervalDays;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public EffectPathCameraWidgetGuideFrequencySettings() {
        this(0, 0);
    }

    public EffectPathCameraWidgetGuideFrequencySettings(int i, int i2) {
        this.intervalDays = i;
        this.maxCount = i2;
    }
}
