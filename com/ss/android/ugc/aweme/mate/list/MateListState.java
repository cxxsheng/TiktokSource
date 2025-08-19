package com.ss.android.ugc.aweme.mate.list;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class MateListState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MateListState[] $VALUES;
    public static final MateListState Content;
    public static final MateListState Empty;
    public static final MateListState Error;
    public static final MateListState Init;
    public static final MateListState Loading;

    public static EnumEntries<MateListState> getEntries() {
        return $ENTRIES;
    }

    public static MateListState[] values() {
        return (MateListState[]) $VALUES.clone();
    }

    static {
        MateListState mateListState = new MateListState("Init", 0);
        Init = mateListState;
        MateListState mateListState2 = new MateListState("Content", 1);
        Content = mateListState2;
        MateListState mateListState3 = new MateListState("Loading", 2);
        Loading = mateListState3;
        MateListState mateListState4 = new MateListState("Empty", 3);
        Empty = mateListState4;
        MateListState mateListState5 = new MateListState("Error", 4);
        Error = mateListState5;
        MateListState[] mateListStateArr = {mateListState, mateListState2, mateListState3, mateListState4, mateListState5};
        $VALUES = mateListStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mateListStateArr);
    }

    public static MateListState valueOf(String str) {
        return (MateListState) Enum.valueOf(MateListState.class, str);
    }

    public MateListState(String str, int i) {
    }
}
