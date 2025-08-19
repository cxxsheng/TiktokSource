package com.ixigua.create.publish.video.coverpick.other;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class TouchState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TouchState[] $VALUES;
    public static final TouchState REST;
    public static final TouchState SCROLLING;

    public static EnumEntries<TouchState> getEntries() {
        return $ENTRIES;
    }

    public static TouchState[] values() {
        return (TouchState[]) $VALUES.clone();
    }

    static {
        TouchState touchState = new TouchState("REST", 0);
        REST = touchState;
        TouchState touchState2 = new TouchState("SCROLLING", 1);
        SCROLLING = touchState2;
        TouchState[] touchStateArr = {touchState, touchState2};
        $VALUES = touchStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(touchStateArr);
    }

    public static TouchState valueOf(String str) {
        return (TouchState) Enum.valueOf(TouchState.class, str);
    }

    public TouchState(String str, int i) {
    }
}
