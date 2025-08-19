package kotlin.jvm.internal;

import X.C1435750nMA;
import X.C1621630sBy;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public class ALambdaS125S1000000_30 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS125S1000000_30 aLambdaS125S1000000_30) {
        return StringsKt__StringsKt.substringBefore$default(aLambdaS125S1000000_30.s0, "?", (String) null, 2, (Object) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS125S1000000_30 aLambdaS125S1000000_30) {
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        return new C1435750nMA(contextLJI, aLambdaS125S1000000_30.s0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S1000000_30(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
