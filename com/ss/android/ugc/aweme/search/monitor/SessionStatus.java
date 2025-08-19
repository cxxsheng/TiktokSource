package com.ss.android.ugc.aweme.search.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SessionStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SessionStatus[] $VALUES;
    public static final SessionStatus PAUSED;
    public static final SessionStatus RESET;
    public static final SessionStatus STOP;
    public static final SessionStatus WORKING;

    public static EnumEntries<SessionStatus> getEntries() {
        return $ENTRIES;
    }

    public static SessionStatus[] values() {
        return (SessionStatus[]) $VALUES.clone();
    }

    static {
        SessionStatus sessionStatus = new SessionStatus("RESET", 0);
        RESET = sessionStatus;
        SessionStatus sessionStatus2 = new SessionStatus("WORKING", 1);
        WORKING = sessionStatus2;
        SessionStatus sessionStatus3 = new SessionStatus("PAUSED", 2);
        PAUSED = sessionStatus3;
        SessionStatus sessionStatus4 = new SessionStatus("STOP", 3);
        STOP = sessionStatus4;
        SessionStatus[] sessionStatusArr = {sessionStatus, sessionStatus2, sessionStatus3, sessionStatus4};
        $VALUES = sessionStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sessionStatusArr);
    }

    public static SessionStatus valueOf(String str) {
        return (SessionStatus) Enum.valueOf(SessionStatus.class, str);
    }

    public SessionStatus(String str, int i) {
    }
}
