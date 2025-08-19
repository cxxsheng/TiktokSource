package com.ss.android.ugc.aweme.performance.brightness;

import X.C13KN;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class StrategyRule {
    public static final C13KN Companion = new Object() { // from class: X.13KN
    };

    @SerializedName("actions")
    public final Map<String, Object> actions;

    @SerializedName("conditions")
    public final Map<String, Object> conditions;

    @SerializedName("name")
    public final String name;

    public final StrategyRule copy(String str, Map<String, ? extends Object> conditions, Map<String, ? extends Object> actions) {
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        Intrinsics.checkNotNullParameter(actions, "actions");
        return new StrategyRule(str, conditions, actions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrategyRule)) {
            return false;
        }
        StrategyRule strategyRule = (StrategyRule) obj;
        return Intrinsics.areEqual(this.name, strategyRule.name) && Intrinsics.areEqual(this.conditions, strategyRule.conditions) && Intrinsics.areEqual(this.actions, strategyRule.actions);
    }

    public int hashCode() {
        String str = this.name;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.conditions.hashCode()) * 31) + this.actions.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyRule(name=");
        sb.append(this.name);
        sb.append(", conditions=");
        sb.append(this.conditions);
        sb.append(", actions=");
        sb.append(this.actions);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getActions() {
        return this.actions;
    }

    public final Map<String, Object> getConditions() {
        return this.conditions;
    }

    public final String getName() {
        return this.name;
    }

    public StrategyRule(String str, Map<String, ? extends Object> conditions, Map<String, ? extends Object> actions) {
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.name = str;
        this.conditions = conditions;
        this.actions = actions;
    }
}
