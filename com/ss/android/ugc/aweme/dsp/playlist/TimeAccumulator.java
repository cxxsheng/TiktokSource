package com.ss.android.ugc.aweme.dsp.playlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes42.dex */
public final class TimeAccumulator {
    public long LIZ;
    public long LIZIZ;
    public State LIZJ = State.Init;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State Init;
        public static final State Pause;
        public static final State Start;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("Init", 0);
            Init = state;
            State state2 = new State("Start", 1);
            Start = state2;
            State state3 = new State("Pause", 2);
            Pause = state3;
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

    public final synchronized void LIZ() {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = State.Init;
    }
}
