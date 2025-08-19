package kotlin.jvm.internal;

import X.AbstractC1604340rk5;
import X.C1624890sHE;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes27.dex */
public class ALambdaS83S0100100_32 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS83S0100100_32 aLambdaS83S0100100_32) {
        ((C1624890sHE) aLambdaS83S0100100_32.l0).LIZ.LJIJJLI(aLambdaS83S0100100_32.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS83S0100100_32 aLambdaS83S0100100_32) {
        AbstractC1604340rk5 abstractC1604340rk5 = (AbstractC1604340rk5) aLambdaS83S0100100_32.l0;
        abstractC1604340rk5.LJ += aLambdaS83S0100100_32.j1;
        abstractC1604340rk5.LIZLLL();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0100100_32(AbstractC1604340rk5 abstractC1604340rk5, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1604340rk5;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0100100_32(C1624890sHE c1624890sHE, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1624890sHE;
        this.j1 = j;
    }
}
