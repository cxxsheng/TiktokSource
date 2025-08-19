package com.ss.android.ugc.aweme.virgo.biz;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Rule implements Serializable {

    @SerializedName("timing_list")
    public final List<Timing> timingList;

    public final Rule copy(List<Timing> list) {
        return new Rule(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Rule) && Intrinsics.areEqual(this.timingList, ((Rule) obj).timingList);
    }

    public int hashCode() {
        List<Timing> list = this.timingList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rule(timingList=");
        sb.append(this.timingList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Timing> getTimingList() {
        return this.timingList;
    }

    public Rule() {
        this(null);
    }

    public Rule(List<Timing> list) {
        this.timingList = list;
    }
}
