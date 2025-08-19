package com.ss.android.ugc.aweme.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class IntensityChangeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IntensityChangeState[] $VALUES;
    public static final IntensityChangeState CHANGE_FINISH;
    public static final IntensityChangeState CHANGE_ING;
    public static final IntensityChangeState CHANGE_START;

    public static EnumEntries<IntensityChangeState> getEntries() {
        return $ENTRIES;
    }

    public static IntensityChangeState[] values() {
        return (IntensityChangeState[]) $VALUES.clone();
    }

    static {
        IntensityChangeState intensityChangeState = new IntensityChangeState("CHANGE_START", 0);
        CHANGE_START = intensityChangeState;
        IntensityChangeState intensityChangeState2 = new IntensityChangeState("CHANGE_ING", 1);
        CHANGE_ING = intensityChangeState2;
        IntensityChangeState intensityChangeState3 = new IntensityChangeState("CHANGE_FINISH", 2);
        CHANGE_FINISH = intensityChangeState3;
        IntensityChangeState[] intensityChangeStateArr = {intensityChangeState, intensityChangeState2, intensityChangeState3};
        $VALUES = intensityChangeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(intensityChangeStateArr);
    }

    public static IntensityChangeState valueOf(String str) {
        return (IntensityChangeState) Enum.valueOf(IntensityChangeState.class, str);
    }

    public IntensityChangeState(String str, int i) {
    }
}
