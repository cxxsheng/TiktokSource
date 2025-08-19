package com.ss.android.ugc.aweme.commercialize.pythia;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskStatus[] $VALUES;
    public static final TaskStatus CANCEL;
    public static final TaskStatus DONE;
    public static final TaskStatus FAILED;
    public static final TaskStatus INIT;
    public static final TaskStatus PENDING;
    public static final TaskStatus RUNNING;
    public final int status;

    public static EnumEntries<TaskStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static TaskStatus[] values() {
        return (TaskStatus[]) $VALUES.clone();
    }

    static {
        TaskStatus taskStatus = new TaskStatus("INIT", 0, 0);
        INIT = taskStatus;
        TaskStatus taskStatus2 = new TaskStatus("PENDING", 1, 1);
        PENDING = taskStatus2;
        TaskStatus taskStatus3 = new TaskStatus("RUNNING", 2, 2);
        RUNNING = taskStatus3;
        TaskStatus taskStatus4 = new TaskStatus("CANCEL", 3, 3);
        CANCEL = taskStatus4;
        TaskStatus taskStatus5 = new TaskStatus("DONE", 4, 4);
        DONE = taskStatus5;
        TaskStatus taskStatus6 = new TaskStatus("FAILED", 5, 5);
        FAILED = taskStatus6;
        TaskStatus[] taskStatusArr = {taskStatus, taskStatus2, taskStatus3, taskStatus4, taskStatus5, taskStatus6};
        $VALUES = taskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskStatusArr);
    }

    public static TaskStatus valueOf(String str) {
        return (TaskStatus) Enum.valueOf(TaskStatus.class, str);
    }

    public TaskStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
