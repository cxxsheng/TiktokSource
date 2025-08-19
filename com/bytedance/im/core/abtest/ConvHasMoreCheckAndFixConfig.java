package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public final class ConvHasMoreCheckAndFixConfig {

    @SerializedName("enable_monitor")
    public final boolean LIZ;

    @SerializedName("enable_fix")
    public final boolean LIZIZ;

    @SerializedName("check_interval")
    public final long LIZJ;

    @SerializedName("fix_interval")
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConvHasMoreCheckAndFixConfig) {
            return CheckNpe.checkEqual(((ConvHasMoreCheckAndFixConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConvHasMoreCheckAndFixConfig:%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public ConvHasMoreCheckAndFixConfig() {
        this(false, false, TimeUnit.HOURS.toMillis(24L), TimeUnit.HOURS.toMillis(6L));
    }

    public ConvHasMoreCheckAndFixConfig(boolean z, boolean z2, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
