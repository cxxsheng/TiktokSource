package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class DiskCleanAndRetryConfig {

    @SerializedName("max_retry_count")
    public final int LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DiskCleanAndRetryConfig) {
            return CheckNpe.checkEqual(((DiskCleanAndRetryConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiskCleanAndRetryConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public DiskCleanAndRetryConfig() {
        this(0, false);
    }

    public DiskCleanAndRetryConfig(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
