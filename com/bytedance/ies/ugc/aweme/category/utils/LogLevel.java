package com.bytedance.ies.ugc.aweme.category.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LogLevel implements ILogLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogLevel[] $VALUES;
    public static final LogLevel ASSERT;
    public static final LogLevel DEBUG;
    public static final LogLevel ERROR;
    public static final LogLevel INFO;
    public static final LogLevel VERBOSE;
    public static final LogLevel WARN;
    public final int priorityLevel;

    public static EnumEntries<LogLevel> getEntries() {
        return $ENTRIES;
    }

    public int getPriorityLevel() {
        return this.priorityLevel;
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }

    static {
        LogLevel logLevel = new LogLevel("VERBOSE", 0, 2);
        VERBOSE = logLevel;
        LogLevel logLevel2 = new LogLevel("DEBUG", 1, 3);
        DEBUG = logLevel2;
        LogLevel logLevel3 = new LogLevel("INFO", 2, 4);
        INFO = logLevel3;
        LogLevel logLevel4 = new LogLevel("WARN", 3, 5);
        WARN = logLevel4;
        LogLevel logLevel5 = new LogLevel("ERROR", 4, 6);
        ERROR = logLevel5;
        LogLevel logLevel6 = new LogLevel("ASSERT", 5, 7);
        ASSERT = logLevel6;
        LogLevel[] logLevelArr = {logLevel, logLevel2, logLevel3, logLevel4, logLevel5, logLevel6};
        $VALUES = logLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logLevelArr);
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.category.utils.ILogLevel
    public void printMsg(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        getPriorityLevel();
    }

    public LogLevel(String str, int i, int i2) {
        this.priorityLevel = i2;
    }

    public void printErr(String tag, String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        getPriorityLevel();
    }
}
