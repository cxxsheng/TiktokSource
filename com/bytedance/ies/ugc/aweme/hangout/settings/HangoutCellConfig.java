package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class HangoutCellConfig {

    @SerializedName("min_invisible_percent")
    public final float minInvisiblePercent;

    @SerializedName("min_report_time")
    public final float minReportTime;

    @SerializedName("min_visible_percent")
    public final float minVisiblePercent;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.minInvisiblePercent), Float.valueOf(this.minVisiblePercent), Float.valueOf(this.minReportTime)};
    }

    public final HangoutCellConfig copy(float f, float f2, float f3) {
        return new HangoutCellConfig(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HangoutCellConfig) {
            return CheckNpe.checkEqual(((HangoutCellConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HangoutCellConfig:%s,%s,%s", getObjects());
    }

    public final float getMinInvisiblePercent() {
        return this.minInvisiblePercent;
    }

    public final float getMinReportTime() {
        return this.minReportTime;
    }

    public final float getMinVisiblePercent() {
        return this.minVisiblePercent;
    }

    public HangoutCellConfig() {
        this(0.2f, 0.8f, 500.0f);
    }

    public HangoutCellConfig(float f, float f2, float f3) {
        this.minInvisiblePercent = f;
        this.minVisiblePercent = f2;
        this.minReportTime = f3;
    }
}
