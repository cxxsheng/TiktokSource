package com.ss.android.ugc.aweme.dsp.common.utils;

import Y.AConsumerS116S0100000_29;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RxJavaExtensionKt {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RxJavaExtensionKt_<clinit>_uiHandler");
        LIZ = transmitHandler;
    }

    public static final <T> Disposable LIZ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        return LIZIZ(observable, AFLambdaS387S0000000_29.get$arr$(72));
    }

    public static final <T> Observable<T> LIZJ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<T> observableObserveOn = observable.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static final <T> Observable<T> LJ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<T> observableSubscribeOn = observable.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static final void LIZLLL(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            action.invoke();
        } else {
            LIZ.post(new Runnable(action) { // from class: X.0lL9
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(action, "function");
                    this.a = action;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public static final <T> Disposable LIZIZ(Observable<T> observable, Function1<? super T, Unit> onNext) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Disposable disposableSubscribe = observable.subscribe(new AConsumerS116S0100000_29((Function1) onNext, 46), new AConsumerS116S0100000_29((Function1) AFLambdaS383S0000000_25.get$arr$(307), 46));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
