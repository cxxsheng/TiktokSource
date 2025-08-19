package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EffectTime {

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("start_time")
    public long startTime;

    public final EffectTime copy(long j, long j2) {
        return new EffectTime(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectTime)) {
            return false;
        }
        EffectTime effectTime = (EffectTime) obj;
        return this.startTime == effectTime.startTime && this.endTime == effectTime.endTime;
    }

    public int hashCode() {
        long j = this.startTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.endTime;
        return i + ((int) ((j2 >>> 32) ^ j2));
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public EffectTime() {
        this(0L, 0L);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ResourceMaterialKt.getFormatTime(this.startTime));
        sb.append('~');
        sb.append(ResourceMaterialKt.getFormatTime(this.endTime));
        return StringBuilderCache.release(sb);
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final boolean contains(long j) {
        long j2 = this.startTime;
        if (j > this.endTime || j2 > j) {
            return false;
        }
        return true;
    }

    public final boolean hasCoincidenceWithMe(EffectTime another) {
        Intrinsics.checkNotNullParameter(another, "another");
        if (Intrinsics.areEqual(another, this)) {
            return false;
        }
        if (!contains(another.startTime) && !another.contains(this.startTime)) {
            return false;
        }
        return true;
    }

    public EffectTime(long j, long j2) {
        this.startTime = j;
        this.endTime = j2;
    }
}
