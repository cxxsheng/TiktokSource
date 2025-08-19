package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TaskID {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskID[] $VALUES;
    public static final TaskID TASK_ID_IM_CHAT;
    public static final TaskID TASK_ID_IM_REPLY;
    public static final TaskID TASK_ID_UNKNOWN;
    public final int value;

    public static EnumEntries<TaskID> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TaskID[] values() {
        return (TaskID[]) $VALUES.clone();
    }

    static {
        TaskID taskID = new TaskID("TASK_ID_UNKNOWN", 0, 0);
        TASK_ID_UNKNOWN = taskID;
        TaskID taskID2 = new TaskID("TASK_ID_IM_CHAT", 1, 160049);
        TASK_ID_IM_CHAT = taskID2;
        TaskID taskID3 = new TaskID("TASK_ID_IM_REPLY", 2, 160050);
        TASK_ID_IM_REPLY = taskID3;
        TaskID[] taskIDArr = {taskID, taskID2, taskID3};
        $VALUES = taskIDArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskIDArr);
    }

    public static TaskID valueOf(String str) {
        return (TaskID) Enum.valueOf(TaskID.class, str);
    }

    public TaskID(String str, int i, int i2) {
        this.value = i2;
    }
}
