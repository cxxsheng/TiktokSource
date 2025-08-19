package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class ConvUseStartIndexConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("check_interval")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConvUseStartIndexConfig) {
            return CheckNpe.checkEqual(((ConvUseStartIndexConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConvUseStartIndexConfig:%s,%s", LIZ());
    }

    public ConvUseStartIndexConfig() {
        this(false, TimeUnit.DAYS.toMillis(1L));
    }

    public ConvUseStartIndexConfig(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
