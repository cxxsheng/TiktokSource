package kotlin.jvm.internal;

import X.C1898250zO8;
import X.C1898260zO9;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS44S0010000_37 extends Lambda implements Function1 {
    public final int $t;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0010000_37(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S0010000_37 aLambdaS44S0010000_37, Object obj) {
        C1898260zO9 postState = (C1898260zO9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898260zO9.LIZ(postState, aLambdaS44S0010000_37.z0, null, null, null, null, false, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S0010000_37 aLambdaS44S0010000_37, Object obj) {
        C1898250zO8 postState = (C1898250zO8) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898250zO8.LIZ(postState, aLambdaS44S0010000_37.z0, null, null, null, null, null, false, null, 4093);
    }
}
