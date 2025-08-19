package com.ss.android.ugc.aweme.port.in.recommend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ State[] $VALUES;
    public static final State FAIL;
    public static final State INIT;
    public static final State START;
    public static final State SUCCESS;

    public static EnumEntries<State> getEntries() {
        return $ENTRIES;
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }

    static {
        State state = new State("INIT", 0);
        INIT = state;
        State state2 = new State("START", 1);
        START = state2;
        State state3 = new State("SUCCESS", 2);
        SUCCESS = state3;
        State state4 = new State("FAIL", 3);
        FAIL = state4;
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
