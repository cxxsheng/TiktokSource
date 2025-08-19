package com.ss.android.ugc.aweme.search.visualsearch.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class VisualResultState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VisualResultState[] $VALUES;
    public static final VisualResultState NORMAL;
    public static final VisualResultState OCR_SEARCH;
    public static final VisualResultState TEXT_SEARCH;

    public static EnumEntries<VisualResultState> getEntries() {
        return $ENTRIES;
    }

    public static VisualResultState[] values() {
        return (VisualResultState[]) $VALUES.clone();
    }

    static {
        VisualResultState visualResultState = new VisualResultState("NORMAL", 0);
        NORMAL = visualResultState;
        VisualResultState visualResultState2 = new VisualResultState("TEXT_SEARCH", 1);
        TEXT_SEARCH = visualResultState2;
        VisualResultState visualResultState3 = new VisualResultState("OCR_SEARCH", 2);
        OCR_SEARCH = visualResultState3;
        VisualResultState[] visualResultStateArr = {visualResultState, visualResultState2, visualResultState3};
        $VALUES = visualResultStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(visualResultStateArr);
    }

    public static VisualResultState valueOf(String str) {
        return (VisualResultState) Enum.valueOf(VisualResultState.class, str);
    }

    public VisualResultState(String str, int i) {
    }
}
