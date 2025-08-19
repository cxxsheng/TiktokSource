package kotlin.jvm.internal;

import X.C593760NAl;
import X.C593770NAm;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class ALambdaS2S1211000_14 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1211000_14 aLambdaS2S1211000_14) {
        ((C593760NAl) aLambdaS2S1211000_14.l2).LJ((C593770NAm) aLambdaS2S1211000_14.l1, aLambdaS2S1211000_14.i4, aLambdaS2S1211000_14.s0, aLambdaS2S1211000_14.z3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1211000_14 aLambdaS2S1211000_14) {
        ((C593760NAl) aLambdaS2S1211000_14.l2).LJ((C593770NAm) aLambdaS2S1211000_14.l1, aLambdaS2S1211000_14.i4, aLambdaS2S1211000_14.s0, aLambdaS2S1211000_14.z3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1211000_14(C593760NAl c593760NAl, C593770NAm c593770NAm, int i, String str, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = c593760NAl;
        this.l1 = c593770NAm;
        this.i4 = i;
        this.s0 = str;
        this.z3 = z;
    }
}
