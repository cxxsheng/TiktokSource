package kotlin.jvm.internal;

import X.C2340401Gcd;
import X.C2340411Gce;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.ss.android.agilelogger.ALog;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public class ALambdaS46S0000100_31 extends Lambda implements Function0 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S0000100_31 aLambdaS46S0000100_31) {
        return Long.valueOf(aLambdaS46S0000100_31.j0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS46S0000100_31 aLambdaS46S0000100_31) {
        ALog.e("LiveLocalLifeViewModel", "backend fail");
        C2340401Gcd.LIZ("live_life_backend_fail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("room_id", String.valueOf(aLambdaS46S0000100_31.j0))), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S0000100_31 aLambdaS46S0000100_31) {
        LiveLifeSaaSUtil.LJ().e("LiveLocalLifeViewModel", "backend fail");
        C2340411Gce.LIZ("live_life_backend_fail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("room_id", String.valueOf(aLambdaS46S0000100_31.j0))), true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0000100_31(long j, int i) {
        super(0);
        this.$t = i;
        this.j0 = j;
    }
}
