package com.ss.android.ugc.aweme.trade.goods.collectguide;

import X.C20827016Vd;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FrequencyInfo {
    public static final C20827016Vd Companion = new Object() { // from class: X.16Vd
    };

    @SerializedName("sort_rule_guide")
    public final SortRuleGuide sortRuleGuide;

    public final FrequencyInfo copy(SortRuleGuide sortRuleGuide) {
        return new FrequencyInfo(sortRuleGuide);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FrequencyInfo) && Intrinsics.areEqual(this.sortRuleGuide, ((FrequencyInfo) obj).sortRuleGuide);
    }

    public int hashCode() {
        SortRuleGuide sortRuleGuide = this.sortRuleGuide;
        if (sortRuleGuide == null) {
            return 0;
        }
        return sortRuleGuide.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequencyInfo(sortRuleGuide=");
        sb.append(this.sortRuleGuide);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SortRuleGuide getSortRuleGuide() {
        return this.sortRuleGuide;
    }

    public FrequencyInfo() {
        this(null);
    }

    public FrequencyInfo(SortRuleGuide sortRuleGuide) {
        this.sortRuleGuide = sortRuleGuide;
    }
}
