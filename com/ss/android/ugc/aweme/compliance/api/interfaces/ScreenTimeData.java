package com.ss.android.ugc.aweme.compliance.api.interfaces;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes22.dex */
public final class ScreenTimeData {

    @SerializedName("time_for_weekday")
    public final int timeForWeekday;

    @SerializedName("time_for_weekend")
    public final int timeForWeekend;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.timeForWeekday), Integer.valueOf(this.timeForWeekend)};
    }

    public final ScreenTimeData copy(int i, int i2) {
        return new ScreenTimeData(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScreenTimeData) {
            return CheckNpe.checkEqual(((ScreenTimeData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ScreenTimeData:%s,%s", getObjects());
    }

    public final int getTimeForWeekday() {
        return this.timeForWeekday;
    }

    public final int getTimeForWeekend() {
        return this.timeForWeekend;
    }

    public ScreenTimeData() {
        this(40, 40);
    }

    public ScreenTimeData(int i, int i2) {
        this.timeForWeekday = i;
        this.timeForWeekend = i2;
    }
}
