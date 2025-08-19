package com.ss.android.ugc.aweme.comment.logger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LoggerLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoggerLevel[] $VALUES;
    public static final LoggerLevel ERROR;
    public static final LoggerLevel INFO;
    public static final LoggerLevel WARN;

    public static EnumEntries<LoggerLevel> getEntries() {
        return $ENTRIES;
    }

    public static LoggerLevel[] values() {
        return (LoggerLevel[]) $VALUES.clone();
    }

    static {
        LoggerLevel loggerLevel = new LoggerLevel("INFO", 0);
        INFO = loggerLevel;
        LoggerLevel loggerLevel2 = new LoggerLevel("WARN", 1);
        WARN = loggerLevel2;
        LoggerLevel loggerLevel3 = new LoggerLevel("ERROR", 2);
        ERROR = loggerLevel3;
        LoggerLevel[] loggerLevelArr = {loggerLevel, loggerLevel2, loggerLevel3};
        $VALUES = loggerLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loggerLevelArr);
    }

    public static LoggerLevel valueOf(String str) {
        return (LoggerLevel) Enum.valueOf(LoggerLevel.class, str);
    }

    public LoggerLevel(String str, int i) {
    }
}
