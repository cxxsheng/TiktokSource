package com.bytedance.ug.sdk.luckybird.commonability.timer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TimerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TimerState[] $VALUES;
    public static final TimerState FINISHED;
    public static final TimerState IDLE;
    public static final TimerState PAUSED;
    public static final TimerState RUNNING;
    public static final TimerState STOPPED;

    public static EnumEntries<TimerState> getEntries() {
        return $ENTRIES;
    }

    public static TimerState[] values() {
        return (TimerState[]) $VALUES.clone();
    }

    static {
        TimerState timerState = new TimerState("IDLE", 0);
        IDLE = timerState;
        TimerState timerState2 = new TimerState("RUNNING", 1);
        RUNNING = timerState2;
        TimerState timerState3 = new TimerState("PAUSED", 2);
        PAUSED = timerState3;
        TimerState timerState4 = new TimerState("STOPPED", 3);
        STOPPED = timerState4;
        TimerState timerState5 = new TimerState("FINISHED", 4);
        FINISHED = timerState5;
        TimerState[] timerStateArr = {timerState, timerState2, timerState3, timerState4, timerState5};
        $VALUES = timerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(timerStateArr);
    }

    public static TimerState valueOf(String str) {
        return (TimerState) Enum.valueOf(TimerState.class, str);
    }

    public TimerState(String str, int i) {
    }
}
