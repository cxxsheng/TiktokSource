package com.bytedance.locallife.aweme.groupon.basicmodule.task.parser;

import X.C0UY6;
import X.C781440UeJ;
import X.C978260bSH;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AtomicTaskStruct {

    @SerializedName("data")
    public String data;

    @SerializedName("destroy_trigger")
    public AtomicTaskTrigger destroyTrigger;

    @SerializedName("is_loop_task")
    public Integer isLoopTask;

    @SerializedName("priority")
    public final Float priority;

    @SerializedName("task_delay")
    public final Float taskDelay;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("task_run_check")
    public C0UY6 taskRunCheckConfig;

    @SerializedName("task_run_logic")
    public List<C781440UeJ> taskRunLogicConfig;

    @SerializedName("task_type")
    public final String taskType;

    @SerializedName("task_ui_config")
    public C978260bSH taskUiConfig;

    @SerializedName("thread_mode")
    public final Integer threadMode;

    @SerializedName("trigger")
    public final AtomicTaskTrigger trigger;

    @SerializedName("unique_key")
    public final String uniqueKey;

    @Deprecated(message = "task_run_check 已废弃，请使用 task_run_logic")
    public static /* synthetic */ void getTaskRunCheckConfig$annotations() {
    }

    public final AtomicTaskStruct copy(String str, String str2, String str3, Float f, AtomicTaskTrigger atomicTaskTrigger, AtomicTaskTrigger atomicTaskTrigger2, Integer num, Float f2, String str4, Integer num2, List<C781440UeJ> list, C0UY6 c0uy6, C978260bSH c978260bSH) {
        return new AtomicTaskStruct(str, str2, str3, f, atomicTaskTrigger, atomicTaskTrigger2, num, f2, str4, num2, list, c0uy6, c978260bSH);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AtomicTaskStruct)) {
            return false;
        }
        AtomicTaskStruct atomicTaskStruct = (AtomicTaskStruct) obj;
        return Intrinsics.areEqual(this.taskId, atomicTaskStruct.taskId) && Intrinsics.areEqual(this.uniqueKey, atomicTaskStruct.uniqueKey) && Intrinsics.areEqual(this.taskType, atomicTaskStruct.taskType) && Intrinsics.areEqual((Object) this.priority, (Object) atomicTaskStruct.priority) && Intrinsics.areEqual(this.trigger, atomicTaskStruct.trigger) && Intrinsics.areEqual(this.destroyTrigger, atomicTaskStruct.destroyTrigger) && Intrinsics.areEqual(this.threadMode, atomicTaskStruct.threadMode) && Intrinsics.areEqual((Object) this.taskDelay, (Object) atomicTaskStruct.taskDelay) && Intrinsics.areEqual(this.data, atomicTaskStruct.data) && Intrinsics.areEqual(this.isLoopTask, atomicTaskStruct.isLoopTask) && Intrinsics.areEqual(this.taskRunLogicConfig, atomicTaskStruct.taskRunLogicConfig) && Intrinsics.areEqual(this.taskRunCheckConfig, atomicTaskStruct.taskRunCheckConfig) && Intrinsics.areEqual(this.taskUiConfig, atomicTaskStruct.taskUiConfig);
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.uniqueKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.taskType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f = this.priority;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        AtomicTaskTrigger atomicTaskTrigger = this.trigger;
        int iHashCode5 = (iHashCode4 + (atomicTaskTrigger == null ? 0 : atomicTaskTrigger.hashCode())) * 31;
        AtomicTaskTrigger atomicTaskTrigger2 = this.destroyTrigger;
        int iHashCode6 = (iHashCode5 + (atomicTaskTrigger2 == null ? 0 : atomicTaskTrigger2.hashCode())) * 31;
        Integer num = this.threadMode;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Float f2 = this.taskDelay;
        int iHashCode8 = (iHashCode7 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str4 = this.data;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.isLoopTask;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C781440UeJ> list = this.taskRunLogicConfig;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        C0UY6 c0uy6 = this.taskRunCheckConfig;
        int iHashCode12 = (iHashCode11 + (c0uy6 == null ? 0 : c0uy6.hashCode())) * 31;
        C978260bSH c978260bSH = this.taskUiConfig;
        return iHashCode12 + (c978260bSH != null ? c978260bSH.hashCode() : 0);
    }

    public String toString() {
        return "AtomicTaskStruct(taskId=" + this.taskId + ", uniqueKey=" + this.uniqueKey + ", taskType=" + this.taskType + ", priority=" + this.priority + ", trigger=" + this.trigger + ", destroyTrigger=" + this.destroyTrigger + ", threadMode=" + this.threadMode + ", taskDelay=" + this.taskDelay + ", data=" + this.data + ", isLoopTask=" + this.isLoopTask + ", taskRunLogicConfig=" + this.taskRunLogicConfig + ", taskRunCheckConfig=" + this.taskRunCheckConfig + ", taskUiConfig=" + this.taskUiConfig + ')';
    }

    public final String getData() {
        return this.data;
    }

    public final AtomicTaskTrigger getDestroyTrigger() {
        return this.destroyTrigger;
    }

    public final Float getPriority() {
        return this.priority;
    }

    public final Float getTaskDelay() {
        return this.taskDelay;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final C0UY6 getTaskRunCheckConfig() {
        return this.taskRunCheckConfig;
    }

    public final List<C781440UeJ> getTaskRunLogicConfig() {
        return this.taskRunLogicConfig;
    }

    public final String getTaskType() {
        return this.taskType;
    }

    public final C978260bSH getTaskUiConfig() {
        return this.taskUiConfig;
    }

    public final Integer getThreadMode() {
        return this.threadMode;
    }

    public final AtomicTaskTrigger getTrigger() {
        return this.trigger;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    public final Integer isLoopTask() {
        return this.isLoopTask;
    }

    public AtomicTaskStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setDestroyTrigger(AtomicTaskTrigger atomicTaskTrigger) {
        this.destroyTrigger = atomicTaskTrigger;
    }

    public final void setLoopTask(Integer num) {
        this.isLoopTask = num;
    }

    public final void setTaskRunCheckConfig(C0UY6 c0uy6) {
        this.taskRunCheckConfig = c0uy6;
    }

    public final void setTaskRunLogicConfig(List<C781440UeJ> list) {
        this.taskRunLogicConfig = list;
    }

    public final void setTaskUiConfig(C978260bSH c978260bSH) {
        this.taskUiConfig = c978260bSH;
    }

    public AtomicTaskStruct(String str, String str2, String str3, Float f, AtomicTaskTrigger atomicTaskTrigger, AtomicTaskTrigger atomicTaskTrigger2, Integer num, Float f2, String str4, Integer num2, List<C781440UeJ> list, C0UY6 c0uy6, C978260bSH c978260bSH) {
        this.taskId = str;
        this.uniqueKey = str2;
        this.taskType = str3;
        this.priority = f;
        this.trigger = atomicTaskTrigger;
        this.destroyTrigger = atomicTaskTrigger2;
        this.threadMode = num;
        this.taskDelay = f2;
        this.data = str4;
        this.isLoopTask = num2;
        this.taskRunLogicConfig = list;
        this.taskRunCheckConfig = c0uy6;
        this.taskUiConfig = c978260bSH;
    }
}
