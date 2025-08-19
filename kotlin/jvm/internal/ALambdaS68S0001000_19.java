package kotlin.jvm.internal;

import X.C807300Vev;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class ALambdaS68S0001000_19 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S0001000_19 aLambdaS68S0001000_19) {
        return Float.valueOf(aLambdaS68S0001000_19.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS68S0001000_19 aLambdaS68S0001000_19) {
        return Float.valueOf(aLambdaS68S0001000_19.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S0001000_19 aLambdaS68S0001000_19) {
        return new C807300Vev(aLambdaS68S0001000_19.i0, 0L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0001000_19(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
