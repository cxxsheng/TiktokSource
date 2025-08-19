package com.bytedance.locallife.aweme.groupon.basicmodule.task.parser;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AtomicTaskConfig {

    @SerializedName("block_task_list")
    public final List<String> blackTaskList;

    @SerializedName("tasks")
    public final List<AtomicTaskStruct> tasks;

    public final AtomicTaskConfig copy(List<AtomicTaskStruct> list, List<String> list2) {
        return new AtomicTaskConfig(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AtomicTaskConfig)) {
            return false;
        }
        AtomicTaskConfig atomicTaskConfig = (AtomicTaskConfig) obj;
        return Intrinsics.areEqual(this.tasks, atomicTaskConfig.tasks) && Intrinsics.areEqual(this.blackTaskList, atomicTaskConfig.blackTaskList);
    }

    public int hashCode() {
        List<AtomicTaskStruct> list = this.tasks;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.blackTaskList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomicTaskConfig(tasks=");
        sb.append(this.tasks);
        sb.append(", blackTaskList=");
        sb.append(this.blackTaskList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBlackTaskList() {
        return this.blackTaskList;
    }

    public final List<AtomicTaskStruct> getTasks() {
        return this.tasks;
    }

    public AtomicTaskConfig() {
        this(null, null);
    }

    public AtomicTaskConfig(List<AtomicTaskStruct> list, List<String> list2) {
        this.tasks = list;
        this.blackTaskList = list2;
    }
}
