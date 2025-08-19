package com.ss.android.ugc.aweme.live_ad.room.bottom_right;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class BottomRightWidgetState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomRightWidgetState[] $VALUES;
    public static final BottomRightWidgetState DISMISS;
    public static final BottomRightWidgetState INVALID;
    public static final BottomRightWidgetState PENDING;
    public static final BottomRightWidgetState SHOW;
    public static final BottomRightWidgetState SHOW_FAIL;

    public static EnumEntries<BottomRightWidgetState> getEntries() {
        return $ENTRIES;
    }

    public static BottomRightWidgetState[] values() {
        return (BottomRightWidgetState[]) $VALUES.clone();
    }

    static {
        BottomRightWidgetState bottomRightWidgetState = new BottomRightWidgetState("PENDING", 0);
        PENDING = bottomRightWidgetState;
        BottomRightWidgetState bottomRightWidgetState2 = new BottomRightWidgetState("SHOW", 1);
        SHOW = bottomRightWidgetState2;
        BottomRightWidgetState bottomRightWidgetState3 = new BottomRightWidgetState("SHOW_FAIL", 2);
        SHOW_FAIL = bottomRightWidgetState3;
        BottomRightWidgetState bottomRightWidgetState4 = new BottomRightWidgetState("DISMISS", 3);
        DISMISS = bottomRightWidgetState4;
        BottomRightWidgetState bottomRightWidgetState5 = new BottomRightWidgetState("INVALID", 4);
        INVALID = bottomRightWidgetState5;
        BottomRightWidgetState[] bottomRightWidgetStateArr = {bottomRightWidgetState, bottomRightWidgetState2, bottomRightWidgetState3, bottomRightWidgetState4, bottomRightWidgetState5};
        $VALUES = bottomRightWidgetStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomRightWidgetStateArr);
    }

    public static BottomRightWidgetState valueOf(String str) {
        return (BottomRightWidgetState) Enum.valueOf(BottomRightWidgetState.class, str);
    }

    public BottomRightWidgetState(String str, int i) {
    }
}
