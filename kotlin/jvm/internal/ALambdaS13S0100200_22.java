package kotlin.jvm.internal;

import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC942950aXK;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.feedback.condition.trigger.TotalWatchTimeToInsertTrigger;
import com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSStatusListenerDelegate;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS13S0100200_22 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0100200_22 aLambdaS13S0100200_22) {
        Set<InterfaceC942950aXK> setLJI = ((SearchVSStatusListenerDelegate) aLambdaS13S0100200_22.l0).LJI();
        long j = aLambdaS13S0100200_22.j2;
        long j2 = aLambdaS13S0100200_22.j1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLJI, 10));
        Iterator<T> it = setLJI.iterator();
        while (it.hasNext()) {
            ((InterfaceC942950aXK) it.next()).LIZLLL(j, j2);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0100200_22 aLambdaS13S0100200_22) {
        TotalWatchTimeToInsertTrigger totalWatchTimeToInsertTrigger = (TotalWatchTimeToInsertTrigger) aLambdaS13S0100200_22.l0;
        Observable<Long> observableInterval = Observable.interval(1L, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<R> observableCompose = observableInterval.compose(new C945080aal());
        final TotalWatchTimeToInsertTrigger totalWatchTimeToInsertTrigger2 = (TotalWatchTimeToInsertTrigger) aLambdaS13S0100200_22.l0;
        final long j = aLambdaS13S0100200_22.j1;
        final long j2 = aLambdaS13S0100200_22.j2;
        Disposable disposableSubscribe = observableCompose.subscribe(new AConsumerS109S0100000_22((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.feedback.condition.trigger.TotalWatchTimeToInsertTrigger$startObserve$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                TotalWatchTimeToInsertTrigger totalWatchTimeToInsertTrigger3 = totalWatchTimeToInsertTrigger2;
                long j3 = totalWatchTimeToInsertTrigger3.h + 1;
                totalWatchTimeToInsertTrigger3.h = j3;
                if (j3 >= j) {
                    totalWatchTimeToInsertTrigger3.LJI(true);
                }
                TotalWatchTimeToInsertTrigger totalWatchTimeToInsertTrigger4 = totalWatchTimeToInsertTrigger2;
                if (totalWatchTimeToInsertTrigger4.h >= j2) {
                    totalWatchTimeToInsertTrigger4.LJI(false);
                }
                TotalWatchTimeToInsertTrigger totalWatchTimeToInsertTrigger5 = totalWatchTimeToInsertTrigger2;
                long j4 = j2;
                if (totalWatchTimeToInsertTrigger5.i.get() && (j4 == Long.MAX_VALUE || totalWatchTimeToInsertTrigger5.j.get())) {
                    totalWatchTimeToInsertTrigger5.a.clear();
                }
                return Unit.INSTANCE;
            }
        }, 87), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22((TotalWatchTimeToInsertTrigger) aLambdaS13S0100200_22.l0, 207), 87));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        totalWatchTimeToInsertTrigger.LIZIZ(disposableSubscribe);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0100200_22(TotalWatchTimeToInsertTrigger totalWatchTimeToInsertTrigger, long j, long j2, int i) {
        super(0);
        this.$t = i;
        this.l0 = totalWatchTimeToInsertTrigger;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0100200_22(SearchVSStatusListenerDelegate searchVSStatusListenerDelegate, long j, long j2, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchVSStatusListenerDelegate;
        this.j2 = j;
        this.j1 = j2;
    }
}
