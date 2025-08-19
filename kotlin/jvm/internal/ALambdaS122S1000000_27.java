package kotlin.jvm.internal;

import X.C1241080iIB;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class ALambdaS122S1000000_27 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS122S1000000_27 aLambdaS122S1000000_27) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS122S1000000_27 aLambdaS122S1000000_27) {
        C1241080iIB.LIZ(aLambdaS122S1000000_27.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS122S1000000_27 aLambdaS122S1000000_27) {
        LynxBridgeHook.cache.remove(aLambdaS122S1000000_27.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S1000000_27(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
