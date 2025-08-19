package kotlin.jvm.internal;

import X.C1698260uBZ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS19S1001000_33 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S1001000_33 aLambdaS19S1001000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S1001000_33 aLambdaS19S1001000_33, Object obj) {
        boolean z;
        C1698260uBZ c1698260uBZ = (C1698260uBZ) obj;
        if (!Intrinsics.areEqual(c1698260uBZ.LIZ, aLambdaS19S1001000_33.s0) && c1698260uBZ.LIZIZ != aLambdaS19S1001000_33.i1) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1001000_33(int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1001000_33(String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
