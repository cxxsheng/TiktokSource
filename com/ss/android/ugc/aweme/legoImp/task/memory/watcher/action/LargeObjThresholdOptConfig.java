package com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class LargeObjThresholdOptConfig {

    @SerializedName("high_threshold")
    public int highThreshold;

    @SerializedName("low_threshold")
    public int lowThreshold;

    @SerializedName("normal_threshold")
    public int normalThreshold;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.lowThreshold), Integer.valueOf(this.normalThreshold), Integer.valueOf(this.highThreshold)};
    }

    public final LargeObjThresholdOptConfig copy(int i, int i2, int i3) {
        return new LargeObjThresholdOptConfig(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LargeObjThresholdOptConfig) {
            return CheckNpe.checkEqual(((LargeObjThresholdOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LargeObjThresholdOptConfig:%s,%s,%s", getObjects());
    }

    public final int getHighThreshold() {
        return this.highThreshold;
    }

    public final int getLowThreshold() {
        return this.lowThreshold;
    }

    public final int getNormalThreshold() {
        return this.normalThreshold;
    }

    public LargeObjThresholdOptConfig() {
        this(-1, -1, -1);
    }

    public final void setHighThreshold(int i) {
        this.highThreshold = i;
    }

    public final void setLowThreshold(int i) {
        this.lowThreshold = i;
    }

    public final void setNormalThreshold(int i) {
        this.normalThreshold = i;
    }

    public LargeObjThresholdOptConfig(int i, int i2, int i3) {
        this.lowThreshold = i;
        this.normalThreshold = i2;
        this.highThreshold = i3;
    }
}
