package com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class CountDownState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CountDownState[] $VALUES;
    public static final CountDownState AVOID;
    public static final CountDownState AVOID_PAUSED;
    public static final CountDownState COUNTDOWN;
    public static final CountDownState COUNTDOWN_PAUSED;
    public static final CountDownState END;
    public static final CountDownState INIT;
    public static final CountDownState PLAY_OVER;
    public static final CountDownState POLLING;
    public static final CountDownState POLLING_PAUSED;

    public static EnumEntries<CountDownState> getEntries() {
        return $ENTRIES;
    }

    public static CountDownState[] values() {
        return (CountDownState[]) $VALUES.clone();
    }

    static {
        CountDownState countDownState = new CountDownState("INIT", 0);
        INIT = countDownState;
        CountDownState countDownState2 = new CountDownState("PLAY_OVER", 1);
        PLAY_OVER = countDownState2;
        CountDownState countDownState3 = new CountDownState("COUNTDOWN", 2);
        COUNTDOWN = countDownState3;
        CountDownState countDownState4 = new CountDownState("COUNTDOWN_PAUSED", 3);
        COUNTDOWN_PAUSED = countDownState4;
        CountDownState countDownState5 = new CountDownState("AVOID", 4);
        AVOID = countDownState5;
        CountDownState countDownState6 = new CountDownState("AVOID_PAUSED", 5);
        AVOID_PAUSED = countDownState6;
        CountDownState countDownState7 = new CountDownState("POLLING", 6);
        POLLING = countDownState7;
        CountDownState countDownState8 = new CountDownState("POLLING_PAUSED", 7);
        POLLING_PAUSED = countDownState8;
        CountDownState countDownState9 = new CountDownState("END", 8);
        END = countDownState9;
        CountDownState[] countDownStateArr = {countDownState, countDownState2, countDownState3, countDownState4, countDownState5, countDownState6, countDownState7, countDownState8, countDownState9};
        $VALUES = countDownStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(countDownStateArr);
    }

    public static CountDownState valueOf(String str) {
        return (CountDownState) Enum.valueOf(CountDownState.class, str);
    }

    public CountDownState(String str, int i) {
    }
}
