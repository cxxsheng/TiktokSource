package com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DecisionParamsPatternDsl {

    @SerializedName("key")
    public String LIZ;

    @SerializedName("value_pattern")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DecisionParamsPatternDsl)) {
            return false;
        }
        DecisionParamsPatternDsl decisionParamsPatternDsl = (DecisionParamsPatternDsl) obj;
        return Intrinsics.areEqual(this.LIZ, decisionParamsPatternDsl.LIZ) && Intrinsics.areEqual(this.LIZIZ, decisionParamsPatternDsl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecisionParamsPatternDsl(key=");
        sb.append(this.LIZ);
        sb.append(", valuePattern=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKey() {
        return this.LIZ;
    }

    public final String getValuePattern() {
        return this.LIZIZ;
    }

    public DecisionParamsPatternDsl() {
        this(null, null);
    }

    public DecisionParamsPatternDsl(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
