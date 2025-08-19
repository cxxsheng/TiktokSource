package com.ss.android.ugc.aweme.friends.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class MateObdCardInsertState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MateObdCardInsertState[] $VALUES;
    public static final MateObdCardInsertState DECISION_INSERT;
    public static final MateObdCardInsertState DECISION_MAKING_WAIT_FEED;
    public static final MateObdCardInsertState DECISION_MAKING_WAIT_REC;
    public static final MateObdCardInsertState DECISION_NO_INSERT;
    public static final MateObdCardInsertState NONE;

    public static EnumEntries<MateObdCardInsertState> getEntries() {
        return $ENTRIES;
    }

    public static MateObdCardInsertState[] values() {
        return (MateObdCardInsertState[]) $VALUES.clone();
    }

    static {
        MateObdCardInsertState mateObdCardInsertState = new MateObdCardInsertState("NONE", 0);
        NONE = mateObdCardInsertState;
        MateObdCardInsertState mateObdCardInsertState2 = new MateObdCardInsertState("DECISION_MAKING_WAIT_FEED", 1);
        DECISION_MAKING_WAIT_FEED = mateObdCardInsertState2;
        MateObdCardInsertState mateObdCardInsertState3 = new MateObdCardInsertState("DECISION_MAKING_WAIT_REC", 2);
        DECISION_MAKING_WAIT_REC = mateObdCardInsertState3;
        MateObdCardInsertState mateObdCardInsertState4 = new MateObdCardInsertState("DECISION_NO_INSERT", 3);
        DECISION_NO_INSERT = mateObdCardInsertState4;
        MateObdCardInsertState mateObdCardInsertState5 = new MateObdCardInsertState("DECISION_INSERT", 4);
        DECISION_INSERT = mateObdCardInsertState5;
        MateObdCardInsertState[] mateObdCardInsertStateArr = {mateObdCardInsertState, mateObdCardInsertState2, mateObdCardInsertState3, mateObdCardInsertState4, mateObdCardInsertState5};
        $VALUES = mateObdCardInsertStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mateObdCardInsertStateArr);
    }

    public static MateObdCardInsertState valueOf(String str) {
        return (MateObdCardInsertState) Enum.valueOf(MateObdCardInsertState.class, str);
    }

    public MateObdCardInsertState(String str, int i) {
    }
}
