package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LVideoVipState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LVideoVipState[] $VALUES;
    public static final LVideoVipState NONE;
    public static final LVideoVipState PREVIEW_DOUBLE;
    public static final LVideoVipState PREVIEW_SINGLE_HIGHLIGHT;
    public static final LVideoVipState PREVIEW_SINGLE_NORMAL;

    public static EnumEntries<LVideoVipState> getEntries() {
        return $ENTRIES;
    }

    public static LVideoVipState[] values() {
        return (LVideoVipState[]) $VALUES.clone();
    }

    static {
        LVideoVipState lVideoVipState = new LVideoVipState("NONE", 0);
        NONE = lVideoVipState;
        LVideoVipState lVideoVipState2 = new LVideoVipState("PREVIEW_SINGLE_NORMAL", 1);
        PREVIEW_SINGLE_NORMAL = lVideoVipState2;
        LVideoVipState lVideoVipState3 = new LVideoVipState("PREVIEW_SINGLE_HIGHLIGHT", 2);
        PREVIEW_SINGLE_HIGHLIGHT = lVideoVipState3;
        LVideoVipState lVideoVipState4 = new LVideoVipState("PREVIEW_DOUBLE", 3);
        PREVIEW_DOUBLE = lVideoVipState4;
        LVideoVipState[] lVideoVipStateArr = {lVideoVipState, lVideoVipState2, lVideoVipState3, lVideoVipState4};
        $VALUES = lVideoVipStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lVideoVipStateArr);
    }

    public static LVideoVipState valueOf(String str) {
        return (LVideoVipState) Enum.valueOf(LVideoVipState.class, str);
    }

    public LVideoVipState(String str, int i) {
    }
}
