package com.ss.android.ugc.aweme.im.streak.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class StreakState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StreakState[] $VALUES;
    public static final StreakState GRAY;
    public static final StreakState LIGHT;
    public static final StreakState LIGHT_DOWN;
    public static final StreakState RECOVER;
    public final int state;

    public static EnumEntries<StreakState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static StreakState[] values() {
        return (StreakState[]) $VALUES.clone();
    }

    static {
        StreakState streakState = new StreakState("LIGHT", 0, 1);
        LIGHT = streakState;
        StreakState streakState2 = new StreakState("GRAY", 1, 2);
        GRAY = streakState2;
        StreakState streakState3 = new StreakState("RECOVER", 2, 3);
        RECOVER = streakState3;
        StreakState streakState4 = new StreakState("LIGHT_DOWN", 3, 4);
        LIGHT_DOWN = streakState4;
        StreakState[] streakStateArr = {streakState, streakState2, streakState3, streakState4};
        $VALUES = streakStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(streakStateArr);
    }

    public static StreakState valueOf(String str) {
        return (StreakState) Enum.valueOf(StreakState.class, str);
    }

    public StreakState(String str, int i, int i2) {
        this.state = i2;
    }
}
