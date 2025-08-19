package com.ss.android.ugc.aweme.poi.virgo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class TaskStatusAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskStatusAction[] $VALUES;
    public static final TaskStatusAction COMMIT;
    public static final TaskStatusAction DISCARD;
    public static final TaskStatusAction DISPATCH;
    public static final TaskStatusAction FINISH;
    public static final TaskStatusAction INIT;
    public static final TaskStatusAction PEND;

    public static EnumEntries<TaskStatusAction> getEntries() {
        return $ENTRIES;
    }

    public static TaskStatusAction[] values() {
        return (TaskStatusAction[]) $VALUES.clone();
    }

    static {
        TaskStatusAction taskStatusAction = new TaskStatusAction("INIT", 0);
        INIT = taskStatusAction;
        TaskStatusAction taskStatusAction2 = new TaskStatusAction("COMMIT", 1);
        COMMIT = taskStatusAction2;
        TaskStatusAction taskStatusAction3 = new TaskStatusAction("DISPATCH", 2);
        DISPATCH = taskStatusAction3;
        TaskStatusAction taskStatusAction4 = new TaskStatusAction("FINISH", 3);
        FINISH = taskStatusAction4;
        TaskStatusAction taskStatusAction5 = new TaskStatusAction("PEND", 4);
        PEND = taskStatusAction5;
        TaskStatusAction taskStatusAction6 = new TaskStatusAction("DISCARD", 5);
        DISCARD = taskStatusAction6;
        TaskStatusAction[] taskStatusActionArr = {taskStatusAction, taskStatusAction2, taskStatusAction3, taskStatusAction4, taskStatusAction5, taskStatusAction6};
        $VALUES = taskStatusActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskStatusActionArr);
    }

    public static TaskStatusAction valueOf(String str) {
        return (TaskStatusAction) Enum.valueOf(TaskStatusAction.class, str);
    }

    public TaskStatusAction(String str, int i) {
    }
}
