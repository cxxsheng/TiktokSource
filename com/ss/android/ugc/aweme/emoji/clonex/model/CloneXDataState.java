package com.ss.android.ugc.aweme.emoji.clonex.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CloneXDataState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloneXDataState[] $VALUES;
    public static final CloneXDataState ERROR;
    public static final CloneXDataState LOADING;
    public static final CloneXDataState NORMAL;

    public static EnumEntries<CloneXDataState> getEntries() {
        return $ENTRIES;
    }

    public static CloneXDataState[] values() {
        return (CloneXDataState[]) $VALUES.clone();
    }

    static {
        CloneXDataState cloneXDataState = new CloneXDataState("NORMAL", 0);
        NORMAL = cloneXDataState;
        CloneXDataState cloneXDataState2 = new CloneXDataState("ERROR", 1);
        ERROR = cloneXDataState2;
        CloneXDataState cloneXDataState3 = new CloneXDataState("LOADING", 2);
        LOADING = cloneXDataState3;
        CloneXDataState[] cloneXDataStateArr = {cloneXDataState, cloneXDataState2, cloneXDataState3};
        $VALUES = cloneXDataStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cloneXDataStateArr);
    }

    public static CloneXDataState valueOf(String str) {
        return (CloneXDataState) Enum.valueOf(CloneXDataState.class, str);
    }

    public CloneXDataState(String str, int i) {
    }
}
