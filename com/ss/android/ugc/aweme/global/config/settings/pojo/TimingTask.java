package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TimingTask {

    @SerializedName("reward_text")
    public final String RewardText;

    @SerializedName("completed_count")
    public Integer completedCount;

    @SerializedName("finish_all")
    public Boolean finishAll;

    @SerializedName("has_video_task")
    public final boolean hasVideoTask;

    @SerializedName("is_participate")
    public final boolean isParticipate;

    @SerializedName("reward_count")
    public final Integer rewardCount;

    @SerializedName("video_task_details")
    public final HashMap<String, List<VideoTaskDetail>> videoTaskDetails;

    @SerializedName("video_task_id")
    public final String videoTaskId;

    public final TimingTask copy(boolean z, boolean z2, String str, HashMap<String, List<VideoTaskDetail>> videoTaskDetails, Integer num, String str2, Integer num2, Boolean bool) {
        Intrinsics.checkNotNullParameter(videoTaskDetails, "videoTaskDetails");
        return new TimingTask(z, z2, str, videoTaskDetails, num, str2, num2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimingTask)) {
            return false;
        }
        TimingTask timingTask = (TimingTask) obj;
        return this.isParticipate == timingTask.isParticipate && this.hasVideoTask == timingTask.hasVideoTask && Intrinsics.areEqual(this.videoTaskId, timingTask.videoTaskId) && Intrinsics.areEqual(this.videoTaskDetails, timingTask.videoTaskDetails) && Intrinsics.areEqual(this.completedCount, timingTask.completedCount) && Intrinsics.areEqual(this.RewardText, timingTask.RewardText) && Intrinsics.areEqual(this.rewardCount, timingTask.rewardCount) && Intrinsics.areEqual(this.finishAll, timingTask.finishAll);
    }

    public int hashCode() {
        int i = (((this.isParticipate ? 1231 : 1237) * 31) + (this.hasVideoTask ? 1231 : 1237)) * 31;
        String str = this.videoTaskId;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.videoTaskDetails.hashCode()) * 31;
        Integer num = this.completedCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.RewardText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.rewardCount;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.finishAll;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimingTask(isParticipate=");
        sb.append(this.isParticipate);
        sb.append(", hasVideoTask=");
        sb.append(this.hasVideoTask);
        sb.append(", videoTaskId=");
        sb.append(this.videoTaskId);
        sb.append(", videoTaskDetails=");
        sb.append(this.videoTaskDetails);
        sb.append(", completedCount=");
        sb.append(this.completedCount);
        sb.append(", RewardText=");
        sb.append(this.RewardText);
        sb.append(", rewardCount=");
        sb.append(this.rewardCount);
        sb.append(", finishAll=");
        sb.append(this.finishAll);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCompletedCount() {
        return this.completedCount;
    }

    public final Boolean getFinishAll() {
        return this.finishAll;
    }

    public final boolean getHasVideoTask() {
        return this.hasVideoTask;
    }

    public final Integer getRewardCount() {
        return this.rewardCount;
    }

    public final String getRewardText() {
        return this.RewardText;
    }

    public final HashMap<String, List<VideoTaskDetail>> getVideoTaskDetails() {
        return this.videoTaskDetails;
    }

    public final String getVideoTaskId() {
        return this.videoTaskId;
    }

    public final boolean isParticipate() {
        return this.isParticipate;
    }

    public final void setCompletedCount(Integer num) {
        this.completedCount = num;
    }

    public final void setFinishAll(Boolean bool) {
        this.finishAll = bool;
    }

    public TimingTask(boolean z, boolean z2, String str, HashMap<String, List<VideoTaskDetail>> videoTaskDetails, Integer num, String str2, Integer num2, Boolean bool) {
        Intrinsics.checkNotNullParameter(videoTaskDetails, "videoTaskDetails");
        this.isParticipate = z;
        this.hasVideoTask = z2;
        this.videoTaskId = str;
        this.videoTaskDetails = videoTaskDetails;
        this.completedCount = num;
        this.RewardText = str2;
        this.rewardCount = num2;
        this.finishAll = bool;
    }
}
