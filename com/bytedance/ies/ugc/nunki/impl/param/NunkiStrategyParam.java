package com.bytedance.ies.ugc.nunki.impl.param;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NunkiStrategyParam {

    @SerializedName("conds")
    public final List<NunkiStrategyRule> conditions;

    @SerializedName("condsid")
    public final Integer conditionsID;

    @SerializedName("strategies")
    public final List<String> strategies;

    public final NunkiStrategyParam copy(List<String> list, List<NunkiStrategyRule> list2, Integer num) {
        return new NunkiStrategyParam(list, list2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NunkiStrategyParam)) {
            return false;
        }
        NunkiStrategyParam nunkiStrategyParam = (NunkiStrategyParam) obj;
        return Intrinsics.areEqual(this.strategies, nunkiStrategyParam.strategies) && Intrinsics.areEqual(this.conditions, nunkiStrategyParam.conditions) && Intrinsics.areEqual(this.conditionsID, nunkiStrategyParam.conditionsID);
    }

    public int hashCode() {
        List<String> list = this.strategies;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<NunkiStrategyRule> list2 = this.conditions;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.conditionsID;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NunkiStrategyParam(strategies=");
        sb.append(this.strategies);
        sb.append(", conditions=");
        sb.append(this.conditions);
        sb.append(", conditionsID=");
        sb.append(this.conditionsID);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NunkiStrategyRule> getConditions() {
        return this.conditions;
    }

    public final Integer getConditionsID() {
        return this.conditionsID;
    }

    public final List<String> getStrategies() {
        return this.strategies;
    }

    public NunkiStrategyParam() {
        this(null, null, 0);
    }

    public NunkiStrategyParam(List<String> list, List<NunkiStrategyRule> list2, Integer num) {
        this.strategies = list;
        this.conditions = list2;
        this.conditionsID = num;
    }
}
