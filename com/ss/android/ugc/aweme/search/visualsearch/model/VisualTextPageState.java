package com.ss.android.ugc.aweme.search.visualsearch.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class VisualTextPageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VisualTextPageState[] $VALUES;
    public static final VisualTextPageState RESULT;
    public static final VisualTextPageState SUG;

    public static EnumEntries<VisualTextPageState> getEntries() {
        return $ENTRIES;
    }

    public static VisualTextPageState[] values() {
        return (VisualTextPageState[]) $VALUES.clone();
    }

    static {
        VisualTextPageState visualTextPageState = new VisualTextPageState("RESULT", 0);
        RESULT = visualTextPageState;
        VisualTextPageState visualTextPageState2 = new VisualTextPageState("SUG", 1);
        SUG = visualTextPageState2;
        VisualTextPageState[] visualTextPageStateArr = {visualTextPageState, visualTextPageState2};
        $VALUES = visualTextPageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(visualTextPageStateArr);
    }

    public static VisualTextPageState valueOf(String str) {
        return (VisualTextPageState) Enum.valueOf(VisualTextPageState.class, str);
    }

    public VisualTextPageState(String str, int i) {
    }
}
