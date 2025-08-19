package com.ss.android.ugc.aweme.filter.view.api;

import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes24.dex */
public interface IFilterBoxView {
    Observable<Unit> LIZ();

    void hide();

    void show();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State EMPTY;
        public static final State ERROR;
        public static final State LOADING;
        public static final State OK;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("OK", 0);
            OK = state;
            State state2 = new State("LOADING", 1);
            LOADING = state2;
            State state3 = new State("ERROR", 2);
            ERROR = state3;
            State state4 = new State("EMPTY", 3);
            EMPTY = state4;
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
}
