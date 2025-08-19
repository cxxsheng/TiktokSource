package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class SelectedState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectedState[] $VALUES;
    public static final SelectedState HIDE;
    public static final SelectedState SELECTED;
    public static final SelectedState UNSELECTED;

    public static EnumEntries<SelectedState> getEntries() {
        return $ENTRIES;
    }

    public static SelectedState[] values() {
        return (SelectedState[]) $VALUES.clone();
    }

    static {
        SelectedState selectedState = new SelectedState("SELECTED", 0);
        SELECTED = selectedState;
        SelectedState selectedState2 = new SelectedState("UNSELECTED", 1);
        UNSELECTED = selectedState2;
        SelectedState selectedState3 = new SelectedState("HIDE", 2);
        HIDE = selectedState3;
        SelectedState[] selectedStateArr = {selectedState, selectedState2, selectedState3};
        $VALUES = selectedStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectedStateArr);
    }

    public static SelectedState valueOf(String str) {
        return (SelectedState) Enum.valueOf(SelectedState.class, str);
    }

    public SelectedState(String str, int i) {
    }
}
