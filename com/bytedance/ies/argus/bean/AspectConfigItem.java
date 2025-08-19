package com.bytedance.ies.argus.bean;

import X.C1524080ped;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AspectConfigItem {

    @SerializedName("switch")
    public final int LIZ;

    @SerializedName("async")
    public final Boolean LIZIZ;

    @SerializedName("rules")
    public final Map<String, C1524080ped> LIZJ;
    public List<C1524080ped> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AspectConfigItem)) {
            return false;
        }
        AspectConfigItem aspectConfigItem = (AspectConfigItem) obj;
        return this.LIZ == aspectConfigItem.LIZ && Intrinsics.areEqual(this.LIZIZ, aspectConfigItem.LIZIZ) && Intrinsics.areEqual(this.LIZJ, aspectConfigItem.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, C1524080ped> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AspectConfigItem(switch=");
        sb.append(this.LIZ);
        sb.append(", async=");
        sb.append(this.LIZIZ);
        sb.append(", rawRules=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public enum StrategyRuleType {
        CLIENT("client"),
        TTM("ttm"),
        UNSET("unset");

        public final String str;

        public final String getStr() {
            return this.str;
        }

        StrategyRuleType(String str) {
            this.str = str;
        }
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, C1524080ped> LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public AspectConfigItem() {
        this(2, null, null);
    }

    public AspectConfigItem(int i, Boolean bool, Map<String, C1524080ped> map) {
        this.LIZ = i;
        this.LIZIZ = bool;
        this.LIZJ = map;
        this.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    }
}
