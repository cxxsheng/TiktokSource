package com.ss.android.ugc.aweme.payment.qpresenter.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ State[] $VALUES;
    public static final State AFTER_PREVIEW;
    public static final State BEFORE_PREVIEW;
    public static final State NONE;
    public static final State PREVIEWING;

    public static EnumEntries<State> getEntries() {
        return $ENTRIES;
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }

    static {
        State state = new State("BEFORE_PREVIEW", 0);
        BEFORE_PREVIEW = state;
        State state2 = new State("PREVIEWING", 1);
        PREVIEWING = state2;
        State state3 = new State("AFTER_PREVIEW", 2);
        AFTER_PREVIEW = state3;
        State state4 = new State("NONE", 3);
        NONE = state4;
        State[] stateArr = {state, state2, state3, state4};
        $VALUES = stateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
    }

    public static State valueOf(String str) {
        return (State) Enum.valueOf(State.class, str);
    }

    public State(String str, int i) {
    }
}
