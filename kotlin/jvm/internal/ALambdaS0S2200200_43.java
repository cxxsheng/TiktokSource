package kotlin.jvm.internal;

import X.C1640310sg6;
import X.C21078917Ua;
import android.os.SystemClock;
import com.bytedance.android.live.profit.fansclub.transfer.FansClubApiDataSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS0S2200200_43 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public long j5;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2200200_43 aLambdaS0S2200200_43, Object obj) {
        long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS0S2200200_43.j4;
        C1640310sg6.LIZ.LJIIZILJ(aLambdaS0S2200200_43.j5, jUptimeMillis, aLambdaS0S2200200_43.s1, aLambdaS0S2200200_43.s0, ((FansClubApiDataSource) aLambdaS0S2200200_43.l3).LIZ.LIZJ());
        ((C21078917Ua) aLambdaS0S2200200_43.l2).LIZ("success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2200200_43 aLambdaS0S2200200_43, Object obj) {
        long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS0S2200200_43.j4;
        C1640310sg6.LIZ.LJIIZILJ(aLambdaS0S2200200_43.j5, jUptimeMillis, aLambdaS0S2200200_43.s1, aLambdaS0S2200200_43.s0, ((FansClubApiDataSource) aLambdaS0S2200200_43.l3).LIZ.LIZJ());
        ((C21078917Ua) aLambdaS0S2200200_43.l2).LIZ("success");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2200200_43(long j, String str, String str2, long j2, FansClubApiDataSource fansClubApiDataSource, C21078917Ua c21078917Ua, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.s1 = str;
        this.s0 = str2;
        this.j5 = j2;
        this.l3 = fansClubApiDataSource;
        this.l2 = c21078917Ua;
    }
}
