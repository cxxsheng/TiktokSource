package com.ss.android.ugc.aweme.challenge.ui.custom;

import X.AbstractC785280UkV;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public final class RectCheckRegion extends AbstractC785280UkV<Integer, Float> {
    public final int LIZIZ;
    public final int LIZJ;
    public final Function1<? super Float, Unit> LJFF;
    public final Function0<Unit> LIZLLL = null;
    public final Function0<Unit> LJ = null;
    public State LJI = State.NONE;

    @Override // X.AbstractC785280UkV
    public final Function1<Float, Unit> LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DOWNSIDE;
        public static final State INSIDE;
        public static final State NONE;
        public static final State UPSIDE;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("UPSIDE", 0);
            UPSIDE = state;
            State state2 = new State("INSIDE", 1);
            INSIDE = state2;
            State state3 = new State("DOWNSIDE", 2);
            DOWNSIDE = state3;
            State state4 = new State("NONE", 3);
            NONE = state4;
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

    @Override // X.AbstractC785280UkV
    public final boolean LIZJ(Integer num) {
        int iIntValue = num.intValue();
        int i = this.LIZIZ;
        if (iIntValue >= i && iIntValue <= i + this.LIZJ) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC785280UkV
    public final Float LIZLLL(Integer num) {
        return Float.valueOf(((num.intValue() - this.LIZIZ) * 1.0f) / this.LIZJ);
    }

    @Override // X.AbstractC785280UkV
    public final void LIZIZ(Integer num) {
        State state;
        Function0<Unit> function0;
        int iIntValue = num.intValue();
        super.LIZIZ(Integer.valueOf(iIntValue));
        int i = this.LIZIZ;
        if (iIntValue < i) {
            state = State.UPSIDE;
        } else if (iIntValue > i + this.LIZJ) {
            state = State.DOWNSIDE;
        } else {
            state = State.INSIDE;
        }
        State state2 = this.LJI;
        if (state2 == State.NONE) {
            this.LJI = state;
            return;
        }
        if (state2 == state) {
            return;
        }
        this.LJI = state;
        State state3 = this.LJI;
        if (state3 == State.UPSIDE) {
            Function0<Unit> function02 = this.LJ;
            if (function02 == null) {
                return;
            }
            function02.invoke();
            return;
        }
        if (state3 != State.DOWNSIDE || (function0 = this.LIZLLL) == null) {
            return;
        }
        function0.invoke();
    }

    public RectCheckRegion(int i, int i2, Function1 function1) {
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LJFF = function1;
    }
}
