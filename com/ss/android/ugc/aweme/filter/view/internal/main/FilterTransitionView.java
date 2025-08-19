package com.ss.android.ugc.aweme.filter.view.internal.main;

import X.C0SKB;
import X.C1FW4;
import X.C2311521FTf;
import X.C696830REw;
import X.InterfaceC1367460la1;
import Y.AFunctionS452S0100000_19;
import android.view.View;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterTransitionView;
import com.ss.android.ugc.tools.view.base.TransitionViewState;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FilterTransitionView implements InterfaceC1367460la1 {
    public final View LIZ;
    public final View LIZIZ;
    public final C2311521FTf LIZJ;
    public State LIZLLL;
    public Action LJ;
    public final PublishSubject LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Action {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Action[] $VALUES;
        public static final Action HIDE;
        public static final Action NONE;
        public static final Action SHOW;

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        static {
            Action action = new Action("NONE", 0);
            NONE = action;
            Action action2 = new Action("SHOW", 1);
            SHOW = action2;
            Action action3 = new Action("HIDE", 2);
            HIDE = action3;
            Action[] actionArr = {action, action2, action3};
            $VALUES = actionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public Action(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State HIDE;
        public static final State HIDING;
        public static final State SHOWING;
        public static final State SHOWN;
        public static final State UNKNOWN;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("UNKNOWN", 0);
            UNKNOWN = state;
            State state2 = new State("SHOWING", 1);
            SHOWING = state2;
            State state3 = new State("SHOWN", 2);
            SHOWN = state3;
            State state4 = new State("HIDING", 3);
            HIDING = state4;
            State state5 = new State("HIDE", 4);
            HIDE = state5;
            State[] stateArr = {state, state2, state3, state4, state5};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    @Override // X.InterfaceC1367460la1
    public final Observable<TransitionViewState> LJII() {
        Observable observableHide = this.LJFF.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final void LIZ() {
        Action action = this.LJ;
        if (action == Action.SHOW) {
            LIZLLL(null);
        } else if (action == Action.HIDE) {
            LIZJ(null);
        }
        this.LJ = Action.NONE;
    }

    @Override // X.InterfaceC1367460la1
    public final void LJ() {
        this.LIZLLL = State.HIDE;
        this.LIZ.setVisibility(8);
        this.LJFF.onNext(TransitionViewState.PRE_HIDE);
        this.LJFF.onNext(TransitionViewState.HIDDEN);
    }

    @Override // X.InterfaceC1367460la1
    public final void LJFF() {
        this.LIZLLL = State.UNKNOWN;
        this.LIZ.setVisibility(0);
        this.LJFF.onNext(TransitionViewState.PRE_SHOW);
        this.LJFF.onNext(TransitionViewState.SHOWN);
    }

    @Override // X.InterfaceC1367460la1
    public final Observable<Boolean> LJI() {
        Observable<TransitionViewState> observableLJII = LJII();
        final AFLambdaS410S0000000_50 aFLambdaS410S0000000_50 = AFLambdaS410S0000000_50.get$arr$(66);
        Observable map = observableLJII.filter(new Predicate(aFLambdaS410S0000000_50) { // from class: X.0UgM
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS410S0000000_50, "function");
                this.a = aFLambdaS410S0000000_50;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS452S0100000_19((Function1) AFLambdaS410S0000000_50.get$arr$(67), 16));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1367460la1
    public final void LIZJ(final Function0<Unit> function0) {
        if (this.LIZJ != null) {
            int i = C1FW4.LIZ[this.LIZLLL.ordinal()];
            if (i != 1) {
                if (i != 3 && i != 4) {
                    this.LIZLLL = State.HIDING;
                    C2311521FTf c2311521FTf = this.LIZJ;
                    Intrinsics.checkNotNull(c2311521FTf);
                    c2311521FTf.endTransition(new C696830REw() { // from class: X.1FGl
                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void LIZ() {
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    });
                    return;
                }
                this.LJ = Action.NONE;
                return;
            }
            this.LJ = Action.HIDE;
            return;
        }
        LJ();
    }

    @Override // X.InterfaceC1367460la1
    public final void LIZLLL(final Function0<Unit> function0) {
        if (this.LIZJ != null) {
            int i = C1FW4.LIZ[this.LIZLLL.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    this.LIZLLL = State.SHOWING;
                    C2311521FTf c2311521FTf = this.LIZJ;
                    Intrinsics.checkNotNull(c2311521FTf);
                    c2311521FTf.startTransition(new C696830REw() { // from class: X.1FGm
                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void onShowEnd() {
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    });
                    return;
                }
                this.LJ = Action.SHOW;
                return;
            }
            this.LJ = Action.NONE;
            return;
        }
        LJFF();
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public FilterTransitionView(View target, View view, View view2) {
        C2311521FTf c2311521FTf;
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        this.LIZIZ = view2;
        if (view != null) {
            c2311521FTf = new C2311521FTf(view, view2);
        } else {
            c2311521FTf = null;
        }
        this.LIZJ = c2311521FTf;
        this.LIZLLL = State.UNKNOWN;
        this.LJ = Action.NONE;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJFF = publishSubjectCreate;
        if (c2311521FTf != null) {
            c2311521FTf.LIZLLL = new C0SKB() { // from class: X.1FW6
                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZJ() {
                    this.LIZ.LJFF.onNext(TransitionViewState.PRE_HIDE);
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZ() {
                    FilterTransitionView filterTransitionView = this.LIZ;
                    filterTransitionView.LIZLLL = FilterTransitionView.State.HIDE;
                    filterTransitionView.LIZ.setVisibility(8);
                    this.LIZ.LJFF.onNext(TransitionViewState.HIDDEN);
                    this.LIZ.LIZ();
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZIZ() {
                    this.LIZ.LIZ.setVisibility(0);
                    this.LIZ.LJFF.onNext(TransitionViewState.PRE_SHOW);
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void onShowEnd() {
                    FilterTransitionView filterTransitionView = this.LIZ;
                    filterTransitionView.LIZLLL = FilterTransitionView.State.SHOWN;
                    filterTransitionView.LJFF.onNext(TransitionViewState.SHOWN);
                    this.LIZ.LIZ();
                }
            };
        }
    }
}
