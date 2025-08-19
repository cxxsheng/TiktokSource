package com.ss.android.ugc.aweme.main;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MainBottomTabShadowStateChangedEvent {
    public final State LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CLICK;
        public static final State GONE;
        public static final State VISIBLE;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("GONE", 0);
            GONE = state;
            State state2 = new State("VISIBLE", 1);
            VISIBLE = state2;
            State state3 = new State("CLICK", 2);
            CLICK = state3;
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

    public MainBottomTabShadowStateChangedEvent(State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }
}
