package com.ss.android.ugc.aweme.feed.plato.priority;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class Priority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Priority[] $VALUES;
    public static final Priority PRIORITY_DEFAULT;
    public static final Priority PRIORITY_FIRST;
    public static final Priority PRIORITY_LAST;
    public static final Priority PRIORITY_MUST_FIRST;
    public static final Priority PRIORITY_MUST_LAST;
    public final int priority;

    public static EnumEntries<Priority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static Priority[] values() {
        return (Priority[]) $VALUES.clone();
    }

    static {
        Priority priority = new Priority("PRIORITY_MUST_FIRST", 0, 0);
        PRIORITY_MUST_FIRST = priority;
        Priority priority2 = new Priority("PRIORITY_FIRST", 1, 1);
        PRIORITY_FIRST = priority2;
        Priority priority3 = new Priority("PRIORITY_DEFAULT", 2, 2);
        PRIORITY_DEFAULT = priority3;
        Priority priority4 = new Priority("PRIORITY_LAST", 3, 3);
        PRIORITY_LAST = priority4;
        Priority priority5 = new Priority("PRIORITY_MUST_LAST", 4, 4);
        PRIORITY_MUST_LAST = priority5;
        Priority[] priorityArr = {priority, priority2, priority3, priority4, priority5};
        $VALUES = priorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(priorityArr);
    }

    public static Priority valueOf(String str) {
        return (Priority) Enum.valueOf(Priority.class, str);
    }

    public Priority(String str, int i, int i2) {
        this.priority = i2;
    }
}
