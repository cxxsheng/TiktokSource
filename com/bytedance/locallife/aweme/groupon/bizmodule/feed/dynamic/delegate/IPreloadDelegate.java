package com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate;

import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public interface IPreloadDelegate {
    void LJII(State state);

    boolean LJIIJJI();

    List<Runnable> LJIIZILJ();

    State getState();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State NORMAL_LOAD;
        public static final State PRE_LOAD;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("PRE_LOAD", 0);
            PRE_LOAD = state;
            State state2 = new State("NORMAL_LOAD", 1);
            NORMAL_LOAD = state2;
            State[] stateArr = {state, state2};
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
