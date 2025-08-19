package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FixVersionUpdateConfig {

    @SerializedName("isEnableFixAsyncVersionUpdate")
    public final boolean LIZ;

    @SerializedName("isEnableFixSyncVersionUpdate")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FixVersionUpdateConfig) {
            return CheckNpe.checkEqual(((FixVersionUpdateConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FixVersionUpdateConfig:%s,%s", LIZ());
    }

    public FixVersionUpdateConfig() {
        this(false, false);
    }

    public FixVersionUpdateConfig(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
