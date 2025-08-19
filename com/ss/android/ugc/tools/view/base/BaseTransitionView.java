package com.ss.android.ugc.tools.view.base;

import X.C0SKB;
import X.C1FW5;
import X.C696830REw;
import X.InterfaceC1367460la1;
import X.InterfaceC1375630lnC;
import Y.AFunctionS452S0100000_19;
import android.view.View;
import com.ss.android.ugc.tools.view.base.BaseTransitionView;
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
public final class BaseTransitionView implements InterfaceC1367460la1 {
    public final View LIZ;
    public final InterfaceC1375630lnC LIZIZ;
    public State LIZJ;
    public Action LIZLLL;
    public final PublishSubject LJ;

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

    public final boolean LIZ() {
        State state = this.LIZJ;
        if (state != State.SHOWING && state != State.SHOWN) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1367460la1
    public final Observable<TransitionViewState> LJII() {
        Observable observableHide = this.LJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1367460la1
    public final void LJ() {
        this.LIZJ = State.HIDE;
        this.LIZ.setVisibility(8);
        this.LJ.onNext(TransitionViewState.PRE_HIDE);
        this.LJ.onNext(TransitionViewState.HIDDEN);
    }

    @Override // X.InterfaceC1367460la1
    public final void LJFF() {
        this.LIZJ = State.UNKNOWN;
        this.LIZ.setVisibility(0);
        this.LJ.onNext(TransitionViewState.PRE_SHOW);
        this.LJ.onNext(TransitionViewState.SHOWN);
    }

    @Override // X.InterfaceC1367460la1
    public final Observable<Boolean> LJI() {
        Observable<TransitionViewState> observableLJII = LJII();
        final AFLambdaS410S0000000_50 aFLambdaS410S0000000_50 = AFLambdaS410S0000000_50.get$arr$(97);
        Observable map = observableLJII.filter(new Predicate(aFLambdaS410S0000000_50) { // from class: X.0UgP
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS410S0000000_50, "function");
                this.a = aFLambdaS410S0000000_50;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS452S0100000_19((Function1) AFLambdaS410S0000000_50.get$arr$(98), 31));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1367460la1
    public final void LIZJ(final Function0<Unit> function0) {
        if (this.LIZIZ != null) {
            int i = C1FW5.LIZ[this.LIZJ.ordinal()];
            if (i != 1) {
                if (i != 3 && i != 4) {
                    this.LIZJ = State.HIDING;
                    this.LIZIZ.endTransition(new C696830REw() { // from class: X.1FGn
                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void onShowEnd() {
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    });
                    return;
                } else {
                    this.LIZLLL = Action.NONE;
                    return;
                }
            }
            this.LIZLLL = Action.HIDE;
            return;
        }
        LJ();
    }

    @Override // X.InterfaceC1367460la1
    public final void LIZLLL(final Function0<Unit> function0) {
        if (this.LIZIZ != null) {
            int i = C1FW5.LIZ[this.LIZJ.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    this.LIZJ = State.SHOWING;
                    this.LIZIZ.startTransition(new C696830REw() { // from class: X.1FGo
                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void onShowEnd() {
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    });
                    return;
                } else {
                    this.LIZLLL = Action.SHOW;
                    return;
                }
            }
            this.LIZLLL = Action.NONE;
            return;
        }
        LJFF();
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public BaseTransitionView(View target, final View view, View view2, Function1<? super View, ? extends InterfaceC1375630lnC> transitionProvider) {
        InterfaceC1375630lnC interfaceC1375630lnCInvoke;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(transitionProvider, "transitionProvider");
        this.LIZ = target;
        if (view2 != null) {
            interfaceC1375630lnCInvoke = transitionProvider.invoke(view2);
        } else {
            interfaceC1375630lnCInvoke = null;
        }
        this.LIZIZ = interfaceC1375630lnCInvoke;
        this.LIZJ = State.UNKNOWN;
        this.LIZLLL = Action.NONE;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJ = publishSubjectCreate;
        if (interfaceC1375630lnCInvoke != null) {
            interfaceC1375630lnCInvoke.setTransitionListener(new C0SKB() { // from class: X.1FW3
                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZIZ() {
                    this.LIZ.LIZ.setVisibility(0);
                    View view3 = view;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    this.LIZ.LJ.onNext(TransitionViewState.PRE_SHOW);
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZJ() {
                    View view3 = view;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    this.LIZ.LJ.onNext(TransitionViewState.PRE_HIDE);
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZ() {
                    this.LIZ.LIZJ = BaseTransitionView.State.HIDE;
                    View view3 = view;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    this.LIZ.LIZ.setVisibility(8);
                    this.LIZ.LJ.onNext(TransitionViewState.HIDDEN);
                    BaseTransitionView baseTransitionView = this.LIZ;
                    BaseTransitionView.Action action = baseTransitionView.LIZLLL;
                    if (action == BaseTransitionView.Action.SHOW) {
                        baseTransitionView.LIZLLL(null);
                    } else if (action == BaseTransitionView.Action.HIDE) {
                        baseTransitionView.LIZJ(null);
                    }
                    baseTransitionView.LIZLLL = BaseTransitionView.Action.NONE;
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void onShowEnd() {
                    this.LIZ.LIZJ = BaseTransitionView.State.SHOWN;
                    View view3 = view;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    this.LIZ.LJ.onNext(TransitionViewState.SHOWN);
                    BaseTransitionView baseTransitionView = this.LIZ;
                    BaseTransitionView.Action action = baseTransitionView.LIZLLL;
                    if (action == BaseTransitionView.Action.SHOW) {
                        baseTransitionView.LIZLLL(null);
                    } else if (action == BaseTransitionView.Action.HIDE) {
                        baseTransitionView.LIZJ(null);
                    }
                    baseTransitionView.LIZLLL = BaseTransitionView.Action.NONE;
                }
            });
        }
    }
}
