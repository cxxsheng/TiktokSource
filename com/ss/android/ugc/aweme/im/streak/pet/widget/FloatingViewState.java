package com.ss.android.ugc.aweme.im.streak.pet.widget;

import X.C970260bFN;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FloatingViewState {
    public final State LIZ;
    public final C970260bFN LIZIZ;
    public final String LIZJ;
    public final State LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public FloatingViewState() {
        this((State) null, (C970260bFN) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatingViewState)) {
            return false;
        }
        FloatingViewState floatingViewState = (FloatingViewState) obj;
        return this.LIZ == floatingViewState.LIZ && Intrinsics.areEqual(this.LIZIZ, floatingViewState.LIZIZ) && Intrinsics.areEqual(this.LIZJ, floatingViewState.LIZJ) && this.LIZLLL == floatingViewState.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C970260bFN c970260bFN = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c970260bFN == null ? 0 : c970260bFN.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        State state = this.LIZLLL;
        return iHashCode3 + (state != null ? state.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatingViewState(state=");
        sb.append(this.LIZ);
        sb.append(", dataContext=");
        sb.append(this.LIZIZ);
        sb.append(", msg=");
        sb.append(this.LIZJ);
        sb.append(", lastState=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CHECK_INIT;
        public static final State CHECK_SHOW;
        public static final State HIDE;
        public static final State INITIALIZED;
        public static final State INITIALIZED_FAILED;
        public static final State INITIALIZING;
        public static final State NOT_INITIALIZED;
        public static final State SHOW;
        public final int value;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("HIDE", 0, -2);
            HIDE = state;
            State state2 = new State("NOT_INITIALIZED", 1, -1);
            NOT_INITIALIZED = state2;
            State state3 = new State("INITIALIZED_FAILED", 2, 0);
            INITIALIZED_FAILED = state3;
            State state4 = new State("CHECK_INIT", 3, 1);
            CHECK_INIT = state4;
            State state5 = new State("INITIALIZING", 4, 2);
            INITIALIZING = state5;
            State state6 = new State("INITIALIZED", 5, 3);
            INITIALIZED = state6;
            State state7 = new State("CHECK_SHOW", 6, 4);
            CHECK_SHOW = state7;
            State state8 = new State("SHOW", 7, 5);
            SHOW = state8;
            State[] stateArr = {state, state2, state3, state4, state5, state6, state7, state8};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public /* synthetic */ FloatingViewState(State state, C970260bFN c970260bFN, String str, int i) {
        this((i & 1) != 0 ? State.NOT_INITIALIZED : state, (i & 2) != 0 ? null : c970260bFN, (i & 4) != 0 ? null : str, (State) null);
    }

    public FloatingViewState(State state, C970260bFN c970260bFN, String str, State state2) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = c970260bFN;
        this.LIZJ = str;
        this.LIZLLL = state2;
    }
}
