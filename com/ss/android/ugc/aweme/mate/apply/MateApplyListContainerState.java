package com.ss.android.ugc.aweme.mate.apply;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class MateApplyListContainerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MateApplyListContainerState[] $VALUES;
    public static final MateApplyListContainerState CONTENT;
    public static final MateApplyListContainerState EMPTY;
    public static final MateApplyListContainerState ERROR;
    public static final MateApplyListContainerState LOADING;

    public static EnumEntries<MateApplyListContainerState> getEntries() {
        return $ENTRIES;
    }

    public static MateApplyListContainerState[] values() {
        return (MateApplyListContainerState[]) $VALUES.clone();
    }

    static {
        MateApplyListContainerState mateApplyListContainerState = new MateApplyListContainerState("CONTENT", 0);
        CONTENT = mateApplyListContainerState;
        MateApplyListContainerState mateApplyListContainerState2 = new MateApplyListContainerState("LOADING", 1);
        LOADING = mateApplyListContainerState2;
        MateApplyListContainerState mateApplyListContainerState3 = new MateApplyListContainerState("EMPTY", 2);
        EMPTY = mateApplyListContainerState3;
        MateApplyListContainerState mateApplyListContainerState4 = new MateApplyListContainerState("ERROR", 3);
        ERROR = mateApplyListContainerState4;
        MateApplyListContainerState[] mateApplyListContainerStateArr = {mateApplyListContainerState, mateApplyListContainerState2, mateApplyListContainerState3, mateApplyListContainerState4};
        $VALUES = mateApplyListContainerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mateApplyListContainerStateArr);
    }

    public static MateApplyListContainerState valueOf(String str) {
        return (MateApplyListContainerState) Enum.valueOf(MateApplyListContainerState.class, str);
    }

    public MateApplyListContainerState(String str, int i) {
    }
}
