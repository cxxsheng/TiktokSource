package kotlin.jvm.internal;

import X.AbstractC1633080sUR;
import X.C1A0F;
import X.C1A0K;
import X.C1A0Q;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.popup.PopUpServiceImpl;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.model.AVPoiInfo;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes41.dex */
public class ALambdaS929S0100000_45 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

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
    public ALambdaS929S0100000_45(PopUpServiceImpl popUpServiceImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = popUpServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS929S0100000_45(C1A0F c1a0f, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1a0f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS929S0100000_45 aLambdaS929S0100000_45, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!((PopUpServiceImpl) aLambdaS929S0100000_45.l0).isDialogShowing());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS929S0100000_45 aLambdaS929S0100000_45, Object obj) {
        C1A0Q c1a0q;
        Throwable th = (Throwable) obj;
        C1A0F c1a0f = (C1A0F) aLambdaS929S0100000_45.l0;
        if (c1a0f != null && (c1a0q = ((C1A0K) c1a0f).LIZ) != null) {
            c1a0q.onError(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS929S0100000_45 aLambdaS929S0100000_45, Object obj) {
        LocationResult locationResult = (LocationResult) obj;
        C1A0F c1a0f = (C1A0F) aLambdaS929S0100000_45.l0;
        if (c1a0f != null) {
            Intrinsics.checkNotNull(locationResult);
            AVPoiInfo aVPoiInfo = new AVPoiInfo(locationResult.getCountry(), locationResult.getProvince(), locationResult.getCity(), locationResult.getCityCode(), locationResult.getDistrict(), locationResult.getAdCode());
            C1A0Q c1a0q = ((C1A0K) c1a0f).LIZ;
            if (c1a0q != null) {
                c1a0q.LIZ(aVPoiInfo);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS929S0100000_45 aLambdaS929S0100000_45, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("waitingList size = ");
        sb.append(((PopUpServiceImpl) aLambdaS929S0100000_45.l0).waitingList.size());
        ALog.d("PopUpService", StringBuilderCache.release(sb));
        AbstractC1633080sUR<Object> abstractC1633080sURPoll = ((PopUpServiceImpl) aLambdaS929S0100000_45.l0).waitingList.poll();
        if (abstractC1633080sURPoll == null) {
            Disposable disposable = ((PopUpServiceImpl) aLambdaS929S0100000_45.l0).loading;
            if (disposable != null) {
                disposable.dispose();
            }
            ((PopUpServiceImpl) aLambdaS929S0100000_45.l0).loading = null;
        } else {
            abstractC1633080sURPoll.onNext(Boolean.TRUE);
            abstractC1633080sURPoll.onComplete();
        }
        return Unit.INSTANCE;
    }
}
