package kotlin.jvm.internal;

import X.C0F2Y;
import X.C0F42;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes54.dex */
public class ALambdaS4S0102100_8 extends Lambda implements Function3 {
    public final int $t;
    public int i1;
    public int i2;
    public long j3;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0102100_8 aLambdaS4S0102100_8, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        return ((C0F2Y) aLambdaS4S0102100_8.l0).LJJIL(C0F42.LJFF(iIntValue + aLambdaS4S0102100_8.i1, aLambdaS4S0102100_8.j3), C0F42.LJ(iIntValue2 + aLambdaS4S0102100_8.i2, aLambdaS4S0102100_8.j3), MapsKt__MapsKt.emptyMap(), (Function1) obj3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0102100_8 aLambdaS4S0102100_8, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        return ((C0F2Y) aLambdaS4S0102100_8.l0).LJJIL(C0F42.LJFF(iIntValue + aLambdaS4S0102100_8.i1, aLambdaS4S0102100_8.j3), C0F42.LJ(iIntValue2 + aLambdaS4S0102100_8.i2, aLambdaS4S0102100_8.j3), MapsKt__MapsKt.emptyMap(), (Function1) obj3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0102100_8(C0F2Y c0f2y, long j, int i, int i2, int i3) {
        super(3);
        this.$t = i3;
        this.l0 = c0f2y;
        this.j3 = j;
        this.i1 = i;
        this.i2 = i2;
    }
}
