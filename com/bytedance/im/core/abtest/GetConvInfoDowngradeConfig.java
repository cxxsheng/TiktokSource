package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class GetConvInfoDowngradeConfig {

    @SerializedName("range_less_200")
    public long LIZ;

    @SerializedName("range_200_500")
    public long LIZIZ;

    @SerializedName("range_500_1000")
    public long LIZJ;

    @SerializedName("range_1000_more")
    public long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GetConvInfoDowngradeConfig) {
            return CheckNpe.checkEqual(((GetConvInfoDowngradeConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetConvInfoDowngradeConfig:%s,%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public GetConvInfoDowngradeConfig() {
        this(0L, 0L, 0L, 0L);
    }

    public GetConvInfoDowngradeConfig(long j, long j2, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
    }
}
