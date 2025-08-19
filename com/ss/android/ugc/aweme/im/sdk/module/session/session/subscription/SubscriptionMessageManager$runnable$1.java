package com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription;

import X.C205048155f;
import X.C205055155m;
import Y.AConsumerS128S0100000_41;
import Y.AFunctionS473S0100000_41;
import android.os.SystemClock;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.IMAccountDataManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SubscriptionMessageManager$runnable$1 implements Runnable {
    public static final SubscriptionMessageManager$runnable$1 a = new SubscriptionMessageManager$runnable$1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - SubscriptionMessageManager.c < 180000) {
            IMLog.i("SubscriptionMessageMG", "not ready for interval");
            return;
        }
        SubscriptionMessageManager.c = jElapsedRealtime;
        SubscriptionMessageRepo subscriptionMessageRepo = IMAccountDataManager.a;
        if (subscriptionMessageRepo == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload data ,current time:");
        sb.append(jElapsedRealtime);
        IMLog.i("SubscriptionMessageMG", StringBuilderCache.release(sb));
        Keva keva = subscriptionMessageRepo.LIZ;
        Long lValueOf2 = null;
        if (keva != null) {
            lValueOf = Long.valueOf(keva.getLong("key_card_id", 0L));
        } else {
            lValueOf = null;
        }
        Keva keva2 = subscriptionMessageRepo.LIZ;
        if (keva2 != null) {
            lValueOf2 = Long.valueOf(keva2.getLong("key_receive_time", 0L));
        }
        Observable<C205048155f> observableDoOnNext = C205055155m.LIZ.getSubscriptionList(0L, 2, 6, lValueOf, lValueOf2).doOnNext(subscriptionMessageRepo.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        Observable<C205048155f> observableDoOnNext2 = observableDoOnNext.subscribeOn(ImThreadManager.LIZLLL()).doOnNext(new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(46), 31));
        final AFLambdaS399S0000000_41 aFLambdaS399S0000000_41 = AFLambdaS399S0000000_41.get$arr$(47);
        IMAccountDataManager.LIZJ(observableDoOnNext2.filter(new Predicate(aFLambdaS399S0000000_41) { // from class: X.14w6
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS399S0000000_41, "function");
                this.a = aFLambdaS399S0000000_41;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS473S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(48), 3)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(49), 31), new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(384), 31)));
    }
}
