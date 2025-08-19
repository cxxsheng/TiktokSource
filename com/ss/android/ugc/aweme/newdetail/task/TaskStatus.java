package com.ss.android.ugc.aweme.newdetail.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class TaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskStatus[] $VALUES;
    public static final TaskStatus FAIL;
    public static final TaskStatus NOT_KNOWN;
    public static final TaskStatus SUCCESS;
    public final int value;

    public static EnumEntries<TaskStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TaskStatus[] values() {
        return (TaskStatus[]) $VALUES.clone();
    }

    static {
        TaskStatus taskStatus = new TaskStatus("FAIL", 0, -1);
        FAIL = taskStatus;
        TaskStatus taskStatus2 = new TaskStatus("NOT_KNOWN", 1, 0);
        NOT_KNOWN = taskStatus2;
        TaskStatus taskStatus3 = new TaskStatus("SUCCESS", 2, 1);
        SUCCESS = taskStatus3;
        TaskStatus[] taskStatusArr = {taskStatus, taskStatus2, taskStatus3};
        $VALUES = taskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskStatusArr);
    }

    public static TaskStatus valueOf(String str) {
        return (TaskStatus) Enum.valueOf(TaskStatus.class, str);
    }

    public TaskStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
