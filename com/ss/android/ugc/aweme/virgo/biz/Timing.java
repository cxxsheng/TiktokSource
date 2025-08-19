package com.ss.android.ugc.aweme.virgo.biz;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class Timing implements Serializable {
    public final long delay;

    @SerializedName("end_delay_timing")
    public final String endDelayTiming;

    @SerializedName("end_frequency_timing")
    public final String endFrequencyTiming;
    public final int frequency;
    public final int priority;
    public final String timing;

    public final Timing copy(String str, long j, int i, String str2, String str3, int i2) {
        return new Timing(str, j, i, str2, str3, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timing)) {
            return false;
        }
        Timing timing = (Timing) obj;
        return Intrinsics.areEqual(this.timing, timing.timing) && this.delay == timing.delay && this.frequency == timing.frequency && Intrinsics.areEqual(this.endFrequencyTiming, timing.endFrequencyTiming) && Intrinsics.areEqual(this.endDelayTiming, timing.endDelayTiming) && this.priority == timing.priority;
    }

    public int hashCode() {
        String str = this.timing;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.delay;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.frequency) * 31;
        String str2 = this.endFrequencyTiming;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endDelayTiming;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.priority;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timing(timing=");
        sb.append(this.timing);
        sb.append(", delay=");
        sb.append(this.delay);
        sb.append(", frequency=");
        sb.append(this.frequency);
        sb.append(", endFrequencyTiming=");
        sb.append(this.endFrequencyTiming);
        sb.append(", endDelayTiming=");
        sb.append(this.endDelayTiming);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDelay() {
        return this.delay;
    }

    public final String getEndDelayTiming() {
        return this.endDelayTiming;
    }

    public final String getEndFrequencyTiming() {
        return this.endFrequencyTiming;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getTiming() {
        return this.timing;
    }

    public Timing() {
        this(null, 0L, 1, null, null, 0);
    }

    public Timing(String str, long j, int i, String str2, String str3, int i2) {
        this.timing = str;
        this.delay = j;
        this.frequency = i;
        this.endFrequencyTiming = str2;
        this.endDelayTiming = str3;
        this.priority = i2;
    }
}
