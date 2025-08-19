package com.ss.android.ugc.aweme.virgo.biz;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class Strategy implements Serializable {
    public final String key;
    public final Rule rule;
    public final Task task;

    public final Strategy copy(String str, Rule rule, Task task) {
        return new Strategy(str, rule, task);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Strategy)) {
            return false;
        }
        Strategy strategy = (Strategy) obj;
        return Intrinsics.areEqual(this.key, strategy.key) && Intrinsics.areEqual(this.rule, strategy.rule) && Intrinsics.areEqual(this.task, strategy.task);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Rule rule = this.rule;
        int iHashCode2 = (iHashCode + (rule == null ? 0 : rule.hashCode())) * 31;
        Task task = this.task;
        return iHashCode2 + (task != null ? task.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Strategy(key=");
        sb.append(this.key);
        sb.append(", rule=");
        sb.append(this.rule);
        sb.append(", task=");
        sb.append(this.task);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKey() {
        return this.key;
    }

    public final Rule getRule() {
        return this.rule;
    }

    public final Task getTask() {
        return this.task;
    }

    public Strategy() {
        this(null, null, null);
    }

    public Strategy(String str, Rule rule, Task task) {
        this.key = str;
        this.rule = rule;
        this.task = task;
    }
}
