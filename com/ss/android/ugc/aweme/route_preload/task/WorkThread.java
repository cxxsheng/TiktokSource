package com.ss.android.ugc.aweme.route_preload.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class WorkThread {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WorkThread[] $VALUES;
    public static final WorkThread MAIN_THREAD;
    public static final WorkThread SUB_THREAD;

    public static EnumEntries<WorkThread> getEntries() {
        return $ENTRIES;
    }

    public static WorkThread[] values() {
        return (WorkThread[]) $VALUES.clone();
    }

    static {
        WorkThread workThread = new WorkThread("SUB_THREAD", 0);
        SUB_THREAD = workThread;
        WorkThread workThread2 = new WorkThread("MAIN_THREAD", 1);
        MAIN_THREAD = workThread2;
        WorkThread[] workThreadArr = {workThread, workThread2};
        $VALUES = workThreadArr;
        $ENTRIES = EnumEntriesKt.enumEntries(workThreadArr);
    }

    public static WorkThread valueOf(String str) {
        return (WorkThread) Enum.valueOf(WorkThread.class, str);
    }

    public WorkThread(String str, int i) {
    }
}
