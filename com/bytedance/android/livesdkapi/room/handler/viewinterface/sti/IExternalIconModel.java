package com.bytedance.android.livesdkapi.room.handler.viewinterface.sti;

import X.C2074007xf;
import X.InterfaceC2078907yS;
import android.view.View;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class IExternalIconModel<STATE> implements Disposable {
    public Function0<Unit> a;
    public Function1<? super STATE, Unit> b;
    public Function1<? super Integer, IExternalEntryView> c;
    public Function0<? extends STATE> d;
    public Function0<Long> e;
    public Function0<Long> f;
    public Function0<? extends Observable<Long>> g;
    public Function0<Unit> h;
    public Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, Unit> i;
    public Function2<? super Integer, ? super Long, Integer> j;
    public Function0<Unit> k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super Integer, Long> f6989m;

    public abstract void LIZ(Object obj, Object obj2, C2074007xf c2074007xf);

    public abstract IExternalEntryView LIZIZ(STATE state, STATE state2);

    public abstract STATE LIZJ();

    public abstract int LIZLLL();

    public abstract InterfaceC2078907yS LJ(STATE state);

    public abstract void LJFF();

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onEntryEvent(View entryView, IExternalEntryEvent event) {
        Intrinsics.checkNotNullParameter(entryView, "entryView");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void onHideTempState() {
    }

    public void onShowTempState(int i) {
    }

    public final void activateIcon() {
        Function0<Unit> function0 = this.a;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activateIcon");
            function0 = null;
        }
        function0.invoke();
    }

    public final void changeTempWidth() {
        Function0<Unit> function0 = this.k;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("funChangeTempWidth");
            function0 = null;
        }
        function0.invoke();
    }

    public final void clearCountDown() {
        Function0<Unit> function0 = this.h;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearCountDown");
            function0 = null;
        }
        function0.invoke();
    }

    public final STATE getCurrentState() {
        Function0<? extends STATE> function0 = this.d;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateGetter");
            function0 = null;
        }
        return function0.invoke();
    }

    public final void showNormalState() {
        Function0<Unit> function0 = this.l;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("funShowNormalState");
            function0 = null;
        }
        function0.invoke();
    }

    public final Long getCountDownMs() {
        Function0<Long> function0 = this.f;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownMsGetter");
            function0 = null;
        }
        return function0.invoke();
    }

    public final Observable<Long> getCountDownObservable() {
        Function0<? extends Observable<Long>> function0 = this.g;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownObservableGetter");
            function0 = null;
        }
        return function0.invoke();
    }

    public final Long getCountDownSec() {
        Function0<Long> function0 = this.e;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownSecGetter");
            function0 = null;
        }
        return function0.invoke();
    }

    public final long getTempShowTime(int i) {
        Function1<? super Integer, Long> function1 = this.f6989m;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("funGetTempShowTime");
            function1 = null;
        }
        return function1.invoke(Integer.valueOf(i)).longValue();
    }

    public final IExternalEntryView inflateEntryView(int i) {
        Function1<? super Integer, IExternalEntryView> function1 = this.c;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateEntryView");
            function1 = null;
        }
        return function1.invoke(Integer.valueOf(i));
    }

    public final void moveToState(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Function1<? super STATE, Unit> function1 = this.b;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moveToState");
            function1 = null;
        }
        function1.invoke(state);
    }

    public final int registerShowTempState(int i, long j) {
        Function2<? super Integer, ? super Long, Integer> function2 = this.j;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("funRegisterShowTempState");
            function2 = null;
        }
        return function2.invoke(Integer.valueOf(i), Long.valueOf(j)).intValue();
    }

    public final void startCountDown(long j, STATE state, long j2, Function1<? super Long, String> function1) {
        Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, Unit> function4 = this.i;
        if (function4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startCountDown");
            function4 = null;
        }
        function4.invoke(Long.valueOf(j), state, Long.valueOf(j2), function1);
    }

    public final void injectCallStub(Function0<Unit> activateIcon, Function1<? super STATE, Unit> moveToState, Function1<? super Integer, IExternalEntryView> inflateEntryView, Function0<? extends STATE> stateGetter, Function0<Long> countDownSecGetter, Function0<Long> countDownMsGetter, Function0<? extends Observable<Long>> countDownObservableGetter, Function0<Unit> clearCountDown, Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, Unit> startCountDown, Function2<? super Integer, ? super Long, Integer> funRegisterShowTempState, Function0<Unit> funChangeTempWidth, Function0<Unit> funShowNormalState, Function1<? super Integer, Long> funGetTempShowTime) {
        Intrinsics.checkNotNullParameter(activateIcon, "activateIcon");
        Intrinsics.checkNotNullParameter(moveToState, "moveToState");
        Intrinsics.checkNotNullParameter(inflateEntryView, "inflateEntryView");
        Intrinsics.checkNotNullParameter(stateGetter, "stateGetter");
        Intrinsics.checkNotNullParameter(countDownSecGetter, "countDownSecGetter");
        Intrinsics.checkNotNullParameter(countDownMsGetter, "countDownMsGetter");
        Intrinsics.checkNotNullParameter(countDownObservableGetter, "countDownObservableGetter");
        Intrinsics.checkNotNullParameter(clearCountDown, "clearCountDown");
        Intrinsics.checkNotNullParameter(startCountDown, "startCountDown");
        Intrinsics.checkNotNullParameter(funRegisterShowTempState, "funRegisterShowTempState");
        Intrinsics.checkNotNullParameter(funChangeTempWidth, "funChangeTempWidth");
        Intrinsics.checkNotNullParameter(funShowNormalState, "funShowNormalState");
        Intrinsics.checkNotNullParameter(funGetTempShowTime, "funGetTempShowTime");
        this.a = activateIcon;
        this.b = moveToState;
        this.c = inflateEntryView;
        this.d = stateGetter;
        this.e = countDownSecGetter;
        this.f = countDownMsGetter;
        this.g = countDownObservableGetter;
        this.h = clearCountDown;
        this.i = startCountDown;
        this.j = funRegisterShowTempState;
        this.k = funChangeTempWidth;
        this.l = funShowNormalState;
        this.f6989m = funGetTempShowTime;
    }
}
