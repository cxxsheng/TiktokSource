package kotlin.jvm.internal;

import X.C1683440tnf;
import X.InterfaceC1685910tre;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS25S0100001_33 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S0100001_33 aLambdaS25S0100001_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJL((C1683440tnf) aLambdaS25S0100001_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0100001_33 aLambdaS25S0100001_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJL((C1683440tnf) aLambdaS25S0100001_33.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0100001_33(C1683440tnf c1683440tnf, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1683440tnf;
        this.f1 = f;
    }
}
