package kotlin.jvm.internal;

import X.C1316870kGQ;
import X.C855730Xaq;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS118S0201000_28 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS118S0201000_28 aLambdaS118S0201000_28) {
        C1316870kGQ c1316870kGQ = (C1316870kGQ) aLambdaS118S0201000_28.l1;
        int i = aLambdaS118S0201000_28.i2;
        c1316870kGQ.getClass();
        C855730Xaq.LIZJ.LIZLLL(i, c1316870kGQ.LIZIZ);
        Function0 function0 = (Function0) aLambdaS118S0201000_28.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS118S0201000_28 aLambdaS118S0201000_28) {
        C1316870kGQ c1316870kGQ = (C1316870kGQ) aLambdaS118S0201000_28.l1;
        c1316870kGQ.getClass();
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        c855730Xaq.LIZLLL(1, c1316870kGQ.LIZJ);
        C1316870kGQ c1316870kGQ2 = (C1316870kGQ) aLambdaS118S0201000_28.l1;
        int i = aLambdaS118S0201000_28.i2;
        c1316870kGQ2.getClass();
        c855730Xaq.LIZLLL(i, c1316870kGQ2.LIZIZ);
        Function0 function0 = (Function0) aLambdaS118S0201000_28.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS118S0201000_28(C1316870kGQ c1316870kGQ, C1316870kGQ c1316870kGQ2, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c1316870kGQ;
        this.i2 = c1316870kGQ2;
        this.l0 = i;
    }
}
