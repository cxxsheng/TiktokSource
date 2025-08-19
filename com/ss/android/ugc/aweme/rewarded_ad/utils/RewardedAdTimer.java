package com.ss.android.ugc.aweme.rewarded_ad.utils;

import X.InterfaceC1141280fhD;
import Y.AConsumerS112S0100000_25;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS52S0100100_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RewardedAdTimer {
    public volatile long LIZ;
    public volatile long LIZIZ;
    public volatile float LIZJ;
    public volatile Disposable LIZLLL;
    public volatile List<InterfaceC1141280fhD> LJ = new ArrayList();

    public final synchronized boolean LIZ() {
        boolean z;
        if (this.LIZLLL == null) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public final synchronized void LIZLLL() {
        LJFF();
        ((ArrayList) this.LJ).clear();
    }

    public final synchronized void LJFF() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
    }

    public final synchronized boolean LIZIZ() {
        boolean z;
        if (this.LIZ < this.LIZIZ) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public RewardedAdTimer(long j) {
        this.LIZIZ = j;
    }

    public final synchronized void LIZJ(InterfaceC1141280fhD interfaceC1141280fhD) {
        if (interfaceC1141280fhD == null) {
            return;
        }
        if (!((ArrayList) this.LJ).contains(interfaceC1141280fhD)) {
            ((ArrayList) this.LJ).add(interfaceC1141280fhD);
            interfaceC1141280fhD.LJIILLIIL(this.LIZJ, this.LIZ);
            if (LIZIZ()) {
                interfaceC1141280fhD.onComplete();
            }
        }
    }

    public final synchronized void LJ(long j) {
        if (LIZIZ()) {
            return;
        }
        if (this.LIZLLL == null) {
            Observable<Long> observableInterval = Observable.interval(j, TimeUnit.MILLISECONDS);
            final RewardedAdTimer$startTimer$1 rewardedAdTimer$startTimer$1 = (RewardedAdTimer$startTimer$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer$startTimer$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it = l;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                }
            };
            this.LIZLLL = observableInterval.filter(new Predicate(rewardedAdTimer$startTimer$1) { // from class: X.0fhC
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(rewardedAdTimer$startTimer$1, "function");
                    this.a = rewardedAdTimer$startTimer$1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS52S0100100_25(this, j, 5), 104), new AConsumerS112S0100000_25((Function1) RewardedAdTimer$startTimer$3.INSTANCE, 104));
        }
    }

    public final synchronized void LJI(long j) {
        this.LIZ = Math.min(Math.max(j, 0L), this.LIZIZ);
        this.LIZJ = Math.min(j / this.LIZIZ, 1.0f);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            InterfaceC1141280fhD interfaceC1141280fhD = (InterfaceC1141280fhD) it.next();
            interfaceC1141280fhD.LJIILLIIL(this.LIZJ, this.LIZ);
            if (LIZIZ()) {
                interfaceC1141280fhD.onComplete();
            }
        }
    }
}
