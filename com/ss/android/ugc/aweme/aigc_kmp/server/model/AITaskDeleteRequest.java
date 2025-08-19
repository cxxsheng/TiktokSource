package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AITaskDeleteRequest implements Serializable {

    @SerializedName("delete_source")
    public final int deleteScene;

    @SerializedName("task_info")
    public final List<AITaskDeleteTaskInfo> taskInfo;

    public final Object[] LIZ() {
        return new Object[]{this.taskInfo, Integer.valueOf(this.deleteScene)};
    }

    public final AITaskDeleteRequest copy(List<AITaskDeleteTaskInfo> taskInfo, int i) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        return new AITaskDeleteRequest(taskInfo, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AITaskDeleteRequest) {
            return CheckNpe.checkEqual(((AITaskDeleteRequest) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AITaskDeleteRequest:%s,%s", LIZ());
    }

    public final int getDeleteSourceImpl() {
        return this.deleteScene;
    }

    public final List<AITaskDeleteTaskInfo> getTaskInfo() {
        return this.taskInfo;
    }

    public final List<AITaskDeleteTaskInfo> getTaskInfoImpl() {
        return this.taskInfo;
    }

    public final Integer getDeleteSource() {
        return Integer.valueOf(this.deleteScene);
    }

    public AITaskDeleteRequest(List<AITaskDeleteTaskInfo> taskInfo, int i) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        this.taskInfo = taskInfo;
        this.deleteScene = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AITaskDeleteRequest(List<AITaskDeleteTaskInfo> list, Integer num) {
        int iIntValue;
        list = list == null ? new ArrayList<>() : list;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this(list, iIntValue);
    }
}
