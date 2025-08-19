package com.ss.android.ugc.aweme.dpf;

import X.C1277890jFY;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class ThreadPrioritySetter {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThreadPrioritySetter[] $VALUES;
    public static final C1277890jFY Companion;
    public static final ThreadPrioritySetter LEGACY;
    public static final ThreadPrioritySetter ON_PLAYER;
    public static final ThreadPrioritySetter ON_UI;
    public final int priority;

    public static EnumEntries<ThreadPrioritySetter> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static ThreadPrioritySetter[] values() {
        return (ThreadPrioritySetter[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0jFY] */
    static {
        ThreadPrioritySetter threadPrioritySetter = new ThreadPrioritySetter("LEGACY", 0, 0);
        LEGACY = threadPrioritySetter;
        ThreadPrioritySetter threadPrioritySetter2 = new ThreadPrioritySetter("ON_PLAYER", 1, 5);
        ON_PLAYER = threadPrioritySetter2;
        ThreadPrioritySetter threadPrioritySetter3 = new ThreadPrioritySetter("ON_UI", 2, 10);
        ON_UI = threadPrioritySetter3;
        ThreadPrioritySetter[] threadPrioritySetterArr = {threadPrioritySetter, threadPrioritySetter2, threadPrioritySetter3};
        $VALUES = threadPrioritySetterArr;
        $ENTRIES = EnumEntriesKt.enumEntries(threadPrioritySetterArr);
        Companion = new Object() { // from class: X.0jFY
        };
    }

    public static ThreadPrioritySetter valueOf(String str) {
        return (ThreadPrioritySetter) Enum.valueOf(ThreadPrioritySetter.class, str);
    }

    @JvmStatic
    public static final ThreadPrioritySetter build(int i) {
        Companion.getClass();
        if (i < 5) {
            return LEGACY;
        }
        if (i < 10) {
            return ON_PLAYER;
        }
        return ON_UI;
    }

    public ThreadPrioritySetter(String str, int i, int i2) {
        this.priority = i2;
    }
}
