package kotlin.jvm.internal;

import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public class ALambdaS140S1000000_7 extends Lambda implements Function2 {
    public final int $t;
    public String s0;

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
    public ALambdaS140S1000000_7(String str, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS140S1000000_7 aLambdaS140S1000000_7, Object obj, Object obj2) {
        boolean z;
        if (!Intrinsics.areEqual(aLambdaS140S1000000_7.s0, "my_history") && !Intrinsics.areEqual(aLambdaS140S1000000_7.s0, "shopping_cart_tag")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS140S1000000_7 aLambdaS140S1000000_7, Object obj, Object obj2) {
        boolean z;
        if (!Intrinsics.areEqual(aLambdaS140S1000000_7.s0, "my_history") && !Intrinsics.areEqual(aLambdaS140S1000000_7.s0, "shopping_cart_tag")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
