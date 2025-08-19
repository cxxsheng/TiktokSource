package kotlin.jvm.internal;

import X.C17UW;
import X.InterfaceC21087517Xi;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.profit.lottery.LotteryApi;
import com.bytedance.android.live.pushstream.mock.LiveAnchorPushStreamMockManager;
import com.bytedance.android.livesdk.gift.model.IGift;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ALambdaS40S0000100_43 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0000100_43(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S0000100_43 aLambdaS40S0000100_43, Object obj) {
        boolean z;
        InterfaceC21087517Xi it = (InterfaceC21087517Xi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getRoomId() == aLambdaS40S0000100_43.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S0000100_43 aLambdaS40S0000100_43, Object obj) {
        boolean z;
        InterfaceC21087517Xi it = (InterfaceC21087517Xi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getRoomId() == aLambdaS40S0000100_43.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS40S0000100_43 aLambdaS40S0000100_43, Object obj) {
        IGift iGift = (IGift) obj;
        if (iGift != null) {
            long j = aLambdaS40S0000100_43.j0;
            LiveAnchorPushStreamMockManager.LIZ.getClass();
            LiveAnchorPushStreamMockManager.Companion.LIZ(iGift);
            LiveAnchorPushStreamMockManager.LIZLLL.put(Long.valueOf(j), iGift);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0000100_43 aLambdaS40S0000100_43, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Observable observable = C17UW.LIZ(aLambdaS40S0000100_43.j0, false, LotteryApi.QueryFrom.ClientPoll, 10).toObservable();
        final AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(40);
        return observable.filter(new Predicate(aFLambdaS402S0000000_43) { // from class: X.17Ur
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS402S0000000_43, "function");
                this.a = aFLambdaS402S0000000_43;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj2) {
                return ((Boolean) this.a.invoke(obj2)).booleanValue();
            }
        }).onErrorResumeNext(Observable.empty()).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(41), 27));
    }
}
