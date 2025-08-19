package com.bytedance.ies.ugc.nunki.impl.param.v2;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NunkiStrategyRuleV2 {

    @SerializedName("cond")
    public final String conditions;

    @SerializedName("res")
    public final String result;

    public final NunkiStrategyRuleV2 copy(String str, String str2) {
        return new NunkiStrategyRuleV2(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NunkiStrategyRuleV2)) {
            return false;
        }
        NunkiStrategyRuleV2 nunkiStrategyRuleV2 = (NunkiStrategyRuleV2) obj;
        return Intrinsics.areEqual(this.conditions, nunkiStrategyRuleV2.conditions) && Intrinsics.areEqual(this.result, nunkiStrategyRuleV2.result);
    }

    public int hashCode() {
        String str = this.conditions;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.result;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NunkiStrategyRuleV2(conditions=");
        sb.append(this.conditions);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConditions() {
        return this.conditions;
    }

    public final String getResult() {
        return this.result;
    }

    public NunkiStrategyRuleV2() {
        this("cid_0", "rid_0");
    }

    public NunkiStrategyRuleV2(String str, String str2) {
        this.conditions = str;
        this.result = str2;
    }
}
