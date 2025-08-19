package com.ss.android.ugc.aweme.sticker.view.internal.main;

import X.C0SKB;
import X.C1826980xXB;
import X.C2314321Fbf;
import X.C696830REw;
import X.InterfaceC1375630lnC;
import X.InterfaceC1826520xWR;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.aweme.sticker.view.internal.main.StickerTransitionView;
import com.ss.android.ugc.aweme.transition.DefaultViewTransition;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class StickerTransitionView implements InterfaceC1826520xWR {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final boolean LIZLLL;
    public final DefaultViewTransition LJ;
    public final PublishSubject LJFF;
    public State LJI;
    public Action LJII;
    public boolean LJIIIIZZ;

    public InterfaceC1375630lnC LIZ() {
        return this.LJ;
    }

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

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("SHOWING", 0);
            SHOWING = state;
            State state2 = new State("SHOWN", 1);
            SHOWN = state2;
            State state3 = new State("HIDING", 2);
            HIDING = state3;
            State state4 = new State("HIDE", 3);
            HIDE = state4;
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

    @Override // X.InterfaceC1826520xWR
    public final Observable<StickerViewState> LJLIL() {
        Observable observableHide = this.LJFF.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1826520xWR
    public final void LJ() {
        this.LJI = State.HIDE;
        this.LIZIZ.setVisibility(8);
        this.LJFF.onNext(StickerViewState.PRE_HIDE);
        this.LJFF.onNext(StickerViewState.HIDDEN);
    }

    @Override // X.InterfaceC1826520xWR
    public final void LJFF() {
        this.LJI = State.SHOWN;
        this.LIZIZ.setVisibility(0);
        C2314321Fbf c2314321Fbf = C2314321Fbf.LIZIZ;
        if ((c2314321Fbf.LIZIZ() || c2314321Fbf.LJIIIZ()) && this.LIZJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
            this.LIZ.addView(this.LIZIZ);
            this.LIZJ.setVisibility(0);
        }
        this.LJFF.onNext(StickerViewState.PRE_SHOW);
        this.LJFF.onNext(StickerViewState.SHOWN);
    }

    @Override // X.InterfaceC1826520xWR
    public final void hide() {
        if (LIZ() != null) {
            int i = C1826980xXB.LIZ[this.LJI.ordinal()];
            if (i != 1) {
                if (i != 3 && i != 4) {
                    this.LJI = State.HIDING;
                    InterfaceC1375630lnC interfaceC1375630lnCLIZ = LIZ();
                    if (interfaceC1375630lnCLIZ != null) {
                        interfaceC1375630lnCLIZ.endTransition(new C696830REw());
                    }
                    if (this.LIZLLL) {
                        this.LJFF.onNext(StickerViewState.HIDDEN);
                        return;
                    }
                    return;
                }
                this.LJII = Action.NONE;
                return;
            }
            this.LJII = Action.HIDE;
            return;
        }
        LJ();
    }

    @Override // X.InterfaceC1826520xWR
    public final void show() {
        if (C2314321Fbf.LIZIZ.LIZIZ() && this.LJIIIIZZ) {
            this.LJIIIIZZ = false;
            LJFF();
            return;
        }
        if (LIZ() != null) {
            int i = C1826980xXB.LIZ[this.LJI.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    this.LJI = State.SHOWING;
                    InterfaceC1375630lnC interfaceC1375630lnCLIZ = LIZ();
                    if (interfaceC1375630lnCLIZ == null) {
                        return;
                    }
                    interfaceC1375630lnCLIZ.startTransition(new C696830REw());
                    return;
                }
                this.LJII = Action.SHOW;
                return;
            }
            this.LJII = Action.NONE;
            return;
        }
        LJFF();
    }

    public /* synthetic */ StickerTransitionView(ViewGroup viewGroup, View view, View view2, long j, Interpolator interpolator) {
        this(viewGroup, view, view2, j, 250L, interpolator, false);
    }

    public StickerTransitionView(ViewGroup root, View self, View view, long j, long j2, Interpolator interpolator, boolean z) {
        DefaultViewTransition defaultViewTransition;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.LIZ = root;
        this.LIZIZ = self;
        this.LIZJ = view;
        this.LIZLLL = z;
        if (view != null) {
            defaultViewTransition = new DefaultViewTransition(root, self, view, j, j2, interpolator, false, TuplesKt.to("prop_panel_show", "prop_panel_hide"), 128);
        } else {
            defaultViewTransition = null;
        }
        this.LJ = defaultViewTransition;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJFF = publishSubjectCreate;
        this.LJI = State.HIDE;
        this.LJII = Action.NONE;
        if (z) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(self, new View.OnTouchListener() { // from class: X.0xXC
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return false;
                }
            });
        }
        InterfaceC1375630lnC interfaceC1375630lnCLIZ = LIZ();
        if (interfaceC1375630lnCLIZ != null) {
            interfaceC1375630lnCLIZ.setTransitionListener(new C0SKB() { // from class: X.0xXA
                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZJ() {
                    this.LIZ.LJFF.onNext(StickerViewState.PRE_HIDE);
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZIZ() {
                    this.LIZ.LIZIZ.setVisibility(0);
                    this.LIZ.LJFF.onNext(StickerViewState.PRE_SHOW);
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZ() {
                    StickerTransitionView stickerTransitionView = this.LIZ;
                    stickerTransitionView.LJI = StickerTransitionView.State.HIDE;
                    stickerTransitionView.LIZIZ.setVisibility(8);
                    this.LIZ.LJFF.onNext(StickerViewState.HIDDEN);
                    StickerTransitionView stickerTransitionView2 = this.LIZ;
                    StickerTransitionView.Action action = stickerTransitionView2.LJII;
                    if (action == StickerTransitionView.Action.SHOW) {
                        stickerTransitionView2.show();
                    } else if (action == StickerTransitionView.Action.HIDE) {
                        stickerTransitionView2.hide();
                    }
                    stickerTransitionView2.LJII = StickerTransitionView.Action.NONE;
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void onShowEnd() {
                    StickerTransitionView stickerTransitionView = this.LIZ;
                    stickerTransitionView.LJI = StickerTransitionView.State.SHOWN;
                    stickerTransitionView.LJFF.onNext(StickerViewState.SHOWN);
                    StickerTransitionView stickerTransitionView2 = this.LIZ;
                    StickerTransitionView.Action action = stickerTransitionView2.LJII;
                    if (action == StickerTransitionView.Action.SHOW) {
                        stickerTransitionView2.show();
                    } else if (action == StickerTransitionView.Action.HIDE) {
                        stickerTransitionView2.hide();
                    }
                    stickerTransitionView2.LJII = StickerTransitionView.Action.NONE;
                }
            });
        }
        this.LJIIIIZZ = true;
    }
}
