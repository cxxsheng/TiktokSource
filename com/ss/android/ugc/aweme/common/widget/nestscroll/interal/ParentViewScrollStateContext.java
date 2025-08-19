package com.ss.android.ugc.aweme.common.widget.nestscroll.interal;

import X.C1AA0;
import X.C2387041IPr;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ParentViewScrollStateContext {
    public final int LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public final ArrayList<C1AA0> LJIJJLI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CHILD_UN_NESTED_FLING;
        public static final State CHILD_UN_NESTED_TOUCH;
        public static final State NESTED_SCROLL_FLING;
        public static final State NESTED_SCROLL_TOUCH;
        public static final State PARENT_TOUCH;
        public static final State SECOND_FLOOR_TOUCHING;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("PARENT_TOUCH", 0);
            PARENT_TOUCH = state;
            State state2 = new State("CHILD_UN_NESTED_TOUCH", 1);
            CHILD_UN_NESTED_TOUCH = state2;
            State state3 = new State("CHILD_UN_NESTED_FLING", 2);
            CHILD_UN_NESTED_FLING = state3;
            State state4 = new State("NESTED_SCROLL_TOUCH", 3);
            NESTED_SCROLL_TOUCH = state4;
            State state5 = new State("NESTED_SCROLL_FLING", 4);
            NESTED_SCROLL_FLING = state5;
            State state6 = new State("SECOND_FLOOR_TOUCHING", 5);
            SECOND_FLOOR_TOUCHING = state6;
            State[] stateArr = {state, state2, state3, state4, state5, state6};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final long LIZ() {
        long j = this.LJIILJJIL;
        if (j <= 0) {
            return 0L;
        }
        long j2 = this.LJIILL;
        if (j2 <= 0 || j2 <= j) {
            return 0L;
        }
        return (long) (((this.LJIIZILJ - this.LJIILLIIL) / (j2 - j)) * 1000);
    }

    public ParentViewScrollStateContext(C2387041IPr parentNestedScrollView) {
        Intrinsics.checkNotNullParameter(parentNestedScrollView, "parentNestedScrollView");
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        this.LJIIJJI = -1;
        this.LJIIL = -1;
        this.LJIILIIL = -1L;
        this.LJIILJJIL = -1L;
        this.LJIILL = -1L;
        this.LJIJJLI = new ArrayList<>();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(parentNestedScrollView.getContext());
        this.LIZ = viewConfiguration.getScaledTouchSlop();
        this.LIZIZ = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public final void LIZIZ(State state, boolean z, boolean z2) {
        if (z != z2) {
            Iterator<C1AA0> it = this.LJIJJLI.iterator();
            while (it.hasNext()) {
                it.next().LIZ(state, z2);
            }
        }
    }
}
