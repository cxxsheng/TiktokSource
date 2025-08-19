package com.ss.android.ugc.aweme.deeplink;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class Task {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Task[] $VALUES;
    public static final Task SEARCH_AI_TASK;
    public static final Task SEARCH_C2_PAGE;
    public static final Task SEARCH_INTEREST;
    public static final Task SEARCH_TASK;
    public final String action;

    public static EnumEntries<Task> getEntries() {
        return $ENTRIES;
    }

    public final String getAction() {
        return this.action;
    }

    public static Task[] values() {
        return (Task[]) $VALUES.clone();
    }

    static {
        Task task = new Task("SEARCH_TASK", 0, "search_task");
        SEARCH_TASK = task;
        Task task2 = new Task("SEARCH_AI_TASK", 1, "search_ai_task");
        SEARCH_AI_TASK = task2;
        Task task3 = new Task("SEARCH_C2_PAGE", 2, "search_c2_page");
        SEARCH_C2_PAGE = task3;
        Task task4 = new Task("SEARCH_INTEREST", 3, "search_interest");
        SEARCH_INTEREST = task4;
        Task[] taskArr = {task, task2, task3, task4};
        $VALUES = taskArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskArr);
    }

    public static Task valueOf(String str) {
        return (Task) Enum.valueOf(Task.class, str);
    }

    public Task(String str, int i, String str2) {
        this.action = str2;
    }
}
