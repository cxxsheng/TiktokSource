package com.ss.android.ugc.aweme.draw.model;

import X.C19O9;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DrawTaskData implements Serializable {
    public static final C19O9 Companion = new Object() { // from class: X.19O9
    };
    public boolean isCompleted;

    @SerializedName("reward_amount")
    public final Integer rewardAmount;

    @SerializedName("task_extra")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String taskExtra;

    @SerializedName("task_id")
    public final Integer taskId;

    @SerializedName("task_key")
    public final String taskKey;

    public final DrawTaskData copy(Integer num, String str, Integer num2, String str2, boolean z) {
        return new DrawTaskData(num, str, num2, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawTaskData)) {
            return false;
        }
        DrawTaskData drawTaskData = (DrawTaskData) obj;
        return Intrinsics.areEqual(this.taskId, drawTaskData.taskId) && Intrinsics.areEqual(this.taskKey, drawTaskData.taskKey) && Intrinsics.areEqual(this.rewardAmount, drawTaskData.rewardAmount) && Intrinsics.areEqual(this.taskExtra, drawTaskData.taskExtra) && this.isCompleted == drawTaskData.isCompleted;
    }

    public int hashCode() {
        Integer num = this.taskId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.taskKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.rewardAmount;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.taskExtra;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isCompleted ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawTaskData(taskId=");
        sb.append(this.taskId);
        sb.append(", taskKey=");
        sb.append(this.taskKey);
        sb.append(", rewardAmount=");
        sb.append(this.rewardAmount);
        sb.append(", taskExtra=");
        sb.append(this.taskExtra);
        sb.append(", isCompleted=");
        sb.append(this.isCompleted);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getRewardAmount() {
        return this.rewardAmount;
    }

    public final String getTaskExtra() {
        return this.taskExtra;
    }

    public final Integer getTaskId() {
        return this.taskId;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public DrawTaskData() {
        this(0, null, 0, null, false);
    }

    public final boolean isStayTimeTask() {
        Integer num = this.taskId;
        if (num != null && num.intValue() == 150051) {
            return true;
        }
        return false;
    }

    public final boolean isUpSlipTask() {
        Integer num = this.taskId;
        if (num != null && num.intValue() == 150070) {
            return true;
        }
        return false;
    }

    public final void setCompleted(boolean z) {
        this.isCompleted = z;
    }

    public DrawTaskData(Integer num, String str, Integer num2, String str2, boolean z) {
        this.taskId = num;
        this.taskKey = str;
        this.rewardAmount = num2;
        this.taskExtra = str2;
        this.isCompleted = z;
    }
}
