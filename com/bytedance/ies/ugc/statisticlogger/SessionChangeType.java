package com.bytedance.ies.ugc.statisticlogger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes41.dex */
public final class SessionChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SessionChangeType[] $VALUES;
    public static final SessionChangeType End;
    public static final SessionChangeType LogSessionBatch;
    public static final SessionChangeType Start;

    public static EnumEntries<SessionChangeType> getEntries() {
        return $ENTRIES;
    }

    public static SessionChangeType[] values() {
        return (SessionChangeType[]) $VALUES.clone();
    }

    static {
        SessionChangeType sessionChangeType = new SessionChangeType("Start", 0);
        Start = sessionChangeType;
        SessionChangeType sessionChangeType2 = new SessionChangeType("End", 1);
        End = sessionChangeType2;
        SessionChangeType sessionChangeType3 = new SessionChangeType("LogSessionBatch", 2);
        LogSessionBatch = sessionChangeType3;
        SessionChangeType[] sessionChangeTypeArr = {sessionChangeType, sessionChangeType2, sessionChangeType3};
        $VALUES = sessionChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sessionChangeTypeArr);
    }

    public static SessionChangeType valueOf(String str) {
        return (SessionChangeType) Enum.valueOf(SessionChangeType.class, str);
    }

    public SessionChangeType(String str, int i) {
    }
}
