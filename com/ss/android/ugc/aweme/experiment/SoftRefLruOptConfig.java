package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class SoftRefLruOptConfig {

    @SerializedName("epoch")
    public int epoch;

    @SerializedName("interval")
    public int interval;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.interval), Integer.valueOf(this.epoch)};
    }

    public final SoftRefLruOptConfig copy(int i, int i2) {
        return new SoftRefLruOptConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SoftRefLruOptConfig) {
            return CheckNpe.checkEqual(((SoftRefLruOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SoftRefLruOptConfig:%s,%s", getObjects());
    }

    public final int getEpoch() {
        return this.epoch;
    }

    public final int getInterval() {
        return this.interval;
    }

    public SoftRefLruOptConfig() {
        this(0, 0);
    }

    public final void setEpoch(int i) {
        this.epoch = i;
    }

    public final void setInterval(int i) {
        this.interval = i;
    }

    public SoftRefLruOptConfig(int i, int i2) {
        this.interval = i;
        this.epoch = i2;
    }
}
