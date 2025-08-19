package com.bytedance.novel.open_novel_api.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LogLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogLevel[] $VALUES;
    public static final LogLevel DEBUG;
    public static final LogLevel ERROR;
    public static final LogLevel INFO;

    public static EnumEntries<LogLevel> getEntries() {
        return $ENTRIES;
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }

    static {
        LogLevel logLevel = new LogLevel("DEBUG", 0);
        DEBUG = logLevel;
        LogLevel logLevel2 = new LogLevel("INFO", 1);
        INFO = logLevel2;
        LogLevel logLevel3 = new LogLevel("ERROR", 2);
        ERROR = logLevel3;
        LogLevel[] logLevelArr = {logLevel, logLevel2, logLevel3};
        $VALUES = logLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logLevelArr);
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    public LogLevel(String str, int i) {
    }
}
