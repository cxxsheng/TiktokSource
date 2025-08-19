package kotlin.jvm.internal;

import X.C2333131GEi;
import X.C2333141GEj;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public class ALambdaS30S0000100_31 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
    public ALambdaS30S0000100_31(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0000100_31 aLambdaS30S0000100_31, Object obj) {
        C2333131GEi updateTimingInfo = (C2333131GEi) obj;
        Intrinsics.checkNotNullParameter(updateTimingInfo, "$this$updateTimingInfo");
        updateTimingInfo.d = aLambdaS30S0000100_31.j0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0000100_31 aLambdaS30S0000100_31, Object obj) {
        C2333141GEj updateTimingInfo = (C2333141GEj) obj;
        Intrinsics.checkNotNullParameter(updateTimingInfo, "$this$updateTimingInfo");
        updateTimingInfo.d = aLambdaS30S0000100_31.j0;
        return Unit.INSTANCE;
    }
}
