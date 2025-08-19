package com.ss.ugc.android.editor.track.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class ScrollState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollState[] $VALUES;
    public static final ScrollState DRAGGING;
    public static final ScrollState IDLE;
    public static final ScrollState SETTLING;

    public static EnumEntries<ScrollState> getEntries() {
        return $ENTRIES;
    }

    public static ScrollState[] values() {
        return (ScrollState[]) $VALUES.clone();
    }

    static {
        ScrollState scrollState = new ScrollState("IDLE", 0);
        IDLE = scrollState;
        ScrollState scrollState2 = new ScrollState("DRAGGING", 1);
        DRAGGING = scrollState2;
        ScrollState scrollState3 = new ScrollState("SETTLING", 2);
        SETTLING = scrollState3;
        ScrollState[] scrollStateArr = {scrollState, scrollState2, scrollState3};
        $VALUES = scrollStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollStateArr);
    }

    public static ScrollState valueOf(String str) {
        return (ScrollState) Enum.valueOf(ScrollState.class, str);
    }

    public ScrollState(String str, int i) {
    }
}
