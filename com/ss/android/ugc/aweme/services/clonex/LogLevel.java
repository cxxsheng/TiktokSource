package com.ss.android.ugc.aweme.services.clonex;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class LogLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogLevel[] $VALUES;
    public static final LogLevel LEVEL_VERBOSE = new LogLevel("LEVEL_VERBOSE", 0);
    public static final LogLevel LEVEL_DEBUG = new LogLevel("LEVEL_DEBUG", 1);
    public static final LogLevel LEVEL_INFO = new LogLevel("LEVEL_INFO", 2);
    public static final LogLevel LEVEL_WARNING = new LogLevel("LEVEL_WARNING", 3);
    public static final LogLevel LEVEL_ERROR = new LogLevel("LEVEL_ERROR", 4);

    public static final /* synthetic */ LogLevel[] $values() {
        return new LogLevel[]{LEVEL_VERBOSE, LEVEL_DEBUG, LEVEL_INFO, LEVEL_WARNING, LEVEL_ERROR};
    }

    public static EnumEntries<LogLevel> getEntries() {
        return $ENTRIES;
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }

    static {
        LogLevel[] logLevelArr$values = $values();
        $VALUES = logLevelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(logLevelArr$values);
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    public LogLevel(String str, int i) {
    }
}
