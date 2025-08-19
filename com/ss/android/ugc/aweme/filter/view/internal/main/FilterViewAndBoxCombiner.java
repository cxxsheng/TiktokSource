package com.ss.android.ugc.aweme.filter.view.internal.main;

import X.C0GR3;
import X.C0GX3;
import X.C1369060lcb;
import X.InterfaceC1367630laI;
import com.ss.android.ugc.aweme.filter.view.api.IFilterBoxView;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FilterViewAndBoxCombiner {
    public final Function0<InterfaceC1367630laI> LIZ;
    public final Function0<IFilterBoxView> LIZIZ;
    public final C0GX3 LIZJ;
    public final Function0<Unit> LIZLLL;
    public final PublishSubject LJ;
    public final CompositeDisposable LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public State LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final void LIZ() {
        LIZLLL(State.HIDE);
    }

    public final void LIZJ() {
        LIZLLL(State.FILTER_VIEW_SHOW);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State FILTER_BOX_SHOW;
        public static final State FILTER_VIEW_SHOW;
        public static final State HIDE;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("FILTER_BOX_SHOW", 0);
            FILTER_BOX_SHOW = state;
            State state2 = new State("FILTER_VIEW_SHOW", 1);
            FILTER_VIEW_SHOW = state2;
            State state3 = new State("HIDE", 2);
            HIDE = state3;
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

    public final void LIZIZ() {
        if (this.LIZIZ != null) {
            LIZLLL(State.FILTER_BOX_SHOW);
        }
    }

    public final void LIZLLL(State state) {
        IFilterBoxView iFilterBoxView;
        IFilterBoxView iFilterBoxView2;
        State state2 = this.LJIIIIZZ;
        if (state2 == state) {
            return;
        }
        int i = C1369060lcb.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (state2 == State.FILTER_VIEW_SHOW) {
                        ((InterfaceC1367630laI) this.LJI.getValue()).LIZJ(null);
                    }
                    if (state2 == State.FILTER_BOX_SHOW && (iFilterBoxView2 = (IFilterBoxView) this.LJII.getValue()) != null) {
                        iFilterBoxView2.hide();
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                ((InterfaceC1367630laI) this.LJI.getValue()).LIZLLL(null);
                if (state2 == State.FILTER_BOX_SHOW && (iFilterBoxView = (IFilterBoxView) this.LJII.getValue()) != null) {
                    iFilterBoxView.hide();
                }
            }
        } else {
            IFilterBoxView iFilterBoxView3 = (IFilterBoxView) this.LJII.getValue();
            if (iFilterBoxView3 != null) {
                iFilterBoxView3.show();
            }
            if (state2 == State.FILTER_VIEW_SHOW) {
                ((InterfaceC1367630laI) this.LJI.getValue()).LIZJ(null);
            }
        }
        this.LJIIIIZZ = state;
        State state3 = State.HIDE;
        if (state2 == state3) {
            C0GX3 c0gx3 = this.LIZJ;
            if (c0gx3 != null) {
                c0gx3.LJJLIL((C0GR3) this.LJIIIZ.getValue());
            }
            this.LJ.onNext(Boolean.TRUE);
            return;
        }
        if (state != state3) {
            return;
        }
        C0GX3 c0gx32 = this.LIZJ;
        if (c0gx32 != null) {
            c0gx32.LJJIJIIJIL((C0GR3) this.LJIIIZ.getValue());
        }
        this.LJ.onNext(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterViewAndBoxCombiner(Function0<? extends InterfaceC1367630laI> filterViewProvider, Function0<? extends IFilterBoxView> function0, C0GX3 c0gx3, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(filterViewProvider, "filterViewProvider");
        this.LIZ = filterViewProvider;
        this.LIZIZ = function0;
        this.LIZJ = c0gx3;
        this.LIZLLL = function02;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJ = publishSubjectCreate;
        this.LJFF = new CompositeDisposable();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 362));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 361));
        this.LJIIIIZZ = State.HIDE;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 363));
    }
}
