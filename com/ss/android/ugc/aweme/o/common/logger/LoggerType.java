package com.ss.android.ugc.aweme.o.common.logger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoggerType[] $VALUES;
    public static final LoggerType COLLECT;
    public static final LoggerType COMMENT;
    public static final LoggerType DIGG;
    public static final LoggerType SHARE;
    public final String tag;

    public static EnumEntries<LoggerType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static LoggerType[] values() {
        return (LoggerType[]) $VALUES.clone();
    }

    static {
        LoggerType loggerType = new LoggerType("DIGG", 0, "DiggComp");
        DIGG = loggerType;
        LoggerType loggerType2 = new LoggerType("COLLECT", 1, "CollectComp");
        COLLECT = loggerType2;
        LoggerType loggerType3 = new LoggerType("COMMENT", 2, "CommentComp");
        COMMENT = loggerType3;
        LoggerType loggerType4 = new LoggerType("SHARE", 3, "share");
        SHARE = loggerType4;
        LoggerType[] loggerTypeArr = {loggerType, loggerType2, loggerType3, loggerType4};
        $VALUES = loggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loggerTypeArr);
    }

    public static LoggerType valueOf(String str) {
        return (LoggerType) Enum.valueOf(LoggerType.class, str);
    }

    public LoggerType(String str, int i, String str2) {
        this.tag = str2;
    }
}
