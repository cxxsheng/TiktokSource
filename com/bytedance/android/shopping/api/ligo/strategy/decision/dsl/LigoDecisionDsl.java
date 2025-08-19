package com.bytedance.android.shopping.api.ligo.strategy.decision.dsl;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LigoDecisionDsl {

    @SerializedName("service")
    public final String LIZ;

    @SerializedName("action")
    public final String LIZIZ;

    @SerializedName("params")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LigoDecisionDsl)) {
            return false;
        }
        LigoDecisionDsl ligoDecisionDsl = (LigoDecisionDsl) obj;
        return Intrinsics.areEqual(this.LIZ, ligoDecisionDsl.LIZ) && Intrinsics.areEqual(this.LIZIZ, ligoDecisionDsl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, ligoDecisionDsl.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LigoDecisionDsl(service=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAction() {
        return this.LIZIZ;
    }

    public final String getParams() {
        return this.LIZJ;
    }

    public final String getService() {
        return this.LIZ;
    }

    public LigoDecisionDsl(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
