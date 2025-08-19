package com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CountDownTaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CountDownTaskState[] $VALUES;
    public static final CountDownTaskState END;
    public static final CountDownTaskState INIT;
    public static final CountDownTaskState PAUSED;
    public static final CountDownTaskState RUNNING;

    public static EnumEntries<CountDownTaskState> getEntries() {
        return $ENTRIES;
    }

    public static CountDownTaskState[] values() {
        return (CountDownTaskState[]) $VALUES.clone();
    }

    static {
        CountDownTaskState countDownTaskState = new CountDownTaskState("INIT", 0);
        INIT = countDownTaskState;
        CountDownTaskState countDownTaskState2 = new CountDownTaskState("RUNNING", 1);
        RUNNING = countDownTaskState2;
        CountDownTaskState countDownTaskState3 = new CountDownTaskState("PAUSED", 2);
        PAUSED = countDownTaskState3;
        CountDownTaskState countDownTaskState4 = new CountDownTaskState("END", 3);
        END = countDownTaskState4;
        CountDownTaskState[] countDownTaskStateArr = {countDownTaskState, countDownTaskState2, countDownTaskState3, countDownTaskState4};
        $VALUES = countDownTaskStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(countDownTaskStateArr);
    }

    public static CountDownTaskState valueOf(String str) {
        return (CountDownTaskState) Enum.valueOf(CountDownTaskState.class, str);
    }

    public CountDownTaskState(String str, int i) {
    }
}
