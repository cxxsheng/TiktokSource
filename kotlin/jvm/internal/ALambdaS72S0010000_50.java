package kotlin.jvm.internal;

import kotlin.jvm.functions.Function0;

/* loaded from: classes47.dex */
public class ALambdaS72S0010000_50 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S0010000_50 aLambdaS72S0010000_50) {
        return Boolean.valueOf(aLambdaS72S0010000_50.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S0010000_50 aLambdaS72S0010000_50) {
        return Boolean.valueOf(aLambdaS72S0010000_50.z0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0010000_50(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
