package com.ss.android.ugc.campaign.coin.awardpendant.timer;

import X.InterfaceC1125680fI3;
import X.InterfaceC1125690fI4;
import Y.AConsumerS112S0100000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BigAwardTimerSecondTick {
    public Disposable LIZ;
    public volatile boolean LIZIZ = true;
    public final CopyOnWriteArrayList<InterfaceC1125680fI3> LIZJ = new CopyOnWriteArrayList<>();

    public final void LIZJ() {
        boolean z;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimer ");
        if (this.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        campaignLogger.i("BigAwardTimerSecondTick", StringBuilderCache.release(sb));
        if (this.LIZ == null) {
            Observable<Long> observableInterval = Observable.interval(1000L, TimeUnit.MILLISECONDS);
            final ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(this, 230);
            this.LIZ = observableInterval.filter(new Predicate(aLambdaS909S0100000_25) { // from class: X.0fI1
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS909S0100000_25, "function");
                    this.a = aLambdaS909S0100000_25;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 231), 133), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(599), 133));
        }
    }

    public final void LIZ(InterfaceC1125690fI4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            if (!this.LIZJ.contains(listener)) {
                this.LIZJ.add(listener);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.tim2.big5", "addListener$coin_release", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("BigAwardTimerSecondTick", "addListener e:" + th);
        }
    }

    public final void LIZIZ(InterfaceC1125690fI4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            if (this.LIZJ.contains(listener)) {
                this.LIZJ.remove(listener);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.tim2.big5", "removeListener$coin_release", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("BigAwardTimerSecondTick", "addListener e:" + th);
        }
    }
}
