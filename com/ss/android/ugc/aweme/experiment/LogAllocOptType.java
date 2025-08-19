package com.ss.android.ugc.aweme.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LogAllocOptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogAllocOptType[] $VALUES;
    public static final LogAllocOptType ApmLog;
    public static final LogAllocOptType DrawLog;
    public static final LogAllocOptType TouchLog;
    public final int value;

    public static EnumEntries<LogAllocOptType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LogAllocOptType[] values() {
        return (LogAllocOptType[]) $VALUES.clone();
    }

    static {
        LogAllocOptType logAllocOptType = new LogAllocOptType("ApmLog", 0, 1);
        ApmLog = logAllocOptType;
        LogAllocOptType logAllocOptType2 = new LogAllocOptType("DrawLog", 1, 2);
        DrawLog = logAllocOptType2;
        LogAllocOptType logAllocOptType3 = new LogAllocOptType("TouchLog", 2, 4);
        TouchLog = logAllocOptType3;
        LogAllocOptType[] logAllocOptTypeArr = {logAllocOptType, logAllocOptType2, logAllocOptType3};
        $VALUES = logAllocOptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logAllocOptTypeArr);
    }

    public static LogAllocOptType valueOf(String str) {
        return (LogAllocOptType) Enum.valueOf(LogAllocOptType.class, str);
    }

    public LogAllocOptType(String str, int i, int i2) {
        this.value = i2;
    }
}
