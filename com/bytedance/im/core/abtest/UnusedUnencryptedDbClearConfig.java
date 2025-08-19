package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class UnusedUnencryptedDbClearConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UnusedUnencryptedDbClearConfig) {
            return CheckNpe.checkEqual(((UnusedUnencryptedDbClearConfig) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnusedUnencryptedDbClearConfig:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public UnusedUnencryptedDbClearConfig() {
        this(false, TimeUnit.SECONDS.toMillis(30L));
    }

    public UnusedUnencryptedDbClearConfig(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
