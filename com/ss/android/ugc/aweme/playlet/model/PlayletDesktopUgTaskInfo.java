package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class PlayletDesktopUgTaskInfo implements Serializable {

    @SerializedName("reward_amount")
    public long rewardAmount;

    @SerializedName("receive_reward_text")
    public String rewardText;

    @SerializedName("reward_unit")
    public String rewardUnit;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("task_status")
    public int taskStatus;

    public final long getRewardAmount() {
        return this.rewardAmount;
    }

    public final String getRewardText() {
        return this.rewardText;
    }

    public final String getRewardUnit() {
        return this.rewardUnit;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final void setRewardAmount(long j) {
        this.rewardAmount = j;
    }

    public final void setRewardText(String str) {
        this.rewardText = str;
    }

    public final void setRewardUnit(String str) {
        this.rewardUnit = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskStatus(int i) {
        this.taskStatus = i;
    }
}
