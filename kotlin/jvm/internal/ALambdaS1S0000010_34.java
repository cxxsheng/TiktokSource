package kotlin.jvm.internal;

import X.C1717300ugH;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS1S0000010_34 extends Lambda implements Function1 {
    public final int $t;
    public double d0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0000010_34(double d, int i) {
        super(1);
        this.$t = i;
        this.d0 = d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0000010_34 aLambdaS1S0000010_34, Object obj) {
        C1717300ugH moveToState = (C1717300ugH) obj;
        Intrinsics.checkNotNullParameter(moveToState, "$this$moveToState");
        return C1717300ugH.LIZ(moveToState, aLambdaS1S0000010_34.d0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0000010_34 aLambdaS1S0000010_34, Object obj) {
        C1717300ugH moveToState = (C1717300ugH) obj;
        Intrinsics.checkNotNullParameter(moveToState, "$this$moveToState");
        return C1717300ugH.LIZ(moveToState, aLambdaS1S0000010_34.d0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0000010_34 aLambdaS1S0000010_34, Object obj) {
        C1717300ugH moveToState = (C1717300ugH) obj;
        Intrinsics.checkNotNullParameter(moveToState, "$this$moveToState");
        return C1717300ugH.LIZ(moveToState, aLambdaS1S0000010_34.d0);
    }
}
