package com.ss.android.ugc.aweme.localize.debug.history;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ State[] $VALUES;
    public static final State CLOSE;
    public static final State MIN;
    public static final State NORMAL;

    public static EnumEntries<State> getEntries() {
        return $ENTRIES;
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }

    static {
        State state = new State("MIN", 0);
        MIN = state;
        State state2 = new State("CLOSE", 1);
        CLOSE = state2;
        State state3 = new State("NORMAL", 2);
        NORMAL = state3;
        State[] stateArr = {state, state2, state3};
        $VALUES = stateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
    }

    public static State valueOf(String str) {
        return (State) Enum.valueOf(State.class, str);
    }

    public State(String str, int i) {
    }
}
