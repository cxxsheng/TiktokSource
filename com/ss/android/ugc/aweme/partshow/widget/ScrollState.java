package com.ss.android.ugc.aweme.partshow.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ScrollState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollState[] $VALUES;
    public static final ScrollState ANIMATION;
    public static final ScrollState DRAG;
    public static final ScrollState IDLE;

    public static EnumEntries<ScrollState> getEntries() {
        return $ENTRIES;
    }

    public static ScrollState[] values() {
        return (ScrollState[]) $VALUES.clone();
    }

    static {
        ScrollState scrollState = new ScrollState("IDLE", 0);
        IDLE = scrollState;
        ScrollState scrollState2 = new ScrollState("DRAG", 1);
        DRAG = scrollState2;
        ScrollState scrollState3 = new ScrollState("ANIMATION", 2);
        ANIMATION = scrollState3;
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
