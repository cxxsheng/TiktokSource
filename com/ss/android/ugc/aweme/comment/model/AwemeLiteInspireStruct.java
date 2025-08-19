package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AwemeLiteInspireStruct implements Serializable {

    @SerializedName("biz_code")
    public final Integer bizCode;

    @SerializedName("has_next")
    public final boolean hasNext;

    @SerializedName("reward_amount")
    public final int rewardAmount;

    @SerializedName("task_key")
    public final String taskKey;

    @SerializedName("toast")
    public final String toast;

    public final AwemeLiteInspireStruct copy(String str, Integer num, int i, String str2, boolean z) {
        return new AwemeLiteInspireStruct(str, num, i, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeLiteInspireStruct)) {
            return false;
        }
        AwemeLiteInspireStruct awemeLiteInspireStruct = (AwemeLiteInspireStruct) obj;
        return Intrinsics.areEqual(this.taskKey, awemeLiteInspireStruct.taskKey) && Intrinsics.areEqual(this.bizCode, awemeLiteInspireStruct.bizCode) && this.rewardAmount == awemeLiteInspireStruct.rewardAmount && Intrinsics.areEqual(this.toast, awemeLiteInspireStruct.toast) && this.hasNext == awemeLiteInspireStruct.hasNext;
    }

    public int hashCode() {
        String str = this.taskKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.bizCode;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.rewardAmount) * 31;
        String str2 = this.toast;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.hasNext ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeLiteInspireStruct(taskKey=");
        sb.append(this.taskKey);
        sb.append(", bizCode=");
        sb.append(this.bizCode);
        sb.append(", rewardAmount=");
        sb.append(this.rewardAmount);
        sb.append(", toast=");
        sb.append(this.toast);
        sb.append(", hasNext=");
        sb.append(this.hasNext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBizCode() {
        return this.bizCode;
    }

    public final boolean getHasNext() {
        return this.hasNext;
    }

    public final int getRewardAmount() {
        return this.rewardAmount;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final String getToast() {
        return this.toast;
    }

    public AwemeLiteInspireStruct() {
        this(null, null, -1, null, false);
    }

    public AwemeLiteInspireStruct(String str, Integer num, int i, String str2, boolean z) {
        this.taskKey = str;
        this.bizCode = num;
        this.rewardAmount = i;
        this.toast = str2;
        this.hasNext = z;
    }
}
