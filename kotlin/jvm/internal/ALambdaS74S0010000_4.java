package kotlin.jvm.internal;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes45.dex */
public class ALambdaS74S0010000_4 extends Lambda implements Function2 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0010000_4(boolean z, int i) {
        super(2);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S0010000_4 aLambdaS74S0010000_4, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S0010000_4 aLambdaS74S0010000_4, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        return Boolean.valueOf(aLambdaS74S0010000_4.z0);
    }
}
