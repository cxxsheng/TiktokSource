package kotlin.jvm.internal;

import X.AbstractC390430FCk;
import X.C0F22;
import X.C0F45;
import X.C0FCX;
import X.C387380F0r;
import X.C388380F4n;
import X.InterfaceC370990EZq;
import X.InterfaceC389360F8h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class ALambdaS5S0200200_8 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0200200_8 aLambdaS5S0200200_8, Object obj) {
        InterfaceC370990EZq interfaceC370990EZq = (InterfaceC370990EZq) obj;
        interfaceC370990EZq.LJJJJIZL();
        C388380F4n.LJ(interfaceC370990EZq, (C0F22) aLambdaS5S0200200_8.l0, aLambdaS5S0200200_8.j2, aLambdaS5S0200200_8.j3, 0.0f, (AbstractC390430FCk) aLambdaS5S0200200_8.l1, 0, 104);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0200200_8 aLambdaS5S0200200_8, Object obj) {
        C0FCX c0fcx = (C0FCX) aLambdaS5S0200200_8.l1;
        long j = aLambdaS5S0200200_8.j2;
        int i = ((int) (j >> 32)) + ((int) (aLambdaS5S0200200_8.j3 >> 32));
        int iLIZJ = C387380F0r.LIZJ(j) + C387380F0r.LIZJ(aLambdaS5S0200200_8.j3);
        Function1 function1 = (Function1) aLambdaS5S0200200_8.l0;
        ((C0F45) obj).getClass();
        C0F45.LJIIIZ(c0fcx, i, iLIZJ, 0.0f, function1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:long), (r1 I:kotlin.jvm.internal.ALambdaS5S0200200_8) (LINE:84017159) kotlin.jvm.internal.ALambdaS5S0200200_8.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0009: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS5S0200200_8) (LINE:84017161) kotlin.jvm.internal.ALambdaS5S0200200_8.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS5S0200200_8(C0FCX c0fcx, C0FCX c0fcx2, long j, long j2, Function1<? super InterfaceC389360F8h, Unit> function1) {
        long j3;
        Object obj;
        super(1);
        this.$t = function1;
        this.l1 = c0fcx;
        this.j2 = c0fcx2;
        this.j3 = j3;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0200200_8(C0F22 c0f22, long j, long j2, AbstractC390430FCk abstractC390430FCk, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0f22;
        this.j2 = j;
        this.j3 = j2;
        this.l1 = abstractC390430FCk;
    }
}
