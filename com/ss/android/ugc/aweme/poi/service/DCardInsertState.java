package com.ss.android.ugc.aweme.poi.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DCardInsertState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DCardInsertState[] $VALUES;
    public static final DCardInsertState INSERTED;
    public static final DCardInsertState LOADING;
    public static final DCardInsertState NOT_LOAD;
    public static final DCardInsertState REJECT;

    public static EnumEntries<DCardInsertState> getEntries() {
        return $ENTRIES;
    }

    public static DCardInsertState[] values() {
        return (DCardInsertState[]) $VALUES.clone();
    }

    static {
        DCardInsertState dCardInsertState = new DCardInsertState("NOT_LOAD", 0);
        NOT_LOAD = dCardInsertState;
        DCardInsertState dCardInsertState2 = new DCardInsertState("LOADING", 1);
        LOADING = dCardInsertState2;
        DCardInsertState dCardInsertState3 = new DCardInsertState("INSERTED", 2);
        INSERTED = dCardInsertState3;
        DCardInsertState dCardInsertState4 = new DCardInsertState("REJECT", 3);
        REJECT = dCardInsertState4;
        DCardInsertState[] dCardInsertStateArr = {dCardInsertState, dCardInsertState2, dCardInsertState3, dCardInsertState4};
        $VALUES = dCardInsertStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dCardInsertStateArr);
    }

    public static DCardInsertState valueOf(String str) {
        return (DCardInsertState) Enum.valueOf(DCardInsertState.class, str);
    }

    public DCardInsertState(String str, int i) {
    }
}
