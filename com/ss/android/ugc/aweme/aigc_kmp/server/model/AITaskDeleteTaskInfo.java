package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AITaskDeleteTaskInfo implements Serializable {

    @SerializedName("task_id")
    public final String taskIds;

    public final AITaskDeleteTaskInfo copy(String taskIds) {
        Intrinsics.checkNotNullParameter(taskIds, "taskIds");
        return new AITaskDeleteTaskInfo(taskIds);
    }

    public final String getTaskId() {
        return this.taskIds;
    }

    public final String getTaskIdImpl() {
        return this.taskIds;
    }

    public int hashCode() {
        return Objects.hash(this.taskIds);
    }

    public String toString() {
        return CheckNpe.toStringFormat("AITaskDeleteTaskInfo:%s", this.taskIds);
    }

    public AITaskDeleteTaskInfo(String taskIds) {
        Intrinsics.checkNotNullParameter(taskIds, "taskIds");
        this.taskIds = taskIds;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AITaskDeleteTaskInfo)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((AITaskDeleteTaskInfo) obj).taskIds}, new Object[]{this.taskIds});
    }

    public AITaskDeleteTaskInfo(String str, Boolean bool) {
        this(str == null ? "" : str);
    }
}
