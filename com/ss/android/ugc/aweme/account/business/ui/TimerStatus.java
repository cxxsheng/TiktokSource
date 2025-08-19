package com.ss.android.ugc.aweme.account.business.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TimerStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TimerStatus[] $VALUES;
    public static final TimerStatus FINISHED;
    public static final TimerStatus NOT_STARTED;
    public static final TimerStatus START;

    public static EnumEntries<TimerStatus> getEntries() {
        return $ENTRIES;
    }

    public static TimerStatus[] values() {
        return (TimerStatus[]) $VALUES.clone();
    }

    static {
        TimerStatus timerStatus = new TimerStatus("NOT_STARTED", 0);
        NOT_STARTED = timerStatus;
        TimerStatus timerStatus2 = new TimerStatus("START", 1);
        START = timerStatus2;
        TimerStatus timerStatus3 = new TimerStatus("FINISHED", 2);
        FINISHED = timerStatus3;
        TimerStatus[] timerStatusArr = {timerStatus, timerStatus2, timerStatus3};
        $VALUES = timerStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(timerStatusArr);
    }

    public static TimerStatus valueOf(String str) {
        return (TimerStatus) Enum.valueOf(TimerStatus.class, str);
    }

    public TimerStatus(String str, int i) {
    }
}
