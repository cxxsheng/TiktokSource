package kotlin.jvm.internal;

import X.InterfaceC20437614rL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class ALambdaS11S0002000_41 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0002000_41 aLambdaS11S0002000_41, Object obj) {
        InterfaceC20437614rL it = (InterfaceC20437614rL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(aLambdaS11S0002000_41.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0002000_41 aLambdaS11S0002000_41, Object obj) {
        InterfaceC20437614rL it = (InterfaceC20437614rL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ(aLambdaS11S0002000_41.i1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0002000_41(int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i0 = i;
        this.i1 = i2;
    }
}
