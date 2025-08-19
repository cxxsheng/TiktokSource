package com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class EventProcessRangeDsl {

    @SerializedName("type")
    public int LIZ;

    @SerializedName("time_range")
    public long LIZIZ;

    @SerializedName("sample_range")
    public int LIZJ;

    @SerializedName("event_range")
    public EventRangeDsl LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventProcessRangeDsl)) {
            return false;
        }
        EventProcessRangeDsl eventProcessRangeDsl = (EventProcessRangeDsl) obj;
        return this.LIZ == eventProcessRangeDsl.LIZ && this.LIZIZ == eventProcessRangeDsl.LIZIZ && this.LIZJ == eventProcessRangeDsl.LIZJ && Intrinsics.areEqual(this.LIZLLL, eventProcessRangeDsl.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31;
        EventRangeDsl eventRangeDsl = this.LIZLLL;
        return i2 + (eventRangeDsl == null ? 0 : eventRangeDsl.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventProcessRangeDsl(type=");
        sb.append(this.LIZ);
        sb.append(", timeRange=");
        sb.append(this.LIZIZ);
        sb.append(", sampleRange=");
        sb.append(this.LIZJ);
        sb.append(", eventRange=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EventRangeDsl getEventRange() {
        return this.LIZLLL;
    }

    public final int getSampleRange() {
        return this.LIZJ;
    }

    public final long getTimeRange() {
        return this.LIZIZ;
    }

    public final int getType() {
        return this.LIZ;
    }

    public EventProcessRangeDsl() {
        this(0, 0L, 0, null);
    }

    public EventProcessRangeDsl(int i, long j, int i2, EventRangeDsl eventRangeDsl) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = eventRangeDsl;
    }
}
