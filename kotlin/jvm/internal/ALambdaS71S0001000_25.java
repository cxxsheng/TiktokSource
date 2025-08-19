package kotlin.jvm.internal;

import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class ALambdaS71S0001000_25 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S0001000_25 aLambdaS71S0001000_25) {
        return Integer.valueOf(aLambdaS71S0001000_25.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S0001000_25 aLambdaS71S0001000_25) {
        return Integer.valueOf(aLambdaS71S0001000_25.i0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0001000_25(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
