package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinCountDownTask {

    @SerializedName("has_next")
    public final boolean hasNext;

    @SerializedName("next_cycle_time")
    public final Long nextCycleTime;

    @SerializedName("next_token")
    public final String nextToken;

    @SerializedName("task_id")
    public final String taskId;

    public final CoinCountDownTask copy(String str, String str2, Long l, boolean z) {
        return new CoinCountDownTask(str, str2, l, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinCountDownTask)) {
            return false;
        }
        CoinCountDownTask coinCountDownTask = (CoinCountDownTask) obj;
        return Intrinsics.areEqual(this.taskId, coinCountDownTask.taskId) && Intrinsics.areEqual(this.nextToken, coinCountDownTask.nextToken) && Intrinsics.areEqual(this.nextCycleTime, coinCountDownTask.nextCycleTime) && this.hasNext == coinCountDownTask.hasNext;
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nextToken;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.nextCycleTime;
        return ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31) + (this.hasNext ? 1231 : 1237);
    }

    public final boolean getHasNext() {
        return this.hasNext;
    }

    public final Long getNextCycleTime() {
        return this.nextCycleTime;
    }

    public final String getNextToken() {
        return this.nextToken;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public CoinCountDownTask() {
        this(null, null, 0L, false);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinCountVideoTask(taskId=");
        sb.append(this.taskId);
        sb.append(", nextToken=");
        sb.append(this.nextToken);
        sb.append(", nextCycleTime=");
        sb.append(this.nextCycleTime);
        sb.append(", hasNext=");
        sb.append(this.hasNext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CoinCountDownTask(String str, String str2, Long l, boolean z) {
        this.taskId = str;
        this.nextToken = str2;
        this.nextCycleTime = l;
        this.hasNext = z;
    }
}
