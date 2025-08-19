package kotlin.jvm.internal;

import X.C1013240cMh;
import X.C961360b11;
import X.C961390b14;
import X.C961400b15;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS37S0001000_23 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0001000_23(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0001000_23 aLambdaS37S0001000_23, Object obj) {
        C961360b11 setState = (C961360b11) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS37S0001000_23.i0;
        setState.getClass();
        return new C961360b11(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0001000_23 aLambdaS37S0001000_23, Object obj) {
        C961390b14 setState = (C961390b14) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS37S0001000_23.i0;
        setState.getClass();
        return new C961390b14(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S0001000_23 aLambdaS37S0001000_23, Object obj) {
        C961400b15 setState = (C961400b15) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS37S0001000_23.i0;
        setState.getClass();
        return new C961400b15(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S0001000_23 aLambdaS37S0001000_23, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1013240cMh.LIZ(aLambdaS37S0001000_23.i0, 1, "read", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS37S0001000_23 aLambdaS37S0001000_23, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1013240cMh.LIZ(aLambdaS37S0001000_23.i0, 1, "write", it);
        return Unit.INSTANCE;
    }
}
