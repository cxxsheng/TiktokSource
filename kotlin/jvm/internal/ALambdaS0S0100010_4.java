package kotlin.jvm.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS0S0100010_4 extends Lambda implements Function1 {
    public final int $t;
    public double d1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0100010_4 aLambdaS0S0100010_4, Object obj) {
        ((Function1) aLambdaS0S0100010_4.l0).invoke(Integer.valueOf(Math.min(98, (int) (((Long) obj).longValue() * aLambdaS0S0100010_4.d1))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0100010_4 aLambdaS0S0100010_4, Object obj) {
        ((Function1) aLambdaS0S0100010_4.l0).invoke(Integer.valueOf(Math.min(100, (int) (((Long) obj).longValue() * aLambdaS0S0100010_4.d1))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0100010_4 aLambdaS0S0100010_4, Object obj) {
        ((Function1) aLambdaS0S0100010_4.l0).invoke(Integer.valueOf(Math.min(100, (int) (((Long) obj).longValue() * aLambdaS0S0100010_4.d1))));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS0S0100010_4) (LINE:50462720) kotlin.jvm.internal.ALambdaS0S0100010_4.$t int, block:B:2:0x0000 */
    public ALambdaS0S0100010_4(Function1 function1, Function1<? super Integer, Unit> function12, double d) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.d1 = function12;
    }
}
