package com.bytedance.salamander.endlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LogClass {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogClass[] $VALUES;
    public static final LogClass Follow;
    public static final LogClass IRoom;
    public static final LogClass LiveShare;
    public static final LogClass PadLoggerData;
    public static final LogClass PageSource;
    public static final LogClass Room;
    public final String value;

    public static EnumEntries<LogClass> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LogClass[] values() {
        return (LogClass[]) $VALUES.clone();
    }

    static {
        LogClass logClass = new LogClass("Room", 0, "room");
        Room = logClass;
        LogClass logClass2 = new LogClass("IRoom", 1, "iRoom");
        IRoom = logClass2;
        LogClass logClass3 = new LogClass("Follow", 2, "follow");
        Follow = logClass3;
        LogClass logClass4 = new LogClass("PageSource", 3, "pageSource");
        PageSource = logClass4;
        LogClass logClass5 = new LogClass("LiveShare", 4, "liveShare");
        LiveShare = logClass5;
        LogClass logClass6 = new LogClass("PadLoggerData", 5, "padLoggerData");
        PadLoggerData = logClass6;
        LogClass[] logClassArr = {logClass, logClass2, logClass3, logClass4, logClass5, logClass6};
        $VALUES = logClassArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logClassArr);
    }

    public static LogClass valueOf(String str) {
        return (LogClass) Enum.valueOf(LogClass.class, str);
    }

    public LogClass(String str, int i, String str2) {
        this.value = str2;
    }
}
