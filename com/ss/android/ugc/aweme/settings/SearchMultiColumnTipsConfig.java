package com.ss.android.ugc.aweme.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes20.dex */
public final class SearchMultiColumnTipsConfig {

    @SerializedName("interval_time")
    public final float intervalTime;

    @SerializedName("times")
    public final int times;

    @SerializedName("total_time")
    public final float totalTime;

    @SerializedName("type")
    public final int type;

    @SerializedName("version")
    public final int version;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.totalTime), Float.valueOf(this.intervalTime), Integer.valueOf(this.times), Integer.valueOf(this.type), Integer.valueOf(this.version)};
    }

    public final SearchMultiColumnTipsConfig copy(float f, float f2, int i, int i2, int i3) {
        return new SearchMultiColumnTipsConfig(f, f2, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchMultiColumnTipsConfig) {
            return CheckNpe.checkEqual(((SearchMultiColumnTipsConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchMultiColumnTipsConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final float getIntervalTime() {
        return this.intervalTime;
    }

    public final int getTimes() {
        return this.times;
    }

    public final float getTotalTime() {
        return this.totalTime;
    }

    public final int getType() {
        return this.type;
    }

    public final int getVersion() {
        return this.version;
    }

    public SearchMultiColumnTipsConfig() {
        this(1.0f, 0.017f, 10, 0, -1);
    }

    public SearchMultiColumnTipsConfig(float f, float f2, int i, int i2, int i3) {
        this.totalTime = f;
        this.intervalTime = f2;
        this.times = i;
        this.type = i2;
        this.version = i3;
    }
}
