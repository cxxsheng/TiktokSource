package kotlin.jvm.internal;

import X.C1374370llA;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS0S0001001_29 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public int i0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0001001_29 aLambdaS0S0001001_29, Object obj) {
        C1374370llA setState = (C1374370llA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374370llA.LIZ(setState, 0, null, Float.valueOf(aLambdaS0S0001001_29.f1), Integer.valueOf(aLambdaS0S0001001_29.i0), false, 0, null, 115);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0001001_29 aLambdaS0S0001001_29, Object obj) {
        C1374370llA setState = (C1374370llA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374370llA.LIZ(setState, 0, null, null, null, false, 0, new Pair(Integer.valueOf(aLambdaS0S0001001_29.i0), Float.valueOf(aLambdaS0S0001001_29.f1)), 63);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0001001_29(int i, float f, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0001001_29(float f, int i, int i2) {
        super(1);
        this.$t = i2;
        this.f1 = f;
        this.i0 = i;
    }
}
