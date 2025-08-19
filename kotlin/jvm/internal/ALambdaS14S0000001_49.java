package kotlin.jvm.internal;

import X.C2277491DyS;
import X.C2283011EHo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS14S0000001_49 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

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
    public ALambdaS14S0000001_49(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0000001_49 aLambdaS14S0000001_49, Object obj) {
        C2277491DyS setState = (C2277491DyS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2277491DyS.LIZ(setState, null, null, Float.valueOf(aLambdaS14S0000001_49.f0), null, null, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0000001_49 aLambdaS14S0000001_49, Object obj) {
        C2283011EHo it = (C2283011EHo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJIFFI = (int) aLambdaS14S0000001_49.f0;
        it.LJJI = true;
        return Unit.INSTANCE;
    }
}
