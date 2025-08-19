package com.ss.android.ugc.aweme.activitytab.title;

import X.C1BXN;
import X.C1FFD;
import Y.AConsumerS137S0100000_50;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ActivityTimeManager {
    public final C1FFD LIZ = C1BXN.LIZIZ.H7();
    public final CompositeDisposable LIZIZ = new CompositeDisposable();

    public void LIZLLL() {
    }

    public void LIZ() {
        this.LIZIZ.dispose();
    }

    public final long LIZJ() {
        return this.LIZ.getServerTime();
    }

    public final void LIZIZ() {
        this.LIZ.LIZ();
        LIZLLL();
    }

    public final void LJ(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZIZ.add(Observable.timer(j + 1, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS888S0100000_4(runnable, 125), 27)));
    }
}
