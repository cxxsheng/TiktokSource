package kotlin.jvm.internal;

import X.C1396220mKP;
import X.C1396230mKQ;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS4S1002000_29 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1002000_29 aLambdaS4S1002000_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = aLambdaS4S1002000_29.s0;
        Intrinsics.checkNotNull(str);
        return C1396230mKQ.LIZ(setState, null, null, null, str, null, aLambdaS4S1002000_29.i2, aLambdaS4S1002000_29.i1, false, 0, 0.0f, null, null, null, null, 16279);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1002000_29 aLambdaS4S1002000_29, Object obj) {
        C1396220mKP setState = (C1396220mKP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = aLambdaS4S1002000_29.s0;
        Intrinsics.checkNotNull(str);
        return C1396220mKP.LIZ(setState, null, null, null, str, null, aLambdaS4S1002000_29.i2, aLambdaS4S1002000_29.i1, null, null, false, false, null, 32663);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1002000_29(String str, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.s0 = str;
        this.i2 = i;
        this.i1 = i2;
    }
}
