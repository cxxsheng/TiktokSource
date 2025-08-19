package com.ss.android.ugc.aweme.aigc.model.monitor;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCEstimateTime implements Serializable {

    @SerializedName("query_timestamp")
    public final Long queryTimeStamp;

    @SerializedName("waiting_time")
    public final Long waitingTime;

    public final AIGCEstimateTime copy(Long l, Long l2) {
        return new AIGCEstimateTime(l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCEstimateTime)) {
            return false;
        }
        AIGCEstimateTime aIGCEstimateTime = (AIGCEstimateTime) obj;
        return Intrinsics.areEqual(this.queryTimeStamp, aIGCEstimateTime.queryTimeStamp) && Intrinsics.areEqual(this.waitingTime, aIGCEstimateTime.waitingTime);
    }

    public int hashCode() {
        Long l = this.queryTimeStamp;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.waitingTime;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCEstimateTime(queryTimeStamp=");
        sb.append(this.queryTimeStamp);
        sb.append(", waitingTime=");
        sb.append(this.waitingTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getQueryTimeStamp() {
        return this.queryTimeStamp;
    }

    public final Long getWaitingTime() {
        return this.waitingTime;
    }

    public AIGCEstimateTime() {
        this(null, null);
    }

    public AIGCEstimateTime(Long l, Long l2) {
        this.queryTimeStamp = l;
        this.waitingTime = l2;
    }
}
