package com.ss.android.ugc.aweme.interaction.api.mention.userlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AtListState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtListState[] $VALUES;
    public static final AtListState EMPTY;
    public static final AtListState ERROR;
    public static final AtListState LOADING;
    public static final AtListState SUCCESS;

    public static EnumEntries<AtListState> getEntries() {
        return $ENTRIES;
    }

    public static AtListState[] values() {
        return (AtListState[]) $VALUES.clone();
    }

    static {
        AtListState atListState = new AtListState("SUCCESS", 0);
        SUCCESS = atListState;
        AtListState atListState2 = new AtListState("LOADING", 1);
        LOADING = atListState2;
        AtListState atListState3 = new AtListState("EMPTY", 2);
        EMPTY = atListState3;
        AtListState atListState4 = new AtListState("ERROR", 3);
        ERROR = atListState4;
        AtListState[] atListStateArr = {atListState, atListState2, atListState3, atListState4};
        $VALUES = atListStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atListStateArr);
    }

    public static AtListState valueOf(String str) {
        return (AtListState) Enum.valueOf(AtListState.class, str);
    }

    public AtListState(String str, int i) {
    }
}
