package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$Data {

    @SerializedName("global_finish_task_list")
    public final List<String> globalFinishTaskList;

    @SerializedName("global_reward_task_list")
    public final List<String> globalRewardTaskList;

    @SerializedName("guide_task")
    public final HuolongguoTaskListApi$GuideTask guideTask;

    @SerializedName("hit_ab_test")
    public final Integer hitActIdExp;

    @SerializedName("message")
    public final String message;

    @SerializedName("prompts")
    public final String prompts;

    @SerializedName("rain_failed")
    public final Boolean rainFailed;

    @SerializedName("rain_task")
    public final HuolongguoTaskListApi$TaskItemModel rainTask;

    @SerializedName("task_list")
    public List<HuolongguoTaskListApi$TaskItemModel> taskList;

    public final HuolongguoTaskListApi$Data copy(String str, String str2, List<HuolongguoTaskListApi$TaskItemModel> list, Boolean bool, Integer num, HuolongguoTaskListApi$TaskItemModel huolongguoTaskListApi$TaskItemModel, List<String> list2, List<String> list3, HuolongguoTaskListApi$GuideTask huolongguoTaskListApi$GuideTask) {
        return new HuolongguoTaskListApi$Data(str, str2, list, bool, num, huolongguoTaskListApi$TaskItemModel, list2, list3, huolongguoTaskListApi$GuideTask);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HuolongguoTaskListApi$Data)) {
            return false;
        }
        HuolongguoTaskListApi$Data huolongguoTaskListApi$Data = (HuolongguoTaskListApi$Data) obj;
        return Intrinsics.areEqual(this.message, huolongguoTaskListApi$Data.message) && Intrinsics.areEqual(this.prompts, huolongguoTaskListApi$Data.prompts) && Intrinsics.areEqual(this.taskList, huolongguoTaskListApi$Data.taskList) && Intrinsics.areEqual(this.rainFailed, huolongguoTaskListApi$Data.rainFailed) && Intrinsics.areEqual(this.hitActIdExp, huolongguoTaskListApi$Data.hitActIdExp) && Intrinsics.areEqual(this.rainTask, huolongguoTaskListApi$Data.rainTask) && Intrinsics.areEqual(this.globalFinishTaskList, huolongguoTaskListApi$Data.globalFinishTaskList) && Intrinsics.areEqual(this.globalRewardTaskList, huolongguoTaskListApi$Data.globalRewardTaskList) && Intrinsics.areEqual(this.guideTask, huolongguoTaskListApi$Data.guideTask);
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.prompts;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<HuolongguoTaskListApi$TaskItemModel> list = this.taskList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.rainFailed;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.hitActIdExp;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        HuolongguoTaskListApi$TaskItemModel huolongguoTaskListApi$TaskItemModel = this.rainTask;
        int iHashCode6 = (iHashCode5 + (huolongguoTaskListApi$TaskItemModel == null ? 0 : huolongguoTaskListApi$TaskItemModel.hashCode())) * 31;
        List<String> list2 = this.globalFinishTaskList;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.globalRewardTaskList;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        HuolongguoTaskListApi$GuideTask huolongguoTaskListApi$GuideTask = this.guideTask;
        return iHashCode8 + (huolongguoTaskListApi$GuideTask != null ? huolongguoTaskListApi$GuideTask.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(message=");
        sb.append(this.message);
        sb.append(", prompts=");
        sb.append(this.prompts);
        sb.append(", taskList=");
        sb.append(this.taskList);
        sb.append(", rainFailed=");
        sb.append(this.rainFailed);
        sb.append(", hitActIdExp=");
        sb.append(this.hitActIdExp);
        sb.append(", rainTask=");
        sb.append(this.rainTask);
        sb.append(", globalFinishTaskList=");
        sb.append(this.globalFinishTaskList);
        sb.append(", globalRewardTaskList=");
        sb.append(this.globalRewardTaskList);
        sb.append(", guideTask=");
        sb.append(this.guideTask);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getGlobalFinishTaskList() {
        return this.globalFinishTaskList;
    }

    public final List<String> getGlobalRewardTaskList() {
        return this.globalRewardTaskList;
    }

    public final HuolongguoTaskListApi$GuideTask getGuideTask() {
        return this.guideTask;
    }

    public final Integer getHitActIdExp() {
        return this.hitActIdExp;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPrompts() {
        return this.prompts;
    }

    public final Boolean getRainFailed() {
        return this.rainFailed;
    }

    public final HuolongguoTaskListApi$TaskItemModel getRainTask() {
        return this.rainTask;
    }

    public final List<HuolongguoTaskListApi$TaskItemModel> getTaskList() {
        return this.taskList;
    }

    public HuolongguoTaskListApi$Data() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setTaskList(List<HuolongguoTaskListApi$TaskItemModel> list) {
        this.taskList = list;
    }

    public HuolongguoTaskListApi$Data(String str, String str2, List<HuolongguoTaskListApi$TaskItemModel> list, Boolean bool, Integer num, HuolongguoTaskListApi$TaskItemModel huolongguoTaskListApi$TaskItemModel, List<String> list2, List<String> list3, HuolongguoTaskListApi$GuideTask huolongguoTaskListApi$GuideTask) {
        this.message = str;
        this.prompts = str2;
        this.taskList = list;
        this.rainFailed = bool;
        this.hitActIdExp = num;
        this.rainTask = huolongguoTaskListApi$TaskItemModel;
        this.globalFinishTaskList = list2;
        this.globalRewardTaskList = list3;
        this.guideTask = huolongguoTaskListApi$GuideTask;
    }
}
