package com.bytedance.ies.ugc.aweme.dito.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VisibleState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VisibleState[] $VALUES;
    public static final VisibleState GONE;
    public static final VisibleState VISIBLE;

    public static EnumEntries<VisibleState> getEntries() {
        return $ENTRIES;
    }

    public static VisibleState[] values() {
        return (VisibleState[]) $VALUES.clone();
    }

    static {
        VisibleState visibleState = new VisibleState("VISIBLE", 0);
        VISIBLE = visibleState;
        VisibleState visibleState2 = new VisibleState("GONE", 1);
        GONE = visibleState2;
        VisibleState[] visibleStateArr = {visibleState, visibleState2};
        $VALUES = visibleStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(visibleStateArr);
    }

    public static VisibleState valueOf(String str) {
        return (VisibleState) Enum.valueOf(VisibleState.class, str);
    }

    public VisibleState(String str, int i) {
    }
}
