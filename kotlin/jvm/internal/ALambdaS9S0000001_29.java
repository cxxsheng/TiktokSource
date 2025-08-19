package kotlin.jvm.internal;

import X.C1367840lad;
import X.C1396230mKQ;
import X.C730400SeB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS9S0000001_29 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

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
    public ALambdaS9S0000001_29(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0000001_29 aLambdaS9S0000001_29, Object obj) {
        C730400SeB data = (C730400SeB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        data.LJI = aLambdaS9S0000001_29.f0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0000001_29 aLambdaS9S0000001_29, Object obj) {
        C730400SeB data = (C730400SeB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        data.LJI = aLambdaS9S0000001_29.f0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0000001_29 aLambdaS9S0000001_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396230mKQ.LIZ(setState, null, null, null, null, null, 0, 0, false, 0, aLambdaS9S0000001_29.f0, null, null, null, null, 15871);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS9S0000001_29 aLambdaS9S0000001_29, Object obj) {
        C1367840lad setState = (C1367840lad) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367840lad.LIZ(setState, null, null, null, null, null, null, null, null, null, false, 0, aLambdaS9S0000001_29.f0, null, null, null, null, null, 129023);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS9S0000001_29 aLambdaS9S0000001_29, Object obj) {
        C1367840lad setState = (C1367840lad) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367840lad.LIZ(setState, null, null, null, null, null, null, null, null, null, false, 0, aLambdaS9S0000001_29.f0, null, null, null, null, null, 129023);
    }
}
