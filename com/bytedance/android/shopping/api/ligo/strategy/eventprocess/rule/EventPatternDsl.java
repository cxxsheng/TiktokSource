package com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EventPatternDsl {

    @SerializedName("nodes")
    public List<EventNodePatternDsl> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EventPatternDsl) && Intrinsics.areEqual(this.LIZ, ((EventPatternDsl) obj).LIZ);
    }

    public final int hashCode() {
        List<EventNodePatternDsl> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventPatternDsl(nodes=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<EventNodePatternDsl> getNodes() {
        return this.LIZ;
    }

    public EventPatternDsl() {
        this(null);
    }

    public EventPatternDsl(List<EventNodePatternDsl> list) {
        this.LIZ = list;
    }
}
