package kotlin.jvm.internal;

import X.C1866990yZi;
import X.InterfaceC2290511EeM;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS59S0001000_49 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0001000_49(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S0001000_49 aLambdaS59S0001000_49, Object obj) {
        C1866990yZi setState = (C1866990yZi) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1866990yZi.LIZ(setState, 0, aLambdaS59S0001000_49.i0, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S0001000_49 aLambdaS59S0001000_49, Object obj) {
        InterfaceC2290511EeM it = (InterfaceC2290511EeM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setMargin(aLambdaS59S0001000_49.i0);
        return Unit.INSTANCE;
    }
}
