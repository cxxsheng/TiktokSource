package kotlin.jvm.internal;

import X.C2237841Cbb;
import X.C2282891EHc;
import X.InterfaceC2290511EeM;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS51S0010000_49 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S0010000_49(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS51S0010000_49 aLambdaS51S0010000_49, Object obj) {
        InterfaceC2290511EeM it = (InterfaceC2290511EeM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ(aLambdaS51S0010000_49.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S0010000_49 aLambdaS51S0010000_49, Object obj) {
        C2282891EHc state = (C2282891EHc) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z = aLambdaS51S0010000_49.z0;
        String password = state.LIZ;
        state.getClass();
        Intrinsics.checkNotNullParameter(password, "password");
        return new C2282891EHc(password, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S0010000_49 aLambdaS51S0010000_49, Object obj) {
        C2237841Cbb setState = (C2237841Cbb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237841Cbb.LIZ(setState, aLambdaS51S0010000_49.z0, false, false, 126);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS51S0010000_49 aLambdaS51S0010000_49, Object obj) {
        C2237841Cbb setState = (C2237841Cbb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237841Cbb.LIZ(setState, false, false, aLambdaS51S0010000_49.z0, 63);
    }
}
