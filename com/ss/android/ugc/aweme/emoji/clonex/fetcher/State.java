package com.ss.android.ugc.aweme.emoji.clonex.fetcher;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ State[] $VALUES;
    public static final State FINISH;
    public static final State READY;
    public static final State RUNNABLE;
    public static final State RUNNING;

    public static EnumEntries<State> getEntries() {
        return $ENTRIES;
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }

    static {
        State state = new State("RUNNABLE", 0);
        RUNNABLE = state;
        State state2 = new State("RUNNING", 1);
        RUNNING = state2;
        State state3 = new State("FINISH", 2);
        FINISH = state3;
        State state4 = new State("READY", 3);
        READY = state4;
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
