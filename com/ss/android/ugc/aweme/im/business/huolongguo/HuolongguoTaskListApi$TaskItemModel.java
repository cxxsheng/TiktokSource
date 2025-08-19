package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class HuolongguoTaskListApi$TaskItemModel {

    @SerializedName("completed_action_times")
    public final Long completedCount;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String solidExt;

    @SerializedName("dynamic_extra")
    public final String taskDynamicExtra;

    @SerializedName("task_end_time")
    public final Long taskEndTime;

    @SerializedName("task_icon")
    public final String taskIcon;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("task_name")
    public final String taskName;

    @SerializedName("task_offline")
    public final Boolean taskOffline;

    @SerializedName("task_start_time")
    public final Long taskStartTime;

    @SerializedName("task_type")
    public final Long taskType;

    @SerializedName("task_version")
    public final Long taskVersion;

    @SerializedName("total_action_times")
    public final Long totalCount;

    @SerializedName("user_dynamic_extra")
    public final String userDynamicExtra;

    public final HuolongguoTaskListApi$TaskItemModel copy(String str, Long l, Long l2, Long l3, Long l4, Long l5, String str2, String str3, Long l6, String str4, Boolean bool, String str5, String str6) {
        return new HuolongguoTaskListApi$TaskItemModel(str, l, l2, l3, l4, l5, str2, str3, l6, str4, bool, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HuolongguoTaskListApi$TaskItemModel)) {
            return false;
        }
        HuolongguoTaskListApi$TaskItemModel huolongguoTaskListApi$TaskItemModel = (HuolongguoTaskListApi$TaskItemModel) obj;
        return Intrinsics.areEqual(this.taskId, huolongguoTaskListApi$TaskItemModel.taskId) && Intrinsics.areEqual(this.completedCount, huolongguoTaskListApi$TaskItemModel.completedCount) && Intrinsics.areEqual(this.totalCount, huolongguoTaskListApi$TaskItemModel.totalCount) && Intrinsics.areEqual(this.taskStartTime, huolongguoTaskListApi$TaskItemModel.taskStartTime) && Intrinsics.areEqual(this.taskEndTime, huolongguoTaskListApi$TaskItemModel.taskEndTime) && Intrinsics.areEqual(this.taskType, huolongguoTaskListApi$TaskItemModel.taskType) && Intrinsics.areEqual(this.taskName, huolongguoTaskListApi$TaskItemModel.taskName) && Intrinsics.areEqual(this.taskIcon, huolongguoTaskListApi$TaskItemModel.taskIcon) && Intrinsics.areEqual(this.taskVersion, huolongguoTaskListApi$TaskItemModel.taskVersion) && Intrinsics.areEqual(this.solidExt, huolongguoTaskListApi$TaskItemModel.solidExt) && Intrinsics.areEqual(this.taskOffline, huolongguoTaskListApi$TaskItemModel.taskOffline) && Intrinsics.areEqual(this.taskDynamicExtra, huolongguoTaskListApi$TaskItemModel.taskDynamicExtra) && Intrinsics.areEqual(this.userDynamicExtra, huolongguoTaskListApi$TaskItemModel.userDynamicExtra);
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.completedCount;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.totalCount;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.taskStartTime;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.taskEndTime;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.taskType;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str2 = this.taskName;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.taskIcon;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l6 = this.taskVersion;
        int iHashCode9 = (iHashCode8 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str4 = this.solidExt;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.taskOffline;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.taskDynamicExtra;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.userDynamicExtra;
        return iHashCode12 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "TaskItemModel(taskId=" + this.taskId + ", completedCount=" + this.completedCount + ", totalCount=" + this.totalCount + ", taskStartTime=" + this.taskStartTime + ", taskEndTime=" + this.taskEndTime + ", taskType=" + this.taskType + ", taskName=" + this.taskName + ", taskIcon=" + this.taskIcon + ", taskVersion=" + this.taskVersion + ", solidExt=" + this.solidExt + ", taskOffline=" + this.taskOffline + ", taskDynamicExtra=" + this.taskDynamicExtra + ", userDynamicExtra=" + this.userDynamicExtra + ')';
    }

    public final Long getCompletedCount() {
        return this.completedCount;
    }

    public final String getSolidExt() {
        return this.solidExt;
    }

    public final String getTaskDynamicExtra() {
        return this.taskDynamicExtra;
    }

    public final Long getTaskEndTime() {
        return this.taskEndTime;
    }

    public final String getTaskIcon() {
        return this.taskIcon;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final Boolean getTaskOffline() {
        return this.taskOffline;
    }

    public final Long getTaskStartTime() {
        return this.taskStartTime;
    }

    public final Long getTaskType() {
        return this.taskType;
    }

    public final Long getTaskVersion() {
        return this.taskVersion;
    }

    public final Long getTotalCount() {
        return this.totalCount;
    }

    public final String getUserDynamicExtra() {
        return this.userDynamicExtra;
    }

    public HuolongguoTaskListApi$TaskItemModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public HuolongguoTaskListApi$TaskItemModel(String str, Long l, Long l2, Long l3, Long l4, Long l5, String str2, String str3, Long l6, String str4, Boolean bool, String str5, String str6) {
        this.taskId = str;
        this.completedCount = l;
        this.totalCount = l2;
        this.taskStartTime = l3;
        this.taskEndTime = l4;
        this.taskType = l5;
        this.taskName = str2;
        this.taskIcon = str3;
        this.taskVersion = l6;
        this.solidExt = str4;
        this.taskOffline = bool;
        this.taskDynamicExtra = str5;
        this.userDynamicExtra = str6;
    }
}
