package com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription;

import X.C205048155f;
import X.C205049155g;
import X.C205050155h;
import X.C205055155m;
import Y.AConsumerS128S0100000_41;
import Y.AFunctionS473S0100000_41;
import android.os.SystemClock;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS107S0110000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SubscriptionMessageRepo {
    public static final /* synthetic */ int LJ = 0;
    public Keva LIZ;
    public final AConsumerS128S0100000_41 LIZIZ = new AConsumerS128S0100000_41(this, 32);
    public final AConsumerS128S0100000_41 LIZJ = new AConsumerS128S0100000_41(this, 33);
    public volatile C205048155f LIZLLL;

    public final Observable<C205050155h<? extends C205048155f>> LIZ() {
        Boolean boolValueOf;
        boolean z;
        C205048155f c205048155f = this.LIZLLL;
        if (c205048155f != null) {
            if (SystemClock.elapsedRealtime() - c205048155f.LJII < 180000) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFirstScreenData use cache:");
        sb.append(boolValueOf);
        IMLog.i("SubscriptionMessageRP", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            Observable observableJust = Observable.just(C205049155g.LIZ(DataSource.CACHE, this.LIZLLL));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            Observable<C205050155h<? extends C205048155f>> observableMerge = Observable.merge(observableJust, LIZIZ(this).map(new AFunctionS473S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(51), 4)));
            Intrinsics.checkNotNullExpressionValue(observableMerge, "merge(...)");
            return observableMerge;
        }
        Observable<C205050155h<? extends C205048155f>> map = LIZIZ(this).map(new AFunctionS473S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(50), 4));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final Observable<BaseResponse> LIZJ(boolean z) {
        SubscriptionBoxApi subscriptionBoxApi = C205055155m.LIZ;
        Observable<BaseResponse> observableDoOnNext = C205055155m.LIZ.setMute(z).doOnNext(new AConsumerS128S0100000_41((Function1) new ALambdaS107S0110000_41(z, this, 0), 34));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    public static Observable LIZIZ(SubscriptionMessageRepo subscriptionMessageRepo) {
        Long lValueOf;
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
        Observable<C205048155f> observableDoOnNext = C205055155m.LIZ.getSubscriptionList(0L, 1, 6, lValueOf, lValueOf2).doOnNext(subscriptionMessageRepo.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
