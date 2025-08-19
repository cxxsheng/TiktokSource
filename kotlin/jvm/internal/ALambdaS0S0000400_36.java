package kotlin.jvm.internal;

import X.C1855040yGR;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS0S0000400_36 extends Lambda implements Function1 {
    public final int $t;
    public long j0;
    public long j1;
    public long j2;
    public long j3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0000400_36 aLambdaS0S0000400_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(aLambdaS0S0000400_36.j3 - aLambdaS0S0000400_36.j2);
        mobCommon.LIZJ = Long.valueOf(System.currentTimeMillis() - aLambdaS0S0000400_36.j1);
        mobCommon.LJ = Long.valueOf(aLambdaS0S0000400_36.j3 - aLambdaS0S0000400_36.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0000400_36 aLambdaS0S0000400_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(aLambdaS0S0000400_36.j3 - aLambdaS0S0000400_36.j2);
        mobCommon.LIZJ = Long.valueOf(System.currentTimeMillis() - aLambdaS0S0000400_36.j1);
        mobCommon.LJ = Long.valueOf(aLambdaS0S0000400_36.j3 - aLambdaS0S0000400_36.j0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0000400_36(long j, long j2, long j3, long j4, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.j2 = j2;
        this.j1 = j3;
        this.j0 = j4;
    }
}
