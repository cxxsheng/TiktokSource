package com.bytedance.ies.ezlist.adapter.footer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class FooterState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FooterState[] $VALUES;
    public static final FooterState LOAD_STATE_ERROR;
    public static final FooterState LOAD_STATE_HAS_MORE;
    public static final FooterState LOAD_STATE_LOADING;
    public static final FooterState LOAD_STATE_NORMAL;
    public static final FooterState LOAD_STATE_NO_MORE;

    public static EnumEntries<FooterState> getEntries() {
        return $ENTRIES;
    }

    public static FooterState[] values() {
        return (FooterState[]) $VALUES.clone();
    }

    static {
        FooterState footerState = new FooterState("LOAD_STATE_HAS_MORE", 0);
        LOAD_STATE_HAS_MORE = footerState;
        FooterState footerState2 = new FooterState("LOAD_STATE_NO_MORE", 1);
        LOAD_STATE_NO_MORE = footerState2;
        FooterState footerState3 = new FooterState("LOAD_STATE_LOADING", 2);
        LOAD_STATE_LOADING = footerState3;
        FooterState footerState4 = new FooterState("LOAD_STATE_ERROR", 3);
        LOAD_STATE_ERROR = footerState4;
        FooterState footerState5 = new FooterState("LOAD_STATE_NORMAL", 4);
        LOAD_STATE_NORMAL = footerState5;
        FooterState[] footerStateArr = {footerState, footerState2, footerState3, footerState4, footerState5};
        $VALUES = footerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(footerStateArr);
    }

    public static FooterState valueOf(String str) {
        return (FooterState) Enum.valueOf(FooterState.class, str);
    }

    public FooterState(String str, int i) {
    }
}
