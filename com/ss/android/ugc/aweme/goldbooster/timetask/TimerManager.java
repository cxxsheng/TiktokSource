package com.ss.android.ugc.aweme.goldbooster.timetask;

import X.InterfaceC779920Ubr;
import Y.AConsumerS106S0100000_19;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TimerManager {
    public static final /* synthetic */ int LIZJ = 0;
    public final List<InterfaceC779920Ubr> LIZ = Collections.synchronizedList(new ArrayList());
    public Disposable LIZIZ;

    public final void LIZJ() {
        if (this.LIZIZ == null) {
            Observable<Long> observableInterval = Observable.interval(1000L, TimeUnit.MILLISECONDS);
            final TimerManager$start$1 timerManager$start$1 = (TimerManager$start$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.goldbooster.timetask.TimerManager$start$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it = l;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                }
            };
            this.LIZIZ = observableInterval.filter(new Predicate(timerManager$start$1) { // from class: X.0UgF
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(timerManager$start$1, "function");
                    this.a = timerManager$start$1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 482), 149), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 483), 149));
        }
    }

    public final void LIZ(InterfaceC779920Ubr observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        final ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(this, observer, 71);
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            aLambdaS544S0200000_19.invoke();
        } else {
            Task.call(new Callable() { // from class: X.01nN
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    aLambdaS544S0200000_19.invoke();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void LIZIZ(InterfaceC779920Ubr observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        final ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(this, observer, 72);
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            aLambdaS544S0200000_19.invoke();
        } else {
            Task.call(new Callable() { // from class: X.01nO
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    aLambdaS544S0200000_19.invoke();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }
}
