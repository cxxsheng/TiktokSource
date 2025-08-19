package com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RuleConfigs implements Serializable {

    @SerializedName("rules")
    public final List<CheckRuleConfig> ruleConfigs;

    public final RuleConfigs copy(List<CheckRuleConfig> list) {
        return new RuleConfigs(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RuleConfigs) && Intrinsics.areEqual(this.ruleConfigs, ((RuleConfigs) obj).ruleConfigs);
    }

    public int hashCode() {
        List<CheckRuleConfig> list = this.ruleConfigs;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RuleConfigs(ruleConfigs=");
        sb.append(this.ruleConfigs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CheckRuleConfig> getRuleConfigs() {
        return this.ruleConfigs;
    }

    public RuleConfigs() {
        this(null);
    }

    public RuleConfigs(List<CheckRuleConfig> list) {
        this.ruleConfigs = list;
    }
}
