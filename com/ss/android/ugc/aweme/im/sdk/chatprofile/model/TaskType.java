package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TaskType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskType[] $VALUES;
    public static final TaskType OTHERS;
    public static final TaskType SCHEMA_COMMON;
    public static final TaskType VERIFIED;
    public final int value;

    public static EnumEntries<TaskType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TaskType[] values() {
        return (TaskType[]) $VALUES.clone();
    }

    static {
        TaskType taskType = new TaskType("VERIFIED", 0, 1);
        VERIFIED = taskType;
        TaskType taskType2 = new TaskType("OTHERS", 1, 2);
        OTHERS = taskType2;
        TaskType taskType3 = new TaskType("SCHEMA_COMMON", 2, 3);
        SCHEMA_COMMON = taskType3;
        TaskType[] taskTypeArr = {taskType, taskType2, taskType3};
        $VALUES = taskTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskTypeArr);
    }

    public static TaskType valueOf(String str) {
        return (TaskType) Enum.valueOf(TaskType.class, str);
    }

    public TaskType(String str, int i, int i2) {
        this.value = i2;
    }
}
