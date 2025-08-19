package com.ss.ugc.android.editor.track.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class HorizontallyState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HorizontallyState[] $VALUES;
    public static final HorizontallyState LEFT;
    public static final HorizontallyState NULL;
    public static final HorizontallyState RIGHT;

    public static EnumEntries<HorizontallyState> getEntries() {
        return $ENTRIES;
    }

    public static HorizontallyState[] values() {
        return (HorizontallyState[]) $VALUES.clone();
    }

    static {
        HorizontallyState horizontallyState = new HorizontallyState("NULL", 0);
        NULL = horizontallyState;
        HorizontallyState horizontallyState2 = new HorizontallyState("LEFT", 1);
        LEFT = horizontallyState2;
        HorizontallyState horizontallyState3 = new HorizontallyState("RIGHT", 2);
        RIGHT = horizontallyState3;
        HorizontallyState[] horizontallyStateArr = {horizontallyState, horizontallyState2, horizontallyState3};
        $VALUES = horizontallyStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(horizontallyStateArr);
    }

    public static HorizontallyState valueOf(String str) {
        return (HorizontallyState) Enum.valueOf(HorizontallyState.class, str);
    }

    public HorizontallyState(String str, int i) {
    }
}
