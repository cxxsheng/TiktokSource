package kotlin.jvm.internal;

import X.C1373530ljo;
import X.C766740Tvh;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS1S0010100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0010100_18 aLambdaS1S0010100_18, Object obj) {
        boolean z;
        C766740Tvh setState = (C766740Tvh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        long j = aLambdaS1S0010100_18.j1;
        if (!setState.LIZJ && !aLambdaS1S0010100_18.z0) {
            z = false;
        } else {
            z = true;
        }
        return new C766740Tvh(setState.LIZ, j, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0010100_18 aLambdaS1S0010100_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, null, false, aLambdaS1S0010100_18.z0, 0, (int) aLambdaS1S0010100_18.j1, null, false, 0, 0, 2056191);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0010100_18(long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.z0 = z;
    }
}
