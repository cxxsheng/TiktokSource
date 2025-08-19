package com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EventRangeDsl {

    @SerializedName("start")
    public List<String> LIZ;

    @SerializedName("end")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventRangeDsl)) {
            return false;
        }
        EventRangeDsl eventRangeDsl = (EventRangeDsl) obj;
        return Intrinsics.areEqual(this.LIZ, eventRangeDsl.LIZ) && Intrinsics.areEqual(this.LIZIZ, eventRangeDsl.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventRangeDsl(start=");
        sb.append(this.LIZ);
        sb.append(", end=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getEnd() {
        return this.LIZIZ;
    }

    public final List<String> getStart() {
        return this.LIZ;
    }

    public EventRangeDsl() {
        this(null, null);
    }

    public EventRangeDsl(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
