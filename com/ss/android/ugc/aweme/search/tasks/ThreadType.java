package com.ss.android.ugc.aweme.search.tasks;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ThreadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThreadType[] $VALUES;
    public static final ThreadType BACKGROUND;
    public static final ThreadType UI_THREAD;

    public static EnumEntries<ThreadType> getEntries() {
        return $ENTRIES;
    }

    public static ThreadType[] values() {
        return (ThreadType[]) $VALUES.clone();
    }

    static {
        ThreadType threadType = new ThreadType("UI_THREAD", 0);
        UI_THREAD = threadType;
        ThreadType threadType2 = new ThreadType("BACKGROUND", 1);
        BACKGROUND = threadType2;
        ThreadType[] threadTypeArr = {threadType, threadType2};
        $VALUES = threadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(threadTypeArr);
    }

    public static ThreadType valueOf(String str) {
        return (ThreadType) Enum.valueOf(ThreadType.class, str);
    }

    public ThreadType(String str, int i) {
    }
}
