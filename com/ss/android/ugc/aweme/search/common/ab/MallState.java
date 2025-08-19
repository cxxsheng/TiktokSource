package com.ss.android.ugc.aweme.search.common.ab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class MallState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallState[] $VALUES;
    public static final MallState DEFAULT;
    public static final MallState FOLD;
    public static final MallState FULL;
    public static final MallState HOLD;

    public static EnumEntries<MallState> getEntries() {
        return $ENTRIES;
    }

    public static MallState[] values() {
        return (MallState[]) $VALUES.clone();
    }

    static {
        MallState mallState = new MallState("DEFAULT", 0);
        DEFAULT = mallState;
        MallState mallState2 = new MallState("FOLD", 1);
        FOLD = mallState2;
        MallState mallState3 = new MallState("HOLD", 2);
        HOLD = mallState3;
        MallState mallState4 = new MallState("FULL", 3);
        FULL = mallState4;
        MallState[] mallStateArr = {mallState, mallState2, mallState3, mallState4};
        $VALUES = mallStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallStateArr);
    }

    public static MallState valueOf(String str) {
        return (MallState) Enum.valueOf(MallState.class, str);
    }

    public MallState(String str, int i) {
    }
}
