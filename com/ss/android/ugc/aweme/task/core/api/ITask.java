package com.ss.android.ugc.aweme.task.core.api;

import X.C1102420egX;
import X.C1103920eix;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes19.dex */
public interface ITask {
    public static final C1102420egX LIZ = C1102420egX.LIZ;

    Lifecycle LIZ();

    void LIZIZ(State state);

    void LJ(Lifecycle lifecycle);

    State LJFF();

    C1103920eix LJII();

    String getTaskKey();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Lifecycle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Lifecycle[] $VALUES;
        public static final Lifecycle ACTIVE;
        public static final Lifecycle EXPIRED;
        public static final Lifecycle INIT;

        public static EnumEntries<Lifecycle> getEntries() {
            return $ENTRIES;
        }

        public static Lifecycle[] values() {
            return (Lifecycle[]) $VALUES.clone();
        }

        static {
            Lifecycle lifecycle = new Lifecycle("INIT", 0);
            INIT = lifecycle;
            Lifecycle lifecycle2 = new Lifecycle("ACTIVE", 1);
            ACTIVE = lifecycle2;
            Lifecycle lifecycle3 = new Lifecycle("EXPIRED", 2);
            EXPIRED = lifecycle3;
            Lifecycle[] lifecycleArr = {lifecycle, lifecycle2, lifecycle3};
            $VALUES = lifecycleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lifecycleArr);
        }

        public static Lifecycle valueOf(String str) {
            return (Lifecycle) Enum.valueOf(Lifecycle.class, str);
        }

        public Lifecycle(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State ERROR;
        public static final State FINISH;
        public static final State INIT;
        public static final State PAUSE;
        public static final State RUNNING;
        public static final State START;
        public static final State STOP;
        public static final State SUBMITTED;
        public static final State SUBMITTING;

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
            State state3 = new State("RUNNING", 2);
            RUNNING = state3;
            State state4 = new State("PAUSE", 3);
            PAUSE = state4;
            State state5 = new State("STOP", 4);
            STOP = state5;
            State state6 = new State("SUBMITTING", 5);
            SUBMITTING = state6;
            State state7 = new State("SUBMITTED", 6);
            SUBMITTED = state7;
            State state8 = new State("FINISH", 7);
            FINISH = state8;
            State state9 = new State("ERROR", 8);
            ERROR = state9;
            State[] stateArr = {state, state2, state3, state4, state5, state6, state7, state8, state9};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }
}
