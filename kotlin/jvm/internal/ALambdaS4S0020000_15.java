package kotlin.jvm.internal;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ALambdaS4S0020000_15 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0020000_15 aLambdaS4S0020000_15) {
        boolean z;
        if (aLambdaS4S0020000_15.z1 != aLambdaS4S0020000_15.z0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0020000_15 aLambdaS4S0020000_15) {
        boolean z;
        if (aLambdaS4S0020000_15.z1 != aLambdaS4S0020000_15.z0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0020000_15(boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.z0 = z2;
    }
}
