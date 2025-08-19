package com.ss.android.ugc.aweme.lancet.pad;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class PadBoostConfig {

    @SerializedName("cpu_factor")
    public final float cpuFactor;

    @SerializedName("gpu_factor")
    public final float gpuFactor;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.cpuFactor), Float.valueOf(this.gpuFactor)};
    }

    public final PadBoostConfig copy(float f, float f2) {
        return new PadBoostConfig(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PadBoostConfig) {
            return CheckNpe.checkEqual(((PadBoostConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PadBoostConfig:%s,%s", getObjects());
    }

    public final float getCpuFactor() {
        return this.cpuFactor;
    }

    public final float getGpuFactor() {
        return this.gpuFactor;
    }

    public PadBoostConfig(float f, float f2) {
        this.cpuFactor = f;
        this.gpuFactor = f2;
    }
}
