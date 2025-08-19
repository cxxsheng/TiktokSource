package com.ss.android.ugc.aweme.mate.matelist.list;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class MateListContainerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MateListContainerState[] $VALUES;
    public static final MateListContainerState CONTENT;
    public static final MateListContainerState EMPTY;
    public static final MateListContainerState ERROR;
    public static final MateListContainerState LOADING;

    public static EnumEntries<MateListContainerState> getEntries() {
        return $ENTRIES;
    }

    public static MateListContainerState[] values() {
        return (MateListContainerState[]) $VALUES.clone();
    }

    static {
        MateListContainerState mateListContainerState = new MateListContainerState("CONTENT", 0);
        CONTENT = mateListContainerState;
        MateListContainerState mateListContainerState2 = new MateListContainerState("LOADING", 1);
        LOADING = mateListContainerState2;
        MateListContainerState mateListContainerState3 = new MateListContainerState("EMPTY", 2);
        EMPTY = mateListContainerState3;
        MateListContainerState mateListContainerState4 = new MateListContainerState("ERROR", 3);
        ERROR = mateListContainerState4;
        MateListContainerState[] mateListContainerStateArr = {mateListContainerState, mateListContainerState2, mateListContainerState3, mateListContainerState4};
        $VALUES = mateListContainerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mateListContainerStateArr);
    }

    public static MateListContainerState valueOf(String str) {
        return (MateListContainerState) Enum.valueOf(MateListContainerState.class, str);
    }

    public MateListContainerState(String str, int i) {
    }
}
