package com.bytedance.locallife.aweme.groupon.guesslike.view.component.lifecycle.visibility;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ State[] $VALUES;
    public static final State HIDE_1PX;
    public static final State HIDE_ALL;
    public static final State HIDE_PART;
    public static final State SHOW_1PX;
    public static final State SHOW_ALL;
    public static final State SHOW_PART;

    public static EnumEntries<State> getEntries() {
        return $ENTRIES;
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }

    static {
        State state = new State("SHOW_1PX", 0);
        SHOW_1PX = state;
        State state2 = new State("SHOW_PART", 1);
        SHOW_PART = state2;
        State state3 = new State("SHOW_ALL", 2);
        SHOW_ALL = state3;
        State state4 = new State("HIDE_1PX", 3);
        HIDE_1PX = state4;
        State state5 = new State("HIDE_PART", 4);
        HIDE_PART = state5;
        State state6 = new State("HIDE_ALL", 5);
        HIDE_ALL = state6;
        State[] stateArr = {state, state2, state3, state4, state5, state6};
        $VALUES = stateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
    }

    public static State valueOf(String str) {
        return (State) Enum.valueOf(State.class, str);
    }

    public State(String str, int i) {
    }
}
