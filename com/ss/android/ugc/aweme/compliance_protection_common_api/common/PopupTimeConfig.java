package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes22.dex */
public final class PopupTimeConfig implements Serializable {

    @SerializedName("end_time")
    public final int endTime;

    @SerializedName("show_freq")
    public final int showFreq;

    @SerializedName("start_time")
    public final int startTime;

    @SerializedName("strategy")
    public final int strategy;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.startTime), Integer.valueOf(this.endTime), Integer.valueOf(this.strategy), Integer.valueOf(this.showFreq)};
    }

    public final PopupTimeConfig copy(int i, int i2, int i3, int i4) {
        return new PopupTimeConfig(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PopupTimeConfig) {
            return CheckNpe.checkEqual(((PopupTimeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PopupTimeConfig:%s,%s,%s,%s", getObjects());
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final int getShowFreq() {
        return this.showFreq;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final int getStrategy() {
        return this.strategy;
    }

    public PopupTimeConfig() {
        this(0, 235959, 0, 0);
    }

    public PopupTimeConfig(int i, int i2, int i3, int i4) {
        this.startTime = i;
        this.endTime = i2;
        this.strategy = i3;
        this.showFreq = i4;
    }
}
