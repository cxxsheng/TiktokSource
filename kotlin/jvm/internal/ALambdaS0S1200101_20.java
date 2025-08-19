package kotlin.jvm.internal;

import android.app.PendingIntent;
import android.location.LocationListener;
import android.location.LocationManager;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS0S1200101_20 extends Lambda implements Function0 {
    public final int $t;
    public float f4;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1200101_20 aLambdaS0S1200101_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates((LocationManager) aLambdaS0S1200101_20.l2, aLambdaS0S1200101_20.s0, aLambdaS0S1200101_20.j3, aLambdaS0S1200101_20.f4, (LocationListener) aLambdaS0S1200101_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1200101_20 aLambdaS0S1200101_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates((LocationManager) aLambdaS0S1200101_20.l2, aLambdaS0S1200101_20.s0, aLambdaS0S1200101_20.j3, aLambdaS0S1200101_20.f4, (PendingIntent) aLambdaS0S1200101_20.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1200101_20(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, int i) {
        super(0);
        this.$t = i;
        this.l2 = locationManager;
        this.s0 = str;
        this.j3 = j;
        this.f4 = f;
        this.l1 = locationListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1200101_20(LocationManager locationManager, String str, long j, float f, PendingIntent pendingIntent, int i) {
        super(0);
        this.$t = i;
        this.l2 = locationManager;
        this.s0 = str;
        this.j3 = j;
        this.f4 = f;
        this.l1 = pendingIntent;
    }
}
