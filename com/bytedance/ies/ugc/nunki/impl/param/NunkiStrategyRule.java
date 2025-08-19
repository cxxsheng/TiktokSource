package com.bytedance.ies.ugc.nunki.impl.param;

import com.bytedance.ies.ugc.nunki.impl.schedule.NunkiScheduleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NunkiStrategyRule {

    @SerializedName("cond")
    public final List<NunkiStrategyCondition> conditions;

    @SerializedName("res")
    public final NunkiStrategyResult result;

    public final NunkiStrategyRule copy(List<NunkiStrategyCondition> list, NunkiStrategyResult nunkiStrategyResult) {
        return new NunkiStrategyRule(list, nunkiStrategyResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NunkiStrategyRule)) {
            return false;
        }
        NunkiStrategyRule nunkiStrategyRule = (NunkiStrategyRule) obj;
        return Intrinsics.areEqual(this.conditions, nunkiStrategyRule.conditions) && Intrinsics.areEqual(this.result, nunkiStrategyRule.result);
    }

    public int hashCode() {
        List<NunkiStrategyCondition> list = this.conditions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        NunkiStrategyResult nunkiStrategyResult = this.result;
        return iHashCode + (nunkiStrategyResult != null ? nunkiStrategyResult.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NunkiStrategyRule(conditions=");
        sb.append(this.conditions);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NunkiStrategyCondition> getConditions() {
        return this.conditions;
    }

    public final NunkiStrategyResult getResult() {
        return this.result;
    }

    public NunkiStrategyRule() {
        this(CollectionsKt__CollectionsKt.arrayListOf(new NunkiStrategyCondition("nunki_default_feature", "=", "0", "STRING")), new NunkiStrategyResult(NunkiScheduleType.DEFAULT.getType(), 0));
    }

    public NunkiStrategyRule(List<NunkiStrategyCondition> list, NunkiStrategyResult nunkiStrategyResult) {
        this.conditions = list;
        this.result = nunkiStrategyResult;
    }
}
