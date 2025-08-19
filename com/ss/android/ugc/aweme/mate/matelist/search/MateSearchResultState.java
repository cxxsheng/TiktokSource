package com.ss.android.ugc.aweme.mate.matelist.search;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class MateSearchResultState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MateSearchResultState[] $VALUES;
    public static final MateSearchResultState Empty;
    public static final MateSearchResultState Idle;
    public static final MateSearchResultState NotEmpty;

    public static EnumEntries<MateSearchResultState> getEntries() {
        return $ENTRIES;
    }

    public static MateSearchResultState[] values() {
        return (MateSearchResultState[]) $VALUES.clone();
    }

    static {
        MateSearchResultState mateSearchResultState = new MateSearchResultState("Idle", 0);
        Idle = mateSearchResultState;
        MateSearchResultState mateSearchResultState2 = new MateSearchResultState("Empty", 1);
        Empty = mateSearchResultState2;
        MateSearchResultState mateSearchResultState3 = new MateSearchResultState("NotEmpty", 2);
        NotEmpty = mateSearchResultState3;
        MateSearchResultState[] mateSearchResultStateArr = {mateSearchResultState, mateSearchResultState2, mateSearchResultState3};
        $VALUES = mateSearchResultStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mateSearchResultStateArr);
    }

    public static MateSearchResultState valueOf(String str) {
        return (MateSearchResultState) Enum.valueOf(MateSearchResultState.class, str);
    }

    public MateSearchResultState(String str, int i) {
    }
}
