package com.ss.android.ugc.aweme.base.widget.bottomsheet.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class BottomSheetPanelState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomSheetPanelState[] $VALUES;
    public static final BottomSheetPanelState STATE_COLLAPSE;
    public static final BottomSheetPanelState STATE_DISMISS;
    public static final BottomSheetPanelState STATE_EXPAND;
    public static final BottomSheetPanelState STATE_SHOW;

    public static EnumEntries<BottomSheetPanelState> getEntries() {
        return $ENTRIES;
    }

    public static BottomSheetPanelState[] values() {
        return (BottomSheetPanelState[]) $VALUES.clone();
    }

    static {
        BottomSheetPanelState bottomSheetPanelState = new BottomSheetPanelState("STATE_SHOW", 0);
        STATE_SHOW = bottomSheetPanelState;
        BottomSheetPanelState bottomSheetPanelState2 = new BottomSheetPanelState("STATE_COLLAPSE", 1);
        STATE_COLLAPSE = bottomSheetPanelState2;
        BottomSheetPanelState bottomSheetPanelState3 = new BottomSheetPanelState("STATE_EXPAND", 2);
        STATE_EXPAND = bottomSheetPanelState3;
        BottomSheetPanelState bottomSheetPanelState4 = new BottomSheetPanelState("STATE_DISMISS", 3);
        STATE_DISMISS = bottomSheetPanelState4;
        BottomSheetPanelState[] bottomSheetPanelStateArr = {bottomSheetPanelState, bottomSheetPanelState2, bottomSheetPanelState3, bottomSheetPanelState4};
        $VALUES = bottomSheetPanelStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomSheetPanelStateArr);
    }

    public static BottomSheetPanelState valueOf(String str) {
        return (BottomSheetPanelState) Enum.valueOf(BottomSheetPanelState.class, str);
    }

    public BottomSheetPanelState(String str, int i) {
    }
}
