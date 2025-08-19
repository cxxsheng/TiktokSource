package com.bytedance.locallife.aweme.groupon.basicmodule.task.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class TaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskState[] $VALUES;
    public static final TaskState Cancelled;
    public static final TaskState Finished;
    public static final TaskState Pending;
    public static final TaskState Running;

    public static EnumEntries<TaskState> getEntries() {
        return $ENTRIES;
    }

    public static TaskState[] values() {
        return (TaskState[]) $VALUES.clone();
    }

    static {
        TaskState taskState = new TaskState("Pending", 0);
        Pending = taskState;
        TaskState taskState2 = new TaskState("Running", 1);
        Running = taskState2;
        TaskState taskState3 = new TaskState("Finished", 2);
        Finished = taskState3;
        TaskState taskState4 = new TaskState("Cancelled", 3);
        Cancelled = taskState4;
        TaskState[] taskStateArr = {taskState, taskState2, taskState3, taskState4};
        $VALUES = taskStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskStateArr);
    }

    public static TaskState valueOf(String str) {
        return (TaskState) Enum.valueOf(TaskState.class, str);
    }

    public TaskState(String str, int i) {
    }
}
