package com.ss.android.ugc.aweme.account.business.popview;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FrequencyOptConfig {

    @SerializedName("max_limits")
    public final int maxLimits;

    @SerializedName("reset_period")
    public final int resetPeriod;

    @SerializedName("show_end_hour")
    public final int showEndHour;

    @SerializedName("show_frequency")
    public final int showFrequency;

    @SerializedName("show_start_hour")
    public final int showStartHour;

    @SerializedName("update_hour")
    public final int updateHour;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.updateHour), Integer.valueOf(this.maxLimits), Integer.valueOf(this.showFrequency), Integer.valueOf(this.resetPeriod), Integer.valueOf(this.showStartHour), Integer.valueOf(this.showEndHour)};
    }

    public final FrequencyOptConfig copy(int i, int i2, int i3, int i4, int i5, int i6) {
        return new FrequencyOptConfig(i, i2, i3, i4, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FrequencyOptConfig) {
            return CheckNpe.checkEqual(((FrequencyOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FrequencyOptConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getMaxLimits() {
        return this.maxLimits;
    }

    public final int getResetPeriod() {
        return this.resetPeriod;
    }

    public final int getShowEndHour() {
        return this.showEndHour;
    }

    public final int getShowFrequency() {
        return this.showFrequency;
    }

    public final int getShowStartHour() {
        return this.showStartHour;
    }

    public final int getUpdateHour() {
        return this.updateHour;
    }

    public FrequencyOptConfig() {
        this(20, 6, 3, -1, 20, 2);
    }

    public FrequencyOptConfig(int i, int i2, int i3, int i4, int i5, int i6) {
        this.updateHour = i;
        this.maxLimits = i2;
        this.showFrequency = i3;
        this.resetPeriod = i4;
        this.showStartHour = i5;
        this.showEndHour = i6;
    }
}
