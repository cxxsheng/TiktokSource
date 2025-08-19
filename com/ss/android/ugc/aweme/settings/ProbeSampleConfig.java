package com.ss.android.ugc.aweme.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ProbeSampleConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("probe_type")
    public final int probeType;

    @SerializedName("rate")
    public final int rate;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.probeType), Boolean.valueOf(this.enable), Integer.valueOf(this.rate)};
    }

    public final ProbeSampleConfig copy(int i, boolean z, int i2) {
        return new ProbeSampleConfig(i, z, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProbeSampleConfig) {
            return CheckNpe.checkEqual(((ProbeSampleConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ProbeSampleConfig:%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getProbeType() {
        return this.probeType;
    }

    public final int getRate() {
        return this.rate;
    }

    public ProbeSampleConfig() {
        this(-1, false, 100);
    }

    public ProbeSampleConfig(int i, boolean z, int i2) {
        this.probeType = i;
        this.enable = z;
        this.rate = i2;
    }
}
