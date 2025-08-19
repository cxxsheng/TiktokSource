package kotlin.jvm.internal;

import X.C1021060cZJ;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public class ALambdaS55S0200100_9 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S0200100_9 aLambdaS55S0200100_9) {
        Function2 function2 = (Function2) aLambdaS55S0200100_9.l1;
        if (function2 != null) {
            return (Map) function2.invoke((C1021060cZJ) aLambdaS55S0200100_9.l0, Long.valueOf(aLambdaS55S0200100_9.j2));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S0200100_9 aLambdaS55S0200100_9) {
        Function2 function2 = (Function2) aLambdaS55S0200100_9.l1;
        if (function2 != null) {
            return (Map) function2.invoke((C1021060cZJ) aLambdaS55S0200100_9.l0, Long.valueOf(aLambdaS55S0200100_9.j2));
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS55S0200100_9) (LINE:67239936) kotlin.jvm.internal.ALambdaS55S0200100_9.$t int, block:B:2:0x0000 */
    public ALambdaS55S0200100_9(Function2 function2, Function2<? super C1021060cZJ, ? super Long, ? extends Map<String, ? extends Object>> function22, C1021060cZJ c1021060cZJ, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l1 = function2;
        this.l0 = function22;
        this.j2 = c1021060cZJ;
    }
}
