package com.ss.android.ugc.pendant.config;

import X.C1130920fQV;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class PendantState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PendantState[] $VALUES;
    public static final PendantState COOL_DOWN;
    public static final PendantState COUNT_DOWN;
    public static final C1130920fQV Companion;
    public static final PendantState FINISH;
    public static final PendantState UNKNOWN;

    public static EnumEntries<PendantState> getEntries() {
        return $ENTRIES;
    }

    public static PendantState[] values() {
        return (PendantState[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0fQV] */
    static {
        PendantState pendantState = new PendantState("COUNT_DOWN", 0);
        COUNT_DOWN = pendantState;
        PendantState pendantState2 = new PendantState("COOL_DOWN", 1);
        COOL_DOWN = pendantState2;
        PendantState pendantState3 = new PendantState("FINISH", 2);
        FINISH = pendantState3;
        PendantState pendantState4 = new PendantState("UNKNOWN", 3);
        UNKNOWN = pendantState4;
        PendantState[] pendantStateArr = {pendantState, pendantState2, pendantState3, pendantState4};
        $VALUES = pendantStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pendantStateArr);
        Companion = new Object() { // from class: X.0fQV
        };
    }

    public static PendantState valueOf(String str) {
        return (PendantState) Enum.valueOf(PendantState.class, str);
    }

    public PendantState(String str, int i) {
    }
}
