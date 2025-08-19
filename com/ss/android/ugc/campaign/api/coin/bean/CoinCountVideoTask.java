package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinCountVideoTask {

    @SerializedName("has_next")
    public final boolean hasNext;

    @SerializedName("next_cycle_cnt")
    public final Integer nextCycleCnt;

    @SerializedName("next_token")
    public final String nextToken;

    @SerializedName("task_id")
    public final String taskId;

    public final CoinCountVideoTask copy(String str, String str2, Integer num, boolean z) {
        return new CoinCountVideoTask(str, str2, num, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinCountVideoTask)) {
            return false;
        }
        CoinCountVideoTask coinCountVideoTask = (CoinCountVideoTask) obj;
        return Intrinsics.areEqual(this.taskId, coinCountVideoTask.taskId) && Intrinsics.areEqual(this.nextToken, coinCountVideoTask.nextToken) && Intrinsics.areEqual(this.nextCycleCnt, coinCountVideoTask.nextCycleCnt) && this.hasNext == coinCountVideoTask.hasNext;
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nextToken;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.nextCycleCnt;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + (this.hasNext ? 1231 : 1237);
    }

    public final boolean getHasNext() {
        return this.hasNext;
    }

    public final Integer getNextCycleCnt() {
        return this.nextCycleCnt;
    }

    public final String getNextToken() {
        return this.nextToken;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public CoinCountVideoTask() {
        this(null, null, 1, false);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinCountVideoTask(taskId=");
        sb.append(this.taskId);
        sb.append(", nextToken=");
        sb.append(this.nextToken);
        sb.append(", nextCycleCnt=");
        sb.append(this.nextCycleCnt);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CoinCountVideoTask(String str, String str2, Integer num, boolean z) {
        this.taskId = str;
        this.nextToken = str2;
        this.nextCycleCnt = num;
        this.hasNext = z;
    }
}
