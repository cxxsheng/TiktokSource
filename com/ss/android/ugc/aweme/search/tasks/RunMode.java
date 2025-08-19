package com.ss.android.ugc.aweme.search.tasks;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RunMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RunMode[] $VALUES;
    public static final RunMode PARALLEL;
    public static final RunMode SERIAL;

    public static EnumEntries<RunMode> getEntries() {
        return $ENTRIES;
    }

    public static RunMode[] values() {
        return (RunMode[]) $VALUES.clone();
    }

    static {
        RunMode runMode = new RunMode("PARALLEL", 0);
        PARALLEL = runMode;
        RunMode runMode2 = new RunMode("SERIAL", 1);
        SERIAL = runMode2;
        RunMode[] runModeArr = {runMode, runMode2};
        $VALUES = runModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(runModeArr);
    }

    public static RunMode valueOf(String str) {
        return (RunMode) Enum.valueOf(RunMode.class, str);
    }

    public RunMode(String str, int i) {
    }
}
