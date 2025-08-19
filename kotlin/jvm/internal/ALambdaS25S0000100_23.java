package kotlin.jvm.internal;

import X.C1015700cQf;
import X.C1015750cQk;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS25S0000100_23 extends Lambda implements Function1 {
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
    public ALambdaS25S0000100_23(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S0000100_23 aLambdaS25S0000100_23, Object obj) {
        boolean z;
        C1015750cQk it = (C1015750cQk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ > aLambdaS25S0000100_23.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0000100_23 aLambdaS25S0000100_23, Object obj) {
        boolean z;
        C1015700cQf it = (C1015700cQf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ > aLambdaS25S0000100_23.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
