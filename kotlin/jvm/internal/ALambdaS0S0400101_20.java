package kotlin.jvm.internal;

import android.location.Criteria;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import com.GlobalProxyLancet;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS0S0400101_20 extends Lambda implements Function0 {
    public final int $t;
    public float f5;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0400101_20 aLambdaS0S0400101_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates((LocationManager) aLambdaS0S0400101_20.l3, aLambdaS0S0400101_20.j4, aLambdaS0S0400101_20.f5, (Criteria) aLambdaS0S0400101_20.l0, (LocationListener) aLambdaS0S0400101_20.l1, (Looper) aLambdaS0S0400101_20.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0400101_20 aLambdaS0S0400101_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates((LocationManager) aLambdaS0S0400101_20.l3, aLambdaS0S0400101_20.j4, aLambdaS0S0400101_20.f5, (Criteria) aLambdaS0S0400101_20.l0, (Executor) aLambdaS0S0400101_20.l1, (LocationListener) aLambdaS0S0400101_20.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0400101_20(LocationManager locationManager, long j, float f, Criteria criteria, LocationListener locationListener, Looper looper, int i) {
        super(0);
        this.$t = i;
        this.l3 = locationManager;
        this.j4 = j;
        this.f5 = f;
        this.l0 = criteria;
        this.l1 = locationListener;
        this.l2 = looper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0400101_20(LocationManager locationManager, long j, float f, Criteria criteria, Executor executor, LocationListener locationListener, int i) {
        super(0);
        this.$t = i;
        this.l3 = locationManager;
        this.j4 = j;
        this.f5 = f;
        this.l0 = criteria;
        this.l1 = executor;
        this.l2 = locationListener;
    }
}
