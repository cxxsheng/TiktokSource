package com.ss.android.ugc.aweme.search.common.ab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ReverseAnimationState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReverseAnimationState[] $VALUES;
    public static final ReverseAnimationState END;
    public static final ReverseAnimationState INIT;
    public static final ReverseAnimationState START;
    public final int value;

    public static EnumEntries<ReverseAnimationState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ReverseAnimationState[] values() {
        return (ReverseAnimationState[]) $VALUES.clone();
    }

    static {
        ReverseAnimationState reverseAnimationState = new ReverseAnimationState("INIT", 0, 0);
        INIT = reverseAnimationState;
        ReverseAnimationState reverseAnimationState2 = new ReverseAnimationState("START", 1, 1);
        START = reverseAnimationState2;
        ReverseAnimationState reverseAnimationState3 = new ReverseAnimationState("END", 2, 2);
        END = reverseAnimationState3;
        ReverseAnimationState[] reverseAnimationStateArr = {reverseAnimationState, reverseAnimationState2, reverseAnimationState3};
        $VALUES = reverseAnimationStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reverseAnimationStateArr);
    }

    public static ReverseAnimationState valueOf(String str) {
        return (ReverseAnimationState) Enum.valueOf(ReverseAnimationState.class, str);
    }

    public ReverseAnimationState(String str, int i, int i2) {
        this.value = i2;
    }
}
