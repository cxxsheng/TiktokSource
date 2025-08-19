package com.bytedance.ies.ugc.aweme.dito.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class HeadUnfoldState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HeadUnfoldState[] $VALUES;
    public static final HeadUnfoldState STATE_HEAD_FOLD;
    public static final HeadUnfoldState STATE_HEAD_TRANSITION;
    public static final HeadUnfoldState STATE_HEAD_UNFOLD;

    public static EnumEntries<HeadUnfoldState> getEntries() {
        return $ENTRIES;
    }

    public static HeadUnfoldState[] values() {
        return (HeadUnfoldState[]) $VALUES.clone();
    }

    static {
        HeadUnfoldState headUnfoldState = new HeadUnfoldState("STATE_HEAD_FOLD", 0);
        STATE_HEAD_FOLD = headUnfoldState;
        HeadUnfoldState headUnfoldState2 = new HeadUnfoldState("STATE_HEAD_TRANSITION", 1);
        STATE_HEAD_TRANSITION = headUnfoldState2;
        HeadUnfoldState headUnfoldState3 = new HeadUnfoldState("STATE_HEAD_UNFOLD", 2);
        STATE_HEAD_UNFOLD = headUnfoldState3;
        HeadUnfoldState[] headUnfoldStateArr = {headUnfoldState, headUnfoldState2, headUnfoldState3};
        $VALUES = headUnfoldStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(headUnfoldStateArr);
    }

    public static HeadUnfoldState valueOf(String str) {
        return (HeadUnfoldState) Enum.valueOf(HeadUnfoldState.class, str);
    }

    public HeadUnfoldState(String str, int i) {
    }
}
