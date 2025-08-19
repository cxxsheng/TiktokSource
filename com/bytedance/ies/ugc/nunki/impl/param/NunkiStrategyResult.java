package com.bytedance.ies.ugc.nunki.impl.param;

import com.bytedance.ies.ugc.nunki.impl.schedule.NunkiScheduleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NunkiStrategyResult {

    @SerializedName("sched")
    public final String scheduler;

    @SerializedName("val")
    public final Integer value;

    public final NunkiStrategyResult copy(String str, Integer num) {
        return new NunkiStrategyResult(str, num);
    }

    public int hashCode() {
        String str = this.scheduler;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.value;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NunkiStrategyResult(scheduler=");
        sb.append(this.scheduler);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getScheduler() {
        return this.scheduler;
    }

    public final Integer getValue() {
        return this.value;
    }

    public NunkiStrategyResult() {
        this(NunkiScheduleType.DEFAULT.getType(), 0);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls, NunkiStrategyResult.class)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult");
        NunkiStrategyResult nunkiStrategyResult = (NunkiStrategyResult) obj;
        if (Intrinsics.areEqual(this.scheduler, nunkiStrategyResult.scheduler) && Intrinsics.areEqual(this.value, nunkiStrategyResult.value)) {
            return true;
        }
        return false;
    }

    public NunkiStrategyResult(String str, Integer num) {
        this.scheduler = str;
        this.value = num;
    }
}
