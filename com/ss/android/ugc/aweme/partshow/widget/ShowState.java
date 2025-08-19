package com.ss.android.ugc.aweme.partshow.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class ShowState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowState[] $VALUES;
    public static final ShowState STATE_CLOSE;
    public static final ShowState STATE_FULL;
    public static final ShowState STATE_PART;

    public static EnumEntries<ShowState> getEntries() {
        return $ENTRIES;
    }

    public static ShowState[] values() {
        return (ShowState[]) $VALUES.clone();
    }

    static {
        ShowState showState = new ShowState("STATE_FULL", 0);
        STATE_FULL = showState;
        ShowState showState2 = new ShowState("STATE_PART", 1);
        STATE_PART = showState2;
        ShowState showState3 = new ShowState("STATE_CLOSE", 2);
        STATE_CLOSE = showState3;
        ShowState[] showStateArr = {showState, showState2, showState3};
        $VALUES = showStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showStateArr);
    }

    public static ShowState valueOf(String str) {
        return (ShowState) Enum.valueOf(ShowState.class, str);
    }

    public ShowState(String str, int i) {
    }
}
