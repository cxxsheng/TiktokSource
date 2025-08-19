package kotlin.jvm.internal;

import X.C1758700vl3;
import X.C1763080vs7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS48S0001000_35 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
    public ALambdaS48S0001000_35(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S0001000_35 aLambdaS48S0001000_35, Object obj) {
        boolean z;
        if (((C1758700vl3) obj).LIZIZ == aLambdaS48S0001000_35.i0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S0001000_35 aLambdaS48S0001000_35, Object obj) {
        C1763080vs7 it = (C1763080vs7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.LIZIZ = aLambdaS48S0001000_35.i0;
        return Unit.INSTANCE;
    }
}
