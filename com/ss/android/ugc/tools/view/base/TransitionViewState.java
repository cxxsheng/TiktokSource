package com.ss.android.ugc.tools.view.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class TransitionViewState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TransitionViewState[] $VALUES;
    public static final TransitionViewState HIDDEN;
    public static final TransitionViewState PRE_HIDE;
    public static final TransitionViewState PRE_SHOW;
    public static final TransitionViewState SHOWN;

    public static EnumEntries<TransitionViewState> getEntries() {
        return $ENTRIES;
    }

    public static TransitionViewState[] values() {
        return (TransitionViewState[]) $VALUES.clone();
    }

    static {
        TransitionViewState transitionViewState = new TransitionViewState("PRE_SHOW", 0);
        PRE_SHOW = transitionViewState;
        TransitionViewState transitionViewState2 = new TransitionViewState("SHOWN", 1);
        SHOWN = transitionViewState2;
        TransitionViewState transitionViewState3 = new TransitionViewState("PRE_HIDE", 2);
        PRE_HIDE = transitionViewState3;
        TransitionViewState transitionViewState4 = new TransitionViewState("HIDDEN", 3);
        HIDDEN = transitionViewState4;
        TransitionViewState[] transitionViewStateArr = {transitionViewState, transitionViewState2, transitionViewState3, transitionViewState4};
        $VALUES = transitionViewStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transitionViewStateArr);
    }

    public static TransitionViewState valueOf(String str) {
        return (TransitionViewState) Enum.valueOf(TransitionViewState.class, str);
    }

    public TransitionViewState(String str, int i) {
    }
}
