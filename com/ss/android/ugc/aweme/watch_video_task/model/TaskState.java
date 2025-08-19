package com.ss.android.ugc.aweme.watch_video_task.model;

import X.C1146450fpY;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class TaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskState[] $VALUES;
    public static final C1146450fpY Companion;
    public static final TaskState DESTROY;
    public static final TaskState ERROR;
    public static final TaskState FINISH;
    public static final TaskState INIT;
    public static final TaskState PAUSE;
    public static final TaskState RESUME;
    public static final TaskState SUBMITTED;
    public static final TaskState SUBMITTING;
    public static final TaskState UNKNOW;

    public static EnumEntries<TaskState> getEntries() {
        return $ENTRIES;
    }

    public static TaskState[] values() {
        return (TaskState[]) $VALUES.clone();
    }

    static {
        TaskState taskState = new TaskState("UNKNOW", 0);
        UNKNOW = taskState;
        TaskState taskState2 = new TaskState("INIT", 1);
        INIT = taskState2;
        TaskState taskState3 = new TaskState("PAUSE", 2);
        PAUSE = taskState3;
        TaskState taskState4 = new TaskState("RESUME", 3);
        RESUME = taskState4;
        TaskState taskState5 = new TaskState("FINISH", 4);
        FINISH = taskState5;
        TaskState taskState6 = new TaskState("SUBMITTING", 5);
        SUBMITTING = taskState6;
        TaskState taskState7 = new TaskState("SUBMITTED", 6);
        SUBMITTED = taskState7;
        TaskState taskState8 = new TaskState("DESTROY", 7);
        DESTROY = taskState8;
        TaskState taskState9 = new TaskState("ERROR", 8);
        ERROR = taskState9;
        TaskState[] taskStateArr = {taskState, taskState2, taskState3, taskState4, taskState5, taskState6, taskState7, taskState8, taskState9};
        $VALUES = taskStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskStateArr);
        Companion = new C1146450fpY();
    }

    public static TaskState valueOf(String str) {
        return (TaskState) Enum.valueOf(TaskState.class, str);
    }

    public TaskState(String str, int i) {
    }
}
