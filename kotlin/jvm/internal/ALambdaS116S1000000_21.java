package kotlin.jvm.internal;

import X.C20856116ce;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public class ALambdaS116S1000000_21 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return this.s0;
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(ALambdaS116S1000000_21 aLambdaS116S1000000_21) {
        return ((HashMap) C20856116ce.LIZ).get(aLambdaS116S1000000_21.s0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S1000000_21(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
