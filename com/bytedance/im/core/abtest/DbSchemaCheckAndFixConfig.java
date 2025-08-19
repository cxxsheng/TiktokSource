package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class DbSchemaCheckAndFixConfig {

    @SerializedName("version")
    public final int LIZ;

    @SerializedName("interval")
    public final long LIZIZ;

    @SerializedName("delay")
    public final long LIZJ;

    @SerializedName("max_repair_count")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DbSchemaCheckAndFixConfig) {
            return CheckNpe.checkEqual(((DbSchemaCheckAndFixConfig) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DbSchemaCheckAndFixConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public DbSchemaCheckAndFixConfig() {
        this(0, Long.MAX_VALUE, Long.MAX_VALUE, 0);
    }

    public DbSchemaCheckAndFixConfig(int i, long j, long j2, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
    }
}
