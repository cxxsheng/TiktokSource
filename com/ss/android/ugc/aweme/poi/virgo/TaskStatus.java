package com.ss.android.ugc.aweme.poi.virgo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class TaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskStatus[] $VALUES;
    public static final TaskStatus COMMITTED;
    public static final TaskStatus DISCARDED;
    public static final TaskStatus DISPATCHED;
    public static final TaskStatus FINISHED;
    public static final TaskStatus PENDING;
    public static final TaskStatus READY;

    public static EnumEntries<TaskStatus> getEntries() {
        return $ENTRIES;
    }

    public static TaskStatus[] values() {
        return (TaskStatus[]) $VALUES.clone();
    }

    static {
        TaskStatus taskStatus = new TaskStatus("READY", 0);
        READY = taskStatus;
        TaskStatus taskStatus2 = new TaskStatus("COMMITTED", 1);
        COMMITTED = taskStatus2;
        TaskStatus taskStatus3 = new TaskStatus("DISPATCHED", 2);
        DISPATCHED = taskStatus3;
        TaskStatus taskStatus4 = new TaskStatus("PENDING", 3);
        PENDING = taskStatus4;
        TaskStatus taskStatus5 = new TaskStatus("FINISHED", 4);
        FINISHED = taskStatus5;
        TaskStatus taskStatus6 = new TaskStatus("DISCARDED", 5);
        DISCARDED = taskStatus6;
        TaskStatus[] taskStatusArr = {taskStatus, taskStatus2, taskStatus3, taskStatus4, taskStatus5, taskStatus6};
        $VALUES = taskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskStatusArr);
    }

    public static TaskStatus valueOf(String str) {
        return (TaskStatus) Enum.valueOf(TaskStatus.class, str);
    }

    public TaskStatus(String str, int i) {
    }
}
